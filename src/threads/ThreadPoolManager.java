package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ExecutorService ilə thread pool idarəsi
 */
public class ThreadPoolManager {

    private final ExecutorService executorService;

    public ThreadPoolManager(int poolSize) {
        executorService = Executors.newFixedThreadPool(poolSize);
    }

    public void submit(Runnable task) {
        executorService.submit(task);
    }

    public void shutdown() {
        executorService.shutdown();
    }
}
