package com.squall.helloworld;

import java.util.ServiceLoader;
import java.util.concurrent.CompletableFuture;

public class HelloWorld {
    private final MessageProvider provider;
    private final AsyncExecutor executor;

    public HelloWorld() {
        // Base provider
        MessageProvider base = new HelloWorldProvider();

        // Decorate
        this.provider = new UppercaseDecorator(base);

        // Async executor
        this.executor = new AsyncExecutor();

        // Pretend plugin loading
        ServiceLoader<MessageProvider> loader = ServiceLoader.load(MessageProvider.class);
        for (MessageProvider p : loader) {
            System.out.println("Loaded via ServiceLoader: " + p.getMessage());
        }
    }

    // Async-only method
    public CompletableFuture<FormattedMessage> textAsync(MessageFormat format) {
        return executor.runAsync(() -> {
            String raw = ReflectiveInvoker.invoke(provider, "getMessage");
            return switch (format) {
                case UPPERCASE -> new FormattedMessage(raw.toUpperCase(), format);
                case LOWERCASE -> new FormattedMessage(raw.toLowerCase(), format);
                case NORMAL -> new FormattedMessage(raw, format);
            };
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}

