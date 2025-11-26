// File: ThreadExample.java
class MyThread extends Thread {

    // Constructor to set thread name
    MyThread(String name) {
        super(name);  // calls Thread(String name) constructor
    }

    // Code that runs when the thread starts
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running: " + i);
            try {
                Thread.sleep(500); // pause for 0.5 seconds
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted.");
            }
        }
        System.out.println(Thread.currentThread().getName() + " has finished execution.");
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        // Creating threads with names
        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");
        MyThread t3 = new MyThread("Thread-C");

        // Start threads
        t1.start();
        t2.start();

        try {
            // Join threads — main thread waits for t1 and t2 to finish
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        // Start another thread after joining
        t3.start();

        // Print name of main thread
        System.out.println("Current thread: " + Thread.currentThread().getName());
    }
}
