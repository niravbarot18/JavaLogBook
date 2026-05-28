class Resource {
    void lock1() {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " is executing lock1");
            try {
                Thread.sleep(100); // Simulating some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (String.class) {
                System.out.println(Thread.currentThread().getName() + " is waiting for String.class lock in lock1");
            }
        }
    }

    void lock2() {
        synchronized (String.class) {
            System.out.println(Thread.currentThread().getName() + " is executing lock2");
            try {
                Thread.sleep(100); // Simulating some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (this) {
                System.out.println(Thread.currentThread().getName() + " is waiting for this lock in lock2");
            }
        }
    }
}

public class Deadlock {
    public static void main(String[] args) {
        Resource resource = new Resource();

        Thread t1 = new Thread(() -> resource.lock1(), "Thread-1");
        Thread t2 = new Thread(() -> resource.lock2(), "Thread-2");

        t1.start();
        t2.start();
    }
}
