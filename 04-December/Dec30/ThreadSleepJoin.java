
class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName()
                    + " : " + i);

            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class ThreadSleepJoin {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        // Starting threads
        t1.start();
        t2.start();

        try {
            // Main thread waits for t1 to finish
            t1.join();

            // Main thread waits for t2 to finish
            t2.join();

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main thread completed");
    }
}
