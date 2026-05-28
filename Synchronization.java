class SharedResource {
    synchronized void printNumbers(int n) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(n * i);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }
}

class SyncThread extends Thread {
    SharedResource sr;
    int num;
    SyncThread(SharedResource sr, int num) {
        this.sr = sr;
        this.num = num;
    }

    public void run() {
        sr.printNumbers(num);
    }
}

public class Synchronization {
    public static void main(String[] args) {
        SharedResource sr = new SharedResource();
        SyncThread t1 = new SyncThread(sr, 5);
        SyncThread t2 = new SyncThread(sr, 10);
        t1.start();
        t2.start();
    }
}