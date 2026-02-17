package com.squall.helloworld;

public class UppercaseDecorator implements MessageProvider {
    private final MessageProvider provider;

    public UppercaseDecorator(MessageProvider provider) {
        this.provider = provider;
    }

    @Override
    public String getMessage() {
        return provider.getMessage().toUpperCase();
    }
}

