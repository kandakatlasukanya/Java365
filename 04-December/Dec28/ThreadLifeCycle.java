
class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running...");

        try {
            // TIMED_WAITING state
            Thread.sleep(2000);

            synchronized (MyThread.class) {
                System.out.println("Thread entered synchronized block.");
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Thread execution completed.");
    }
}

public class ThreadLifeCycle {

    public static void main(String[] args)
            throws InterruptedException {

        MyThread t1 = new MyThread();

        // 1. NEW state
        System.out.println("1. State: " + t1.getState());

        t1.start();

        // 2. RUNNABLE state
        System.out.println("2. State: " + t1.getState());

        // 3. TIMED_WAITING state
        Thread.sleep(500);
        System.out.println("3. State: " + t1.getState());

        // Wait for thread to finish
        t1.join();

        // 4. TERMINATED state
        System.out.println("4. State: " + t1.getState());
    }
}
