public class Main {
    public static void main(String[] args) {
        int threadCount = 20;

        TimeManager timeManager = new TimeManager(threadCount);
        Thread managerThread = new Thread(timeManager);

        Thread[] workers = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            workers[i] = new MainThread(i, timeManager);
            workers[i].start();
        }

        managerThread.start();
    }
}