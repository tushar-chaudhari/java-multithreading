package multithreading;

public class _26ProducerConsumerOneToMany {
    
    static class SharedBuffer {
        private int data;
        private boolean isEmpty = true; 
        
        // Producer method
        public synchronized void produce(int value) throws InterruptedException {
            while (!isEmpty) {
                System.out.println("[Producer] Buffer full. Waiting...");
                wait();
            }
            
            data = value;
            isEmpty = false;
            System.out.println("[Producer] Produced: " + value);
            notifyAll(); // Wake up ALL waiting consumers
        }
        
        // Consumer method
        public synchronized int consume() throws InterruptedException {
            while (isEmpty) {
                System.out.println("[" + Thread.currentThread().getName() + "] Buffer empty. Waiting...");
                wait();
            }
            
            isEmpty = true;
            System.out.println("[" + Thread.currentThread().getName() + "] Consumed: " + data);
            notifyAll(); // Notify all waiting threads (producer and other consumers)
            return data;
        }
    }
    
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
          
        // ONE Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(2000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Producer");
        
        // MULTIPLE Consumer threads
        Thread consumer1 = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Consumer-1");
        
        Thread consumer2 = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Consumer-2");
        
        Thread consumer3 = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Consumer-3");
        consumer1.setDaemon(true);
        consumer2.setDaemon(true);
        consumer3.setDaemon(true);

        producer.start();
        consumer1.start();
        consumer2.start();
        consumer3.start();
    }
}