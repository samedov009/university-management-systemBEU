package threads;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/**
 * Data yükəməsi üçün thread
 */
public class DataLoaderThread<T> extends Thread {

    private final Callable<T> task;
    private T result;

    public DataLoaderThread(Callable<T> task) {
        this.task = task;
    }

    @Override
    public void run() {
        try {
            result = task.call();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public T getResult() {
        return result;
    }
}
