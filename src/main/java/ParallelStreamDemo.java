import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class ParallelStreamDemo {

    public static void main(String[] args) {
        final int size = 100_000;
        int[] numbers = new int[size];
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        for (int i = 0; i < size; i++) {
            numbers[i] = rnd.nextInt(100, 1000); // 3-digit: 100..999
        }

 
        long t0 = System.nanoTime();
        int sequentialSum = Arrays.stream(numbers).sum();
        long sequentialNanos = System.nanoTime() - t0;

        t0 = System.nanoTime();
        int parallelSum = Arrays.stream(numbers).parallel().sum();
        long parallelNanos = System.nanoTime() - t0;

        System.out.println("Array length: " + size + " (random 3-digit values 100..999)");
        System.out.println("Sequential stream: sum=" + sequentialSum + ", time=" + sequentialNanos + " ns");
        System.out.println("Parallel stream:   sum=" + parallelSum + ", time=" + parallelNanos + " ns");
        if (sequentialSum != parallelSum) {
            System.out.println("Mismatch (should not happen).");
        }
    }
}
