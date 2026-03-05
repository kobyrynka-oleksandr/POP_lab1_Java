import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

class TimeManager implements Runnable {
    private final long[] workTimesMs;
    private final AtomicBoolean[] canStops;
    private final boolean[] alreadyStopped;
    private final int threadCount;

    private static final Random rand = new Random();
    public static final Object syncLock = new Object();

    public TimeManager(int threadCount) {
        this.threadCount = threadCount;
        this.workTimesMs = new long[threadCount];
        this.canStops = new AtomicBoolean[threadCount];
        this.alreadyStopped = new boolean[threadCount];

        for (int i = 0; i < threadCount; i++) {
            workTimesMs[i] = (rand.nextInt(4) + 2) * 1000L;
            canStops[i] = new AtomicBoolean(false);
            alreadyStopped[i] = false;
        }
    }

    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        int stoppedCount = 0;

        while (stoppedCount < threadCount) {
            long elapsed = System.currentTimeMillis() - startTime;

            for (int i = 0; i < threadCount; i++) {
                if (!alreadyStopped[i] && elapsed >= workTimesMs[i]) {
                    canStops[i].set(true);
                    alreadyStopped[i] = true;
                    stoppedCount++;

                    synchronized (syncLock) {
                        System.out.printf(
                                "TimeManager: сигнал потоку %d (delay=%dмс)%n",
                                i + 1, workTimesMs[i]);
                    }
                }
            }
        }
    }

    public boolean shouldStop(int id) {
        return canStops[id].get();
    }

    public long getWorkTime(int id) {
        return workTimesMs[id];
    }
}