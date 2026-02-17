package com.squall.helloworld;

public class Demo {
	public static void main(String[] args) {
		//example usage
		HelloWorld hw = new HelloWorld();
		hw.textAsync(MessageFormat.NORMAL).thenAccept(o -> System.out.println(o));
		hw.shutdown();
	}
}
