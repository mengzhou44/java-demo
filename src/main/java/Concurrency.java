import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


class MyTask implements Callable<Integer> {
    private int number; 
    
    public MyTask(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws Exception {

        if (this.number <0)  {
             throw new Exception("Number is negative");
        }
        return number * number;
    }

}

public class Concurrency {

    public static void main(String[] args) {
         

        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            MyTask task = new MyTask(-10);

            Future<Integer> future = executor.submit(task);

            Integer result = future.get();
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            executor.shutdown();
        }

    }

}