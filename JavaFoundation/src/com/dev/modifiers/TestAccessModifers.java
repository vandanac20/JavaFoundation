package com.dev.modifiers;

public class TestAccessModifers {

	public static void main(String[] args) {
		Demo d=new Demo();
		d.var=10;
		d.method();
		Demo.method1();

	}

}
