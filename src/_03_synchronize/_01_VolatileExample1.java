package _03_synchronize;

public class _01_VolatileExample1 {
    private Object object = null;
    private volatile boolean hasNewObject = false;

    public void setObject(Object obj){
        this.object = obj;
        hasNewObject = true; // volatile write
    }

    public Object getObject(){
        while(!this.hasNewObject){
            // busy wait
        }
        this.hasNewObject = false;
        return this.object;
    }
}
/*
HAPPENS-BEFORE RELATIONSHIP IN SYNCHRONIZED BLOCKS:


1. HAPPENS-BEFORE GUARANTEE:
   - An unlock on a monitor happens-before every subsequent lock on that same monitor
   - All actions in a thread before releasing a lock are visible to any thread that
     subsequently acquires the same lock

2. MEMORY VISIBILITY:
   Upon ENTERING a synchronized block:
   - Thread's local cache is invalidated
   - Variables are read fresh from main memory
   - Ensures you see the latest changes made by other threads

   Upon EXITING a synchronized block:
   - All changes made in the synchronized block are flushed to main memory
   - Ensures other threads will see these changes when they acquire the same lock

3. JAVA MEMORY MODEL GUARANTEES:
   synchronized provides TWO guarantees:
   a) MUTUAL EXCLUSION: Only one thread can hold the lock at a time
   b) MEMORY VISIBILITY: Changes made by one thread are visible to other threads

4. YOUR STATEMENT (refined):
   "Java synchronized blocks guarantee a happens-before relationship. Upon entering
   a synchronized block, a thread reads fresh values from main memory. Upon exiting
   a synchronized block, all changes are flushed to main memory. This guarantees
   visibility of changes across threads that synchronize on the same lock."

COMPARISON WITH volatile:
- volatile: Guarantees visibility but NOT atomicity of compound operations
- synchronized: Guarantees BOTH visibility AND atomicity (mutual exclusion)

KEY POINT:
The happens-before relationship is what makes synchronized blocks work correctly
in a multi-threaded environment, preventing threads from seeing stale/cached values.
*/

