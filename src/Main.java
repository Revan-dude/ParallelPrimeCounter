import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private long max;
    private int numThreads;
    private int chunkSize;

    public Main(long max, int numThreads) {
        this.max = max;
        this.numThreads = numThreads;
        this.chunkSize = Math.toIntExact(max / numThreads);
    }

    public void calculate() throws InterruptedException {
        Thread[] threads = new Thread[numThreads];
        PrimeTask[] tasks = new PrimeTask[numThreads];
        long time = System.currentTimeMillis();

        for(int i = 0; i < threads.length; i++) {
            tasks[i] = new PrimeTask((i * chunkSize) + 1, (i + 1) * chunkSize, i + 1);
            threads[i] = new Thread(tasks[i]);
        }

        for (int i = 0; i < threads.length; i++){
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++){
            threads[i].join();
        }

        long timeTaken = Math.subtractExact(System.currentTimeMillis(), time);
        long allNumberSums = Arrays.stream(tasks).collect(Collectors.summingLong(PrimeTask::getCount));

        System.out.printf("Total Primes between 1 and %d: %d!%n", max, allNumberSums);
        System.out.printf("Time with %d threads: %d ms", numThreads, timeTaken);
    }

    static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Enter your upperbound and amount of Threads (upper,Threads): ");
        String[] inputs = scanner.next().trim().split(",");
        Main main = new Main(Long.parseLong(inputs[0]), Integer.parseInt(inputs[1]));
        main.calculate();
    }
}
