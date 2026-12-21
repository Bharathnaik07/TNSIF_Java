package org.tnsif.cg.c2tc.collections;
import java.util.Vector;

public class VectorListDemo {
	public static void main(String[] args) throws InterruptedException {
		
	
	Vector<String> users=new Vector<>();
	users.add("ravi");
	users.add("Priya");
	users.add("Kumar");
	
	Thread t1=new Thread(()-> {
		System.out.println("thread1 reading: "+users.get(0));
	});
	Thread t2=new Thread(()-> {
		users.set(1, "Karna");
		System.out.println("Thread appload user ");
	});
	Thread t3=new Thread(()-> {
		System.out.println("Thread3 checking: "+users.contains("Kumar"));
	});
	t1.start();
	t2.start();
	t3.start();
	
	t1.join();
	t2.join();
	t3.join();
}
}

