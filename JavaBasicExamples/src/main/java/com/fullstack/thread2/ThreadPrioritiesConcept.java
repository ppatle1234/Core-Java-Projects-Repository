package com.fullstack.thread2;

class MyThread1 extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Full Stack");
	}
}


class MyThread2 extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("REACT JS");
	}
}

class MyThread3 extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Java");
	}
}
public class ThreadPrioritiesConcept {

	public static void main(String[] args) {
		
		MyThread1 myThread1 = new MyThread1();
		MyThread2 myThread2 = new MyThread2();
		MyThread3 myThread3 = new MyThread3();
		
		myThread1.setPriority(5);
		myThread2.setPriority(10);
		myThread3.setPriority(1);
		
		System.out.println("Thread 1 Priority : " + myThread1.getPriority());
		
		myThread1.setDaemon(true);
		System.out.println("MyThread1 is Daemon : " + myThread1.isDaemon());
		
		myThread1.start();
		myThread2.start();
		myThread3.start();
	}
}
