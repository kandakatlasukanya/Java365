
class SharedResource {

    synchronized void waitMethod() {
        System.out.println(
            Thread.currentThread().getName() + " is waiting..."
        );

        try {
            wait();

            System.out.println(
                Thread.currentThread().getName() + " resumed."
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted.");
        }
    }

    synchronized void notifyMethod() {
        System.out.println("Notify method called.");

        notify();
    }

    synchronized void notifyAllMethod() {
        System.out.println("NotifyAll method called.");

        notifyAll();
    }
}

public class ThreadCommunication {

    public static void main(String[] args)
            throws InterruptedException {

        SharedResource obj = new SharedResource();

        // Creating three waiting threads
        Thread t1 = new Thread(() -> obj.waitMethod(), "Thread-1");

        Thread t2 = new Thread(() -> obj.waitMethod(), "Thread-2");

        Thread t3 = new Thread(() -> obj.waitMethod(), "Thread-3");

        t1.start();
        Thread.sleep(500);

        t2.start();
        Thread.sleep(500);

        t3.start();
        Thread.sleep(500);

        // Demonstrating notify()
        System.out.println("\n--- NOTIFY DEMO ---");
        obj.notifyMethod();

        Thread.sleep(1000);

        // Demonstrating notifyAll()
        System.out.println("\n--- NOTIFY ALL DEMO ---");
        obj.notifyAllMethod();

        // Waiting for all threads to complete
        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nMain thread completed.");
    }
}
