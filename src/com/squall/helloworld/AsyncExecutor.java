package com.squall.helloworld;

import java.util.concurrent.*;

public class AsyncExecutor {
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    // Generic version: can return any type T
    public <T> CompletableFuture<T> runAsync(SupplierWithException<T> supplier) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return supplier.get();
            } catch (Exception e) {
                e.printStackTrace();
                return null; // return null on error
            }
        }, executor);
    }

    public void shutdown() {
        executor.shutdown();
    }

    @FunctionalInterface
    public interface SupplierWithException<T> {
        T get() throws Exception;
    }
}
