package com.squall.helloworld;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncPrinter {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public void printAsync(Runnable task) {
        executor.submit(task);
        executor.shutdown();
    }
}
