import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class SharedContainer {
    private volatile boolean isRunning = false;

    public void setRunning() {
        this.isRunning = true;
    }

    public boolean isRunning() {
        return this.isRunning;
    }
}


class WaitNotifyState {
    private boolean ready = false;

    public boolean isReady() {
        return this.ready;
    }

    public void setReady(boolean ready) {
        this.ready = ready;
    }
}

public class Main {
   

    public static void main(String[] args) {


 


        SharedContainer sharedContainer = new SharedContainer();

        Thread worker = new Thread(() -> {
            while (!sharedContainer.isRunning()) {
            
            }
            System.out.println("Worker thread executed.");
        });

        worker.start();

        Thread starter = new Thread(() -> {
            System.out.println("Starter thread executed.");
            sharedContainer.setRunning();
          
        });

        starter.start();

        try {
            starter.join();
            worker.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        testWaitAndNotify();
    }

    public static void testWaitAndNotify() {
        final Object lock = new Object();
        final WaitNotifyState state = new WaitNotifyState();

        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> {
            synchronized (lock) {
                while (!state.isReady()) {
                    try {
                        System.out.println("Task-1 waiting...");
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Task-1 resumed after notify.");
            }
        });

        executor.submit(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            synchronized (lock) {
                state.setReady(true);
                System.out.println("Task-2 notifying...");
                lock.notifyAll();
            }
        });

        executor.shutdown();
        try {
            if (!executor.awaitTermination(3, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
