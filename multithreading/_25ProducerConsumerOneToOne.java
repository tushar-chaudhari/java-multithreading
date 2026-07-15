package multithreading;

public class _25ProducerConsumerOneToOne {
    
    static class SharedBuffer {
        private int data;
        private boolean isEmpty = true;
        
        // Producer method
        public synchronized void produce(int value) throws InterruptedException {
            // Wait if buffer is full (data already exists)
            while (!isEmpty) {
                System.out.println("Buffer full. Producer waiting...");
                wait(); // Release lock and wait
            }
            
            data = value;
            isEmpty = false;
            System.out.println("Producer produced: " + value);
            notify(); // Notify the waiting consumer
        }
        
        // Consumer method
        public synchronized int consume() throws InterruptedException {
            // Wait if buffer is empty
            while (isEmpty) {
                System.out.println("Buffer empty. Consumer waiting...");
                wait(); // Release lock and wait
            }
            
            isEmpty = true;
            System.out.println("Consumer consumed: " + data);
            notify(); // Notify the waiting producer
            return data;
        }
    }
    
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        producer.start();
        consumer.start();
    }
}