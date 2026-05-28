class SharedBuffer {
    private int data;
    private boolean isEmpty = true;

    synchronized void produce(int value) {
        while (!isEmpty) {
            try { wait(); } catch (InterruptedException e) {}
        }
        data = value;
        isEmpty = false;
        System.out.println("Produced: " + data);
        notify();
    }

    synchronized int consume() {
        while (isEmpty) {
            try { wait(); } catch (InterruptedException e) {}
        }
        isEmpty = true;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}

class Producer extends Thread {
    SharedBuffer buffer;
    Producer(SharedBuffer buffer) { this.buffer = buffer; }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.produce(i);
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

class Consumer extends Thread {
    SharedBuffer buffer;
    Consumer(SharedBuffer buffer) { this.buffer = buffer; }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.consume();
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
        }
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);
        producer.start();
        consumer.start();
    }
}