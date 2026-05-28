public class MainThreadDemo {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println("Current Thread: " + t.getName());
        t.setName("Main Thread");
        System.out.println("Updated Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());
    }
}