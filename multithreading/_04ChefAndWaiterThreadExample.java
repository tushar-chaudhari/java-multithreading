package multithreading;

public class _04ChefAndWaiterThreadExample {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        Thread chefThread = new Thread(() -> {
            restaurant.chef();
        }, "Chef-Thread");
        Thread waiterThread = new Thread(() -> {
            restaurant.waiter();
        }, "Waiter-Thread");
        waiterThread.start();
        chefThread.start();
    }
}
class Restaurant{
    private final Object order = new Object();
    
    public void chef() {
        synchronized (order) {
            try {
                System.out.println("Chef is preparing the meal.");
                Thread.sleep(2000); // Simulate time taken to prepare the meal
                System.out.println("Chef has prepared the meal and is notifying the waiter.");
                order.notify(); // Notify the waiter that the meal is ready
                Thread.sleep(3000); // Simulate time taken for garnishing.
                System.out.println("Meal is ready to be served after garnishing.");
            } catch (InterruptedException e) {
                System.out.println("Chef was interrupted while preparing the meal.");
            }
        }
    }
    
    public void waiter() {
            synchronized (order) {
            try {
                System.out.println("Waiter is waiting for the meal to be prepared.");
                long waitStartTime = System.currentTimeMillis();
                order.wait(); // Wait until the chef notifies that the meal is ready
                long waitEndTime = System.currentTimeMillis();
                long waitDuration = waitEndTime - waitStartTime;
                System.out.println("Waiter received notification that the meal is ready and is serving it,waited for: " + (waitDuration / 1000.0) + " seconds");
            } catch (InterruptedException e) {
                System.out.println("Waiter was interrupted while waiting for the meal.");
            }
        }
    }
}
