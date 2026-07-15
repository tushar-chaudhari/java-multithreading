package _01basics;

public class ThreadExample1 {
    public static void main(String[] args) {
        System.out.println("Main thread started.");
        Thread thread = new Thread();
        thread.start();
        System.out.println("Main thread finished.");
    }
}
/*
What a Java Thread really is

A thread in Java is:
A lightweight unit of execution within a process.

Each thread has:
- Its own program counter
- Its own stack
- Shared access to the process's memory (heap)

Threads are managed by:
- The Java Virtual Machine (JVM)
- The underlying operating system scheduler


Why people call it a "virtual CPU"

The analogy comes from this behavior:
- Each thread appears to run independently
- Multiple threads seem to run in parallel
- The OS rapidly switches between threads (context switching)

So it feels like:
Each thread is its own CPU


But in reality:
- A real CPU core executes instructions
- Threads share CPU cores
- The OS scheduler assigns each thread a time slice
*/