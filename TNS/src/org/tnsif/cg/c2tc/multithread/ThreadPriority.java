package org.tnsif.cg.c2tc.multithread;

class Eclipse3 extends Thread{
	public void run() {
		System.out.println("Eclipse3 id: "+Thread.currentThread().getId());
	}
}
class VScode3 extends Thread{
	public void run() {
		System.out.println("VScode3 id: "+Thread.currentThread().getId());
	}
}
class Brave3 extends Thread{
	public void run() {
		System.out.println("Brave3 id: "+Thread.currentThread().getId());
	}
}
public class ThreadPriority {

	public static void main(String[] args) {
		Eclipse3 obj1=new Eclipse3();
		obj1.start();
		obj1.setPriority(Thread.MAX_PRIORITY);
		VScode3 obj2=new VScode3();
		obj2.start();
		obj2.setPriority(Thread.MIN_PRIORITY);
		Brave3 obj3=new Brave3();
		obj3.start();
		obj3.setPriority(Thread.NORM_PRIORITY);
	}

}
