package org.tnsif.cg.c2tc.multithread;

class UsingRunnable implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Eclipse id"+Thread.currentThread().getId());
		}
	}
	
}
public class ImplementingRunnable {

	public static void main(String[] args) {
		UsingRunnable obj=new UsingRunnable();
		Thread obj1=new Thread(obj);
		obj1.start();
		System.out.println("Main method id: "+Thread.currentThread().getId());
		
	}

}
