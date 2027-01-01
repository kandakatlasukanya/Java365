
class MyThread extends Thread {

    public void run() {
        System.out.println(
            Thread.currentThread().getName()
            + " Priority: "
            + Thread.currentThread().getPriority()
        );

        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName()
                + " : " + i
            );
        }
    }
}

public class ThreadPriority {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        // Setting thread names
        t1.setName("Thread 1");
        t2.setName("Thread 2");
        t3.setName("Thread 3");

        // Setting thread priorities
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        // Starting threads
        t1.start();
        t2.start();
        t3.start();
    }
}
