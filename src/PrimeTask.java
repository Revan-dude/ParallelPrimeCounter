public class PrimeTask implements Runnable{
    private long start;
    private long end;
    private long count;
    private int taskCounter;

    public PrimeTask(long start, long end, int taskCounter) {
        this.start = start;
        this.end = end;
        this.taskCounter = taskCounter;
        count = 0;
    }

    @Override
    public void run() {
        for(long i = start; i <= end; i++){
            if(isPrime(i)){
                count++;
            }
        }

        System.out.println("Prime worker-" +
                taskCounter +
                " finished range [" +
                start +
                ".." +
                end +
                "], primes = " +
                count);
    }

    private boolean isPrime(long num) {
        if(num == 1) {
            return false;
        }
        for(int i = 2; i <= Math.sqrt(num); i++){
            if((num % i) == 0){
                return false;
            }
        }

        return true;
    }

    public long getStart() {
        return start;
    }

    public void setStart(long start) {
        this.start = start;
    }

    public long getEnd() {
        return end;
    }

    public void setEnd(long end) {
        this.end = end;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public int getTaskCounter() {
        return taskCounter;
    }

    public void setTaskCounter(int taskCounter) {
        this.taskCounter = taskCounter;
    }
}
