public static void main(String[] args) {
    int threadCount = 20;

    BreakThread breakThread = new BreakThread(threadCount);

    Thread[] workers = new Thread[threadCount];
    for (int i = 0; i < threadCount; i++) {
        workers[i] = new MainThread(i, breakThread);
        workers[i].start();
    }
    new Thread(breakThread).start();
}