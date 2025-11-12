package com.fullstack.thread2;

class MyThread extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i = 1 ; i <= 5; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}
}

public class JoinThreadEx {

	public static void main(String[] args) {
		
		MyThread myThread1 = new MyThread();
		
		MyThread myThread2 = new MyThread();
		
		MyThread myThread3 = new MyThread();
		
		myThread1.start();
		try {
			myThread1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		myThread2.start();
		myThread3.start();
	}
}
