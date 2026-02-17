package com.squall.helloworld;

public class HelloWorldProvider implements MessageProvider {
    @Override
    public String getMessage() {
        return "Hello, World!";
    }
}

