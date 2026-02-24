import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class BreakThread implements Runnable {
    private final AtomicBoolean[] canStops;
    private final int threadCount;
    private static final Random rand = new Random();
    public static final Object syncLock = new Object();

    public BreakThread(int threadCount) {
        this.threadCount = threadCount;
        this.canStops = new AtomicBoolean[threadCount];
        for (int i = 0; i < threadCount; i++) {
            canStops[i] = new AtomicBoolean(false);
        }
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < threadCount; i++) {
                int delay = (rand.nextInt(4) + 2) * 1000;
                Thread.sleep(delay);

                canStops[i].set(true);

                synchronized (syncLock) {
                    System.out.printf("Дозвіл для потоку %d (delay=%dms)%n", i + 1, delay);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isCanBreak(int threadId) {
        return canStops[threadId].get();
    }
}
