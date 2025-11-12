package com.fullstack.thread1;
 
class Table {
   
	  // If we are not use synchronized keyword then our multiple thread will be execute at a time 
	  // but If we use synchronized keyword then our thread will be execute simultaneously 
	  // one by one...
	
	synchronized public void printTable(int n) {

		for (int i = 1; i <= 5; i++) {
			try {
				Thread.sleep(1000);
				System.out.println(i * n);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class MyThread1 extends Thread {

	Table t;

	public MyThread1(Table t) {
		this.t = t;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t.printTable(5);
	}
}

class MyThread2 extends Thread {

	Table t2;

	public MyThread2(Table t2) {
		this.t2 = t2;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t2.printTable(10);
	}

}

class MyThread3 extends Thread {

	Table t3;

	public MyThread3(Table t3) {
		this.t3 = t3;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t3.printTable(15);
	}
}

class MyThread4 extends Thread {

	Table t4;

	public MyThread4(Table t4) {
		this.t4 = t4;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		t4.printTable(20);
	}
}

public class MultithreadingEx {

	public static void main(String[] args) {

		Table table = new Table();

		MyThread1 myThread1 = new MyThread1(table);

		MyThread2 myThread2 = new MyThread2(table);

		MyThread3 myThread3 = new MyThread3(table);

		MyThread4 myThread4 = new MyThread4(table);

		myThread1.start();
		myThread2.start();
		myThread3.start();
		myThread4.start();
	}
}
