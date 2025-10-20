package com.codegnan.Multithreading;

public class MyClass implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			//Thread.yield();
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println("Child Thread");
			System.out.println("Rama Thread");
		}
		
	}

}
