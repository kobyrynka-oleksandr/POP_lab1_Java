import java.math.BigDecimal;

public class MainThread extends Thread {
    private final int threadId;
    private final BreakThread breakThread;

    public MainThread(int threadId, BreakThread breakThread) {
        this.threadId = threadId;
        this.breakThread = breakThread;
    }

    @Override
    public void run() {
        BigDecimal sum =  BigDecimal.ZERO;
        long count = 0;
        int step = threadId + 1;
        long current = 0;

        do {
            sum = sum.add(BigDecimal.valueOf(current));
            count++;
            current += step;
        } while (!breakThread.isCanBreak(threadId));

        synchronized (BreakThread.syncLock) {
            System.out.printf("Потік %d: сума=%s, елементів=%d%n",
                    threadId + 1, sum.toPlainString(), count);
        }
    }
}