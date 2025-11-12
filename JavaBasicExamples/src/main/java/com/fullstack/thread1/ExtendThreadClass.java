package com.fullstack.thread1;

                     // One Way
    
class MyThread extends Thread {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 1; i <= 5; i++) {
			try {
				Thread.sleep(1000);
				System.out.println("Full Stack Java");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}

public class ExtendThreadClass {

	public static void main(String[] args) {

		MyThread myThread = new MyThread();
		myThread.start();
	//	myThread.start();
	}
}
