class MainThread extends Thread {
    private final int threadId;
    private final TimeManager manager;

    public MainThread(int threadId, TimeManager manager) {
        this.threadId = threadId;
        this.manager = manager;
    }

    @Override
    public void run() {
        long sum = 0;
        long count = 0;
        long current = 0;
        int step = threadId + 1;

        while (!manager.shouldStop(threadId)) {
            sum += current;
            count++;
            current += step;
        }

        synchronized (TimeManager.syncLock) {
            System.out.printf(
                    "Потік %d: сума=%d, елементів=%d, час=%dмс%n",
                    threadId + 1, sum, count, manager.getWorkTime(threadId));
        }
    }
}