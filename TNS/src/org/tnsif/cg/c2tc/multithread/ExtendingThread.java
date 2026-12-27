package org.tnsif.cg.c2tc.multithread;


class Eclipse extends Thread{
	public void run() {
		System.out.println("Eclipse id "+Thread.currentThread().getId());
	}
}
class Vscode extends Thread{
	public void run() {
		System.out.println("Vscode id "+Thread.currentThread().getId());

	}
}
class Brave extends Thread{
	public void run() {
		System.out.println("Brave id "+Thread.currentThread().getId());

	}
}

public class ExtendingThread {

	public static void main(String[] args) {
		Eclipse obj1=new Eclipse();
		obj1.start();
		Vscode obj2=new Vscode();
		obj2.run();
		Brave obj3=new Brave();
		obj3.run();
		System.out.println("Main method id "+Thread.currentThread().getId());

	}

}
