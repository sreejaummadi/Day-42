package com.codegnan.Multithreading;

public class ThreadPreventDemo {

	public static void main(String[] args) {
	
		MyClass my=new MyClass();
		Thread t=new Thread(my);
		t.run();
		try {
			t.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(int i=0;i<10;i++) {
			System.out.println("Main Thread");
		}

	}

}
