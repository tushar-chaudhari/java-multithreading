package _06_ThreadPool;

public class _01_ThreadPoolMain {
    public static void main(String[] args) throws Exception {
        _02_ThreadPool threadPool = new _02_ThreadPool(3, 10);
        for(int i = 0; i < 10; i ++){
            int taskNo = i;
            threadPool.execute(() -> {
                String message = Thread.currentThread().getName()
                        + ": Task " + taskNo;
                System.out.println(message);
            });
        }
        threadPool.waitUntilAllTasksFinished();
        threadPool.stop();
    }
}
