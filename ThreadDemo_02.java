package com.codegnan.Multithreading;

public class ThreadDemo_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		Priority p1=new Priority();
		Thread t1=new Thread(p1);
		t1.start();
		System.out.println(t1.getName());
		System.out.println(t1.getPriority());
		t1.setName("Codegnan");
		t1.setPriority(Thread.MAX_PRIORITY);
		System.out.println(t1.getName()+"-------"+t1.getPriority());
	}

}
