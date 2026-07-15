package _01basics;

public class ThreadExample10 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for(int i = 0; i < 5; i ++){
                sleep(1000);
                System.out.println("Running");
            }
        };
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();

        try{
            thread.join(); // here main thread waits until thread finishes its execution.
            // after this main thread will continue
        } catch(InterruptedException e){
            e.printStackTrace();
        }
    }
    public static void sleep(long milis){
        try{
            Thread.sleep(milis);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
/*
Example of Thread.join()
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();
        No Output : main thread finishes, it terminates thread as well.

Thread.join() Notes

Definition:
join() is a method that allows one thread to wait for another thread to finish execution.

Key Behavior:
- join() blocks ONLY the thread that calls it
- It does NOT block all threads in the program

In this example:
- The main thread calls thread.join()
- So only the main thread is blocked (waits)
- The worker thread continues execution normally

Execution Flow:
1. Main thread starts the worker thread
2. Worker thread begins running
3. Main thread calls join()
4. Main thread goes into waiting state
5. Worker thread keeps running independently
6. Once worker thread finishes:
   - Main thread resumes execution after join()

Important Points:
- Other threads are NOT affected by join()
- Only the calling thread is paused
- join() is not a global pause mechanism

Daemon Thread Behavior in this Example:
- Normally, daemon threads stop when the main thread ends
- But since main thread is waiting using join():
  - Main thread does not terminate early
  - Daemon thread gets time to complete execution

Final Summary:
join() blocks only the calling thread, not all threads
*/
