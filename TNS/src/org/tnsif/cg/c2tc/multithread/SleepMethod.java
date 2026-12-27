package org.tnsif.cg.c2tc.multithread;


class Eclips extends Thread{
	public void run() {
		for(int i=0;i<4;i++) {
			
			System.out.println("Sleep id: "+Thread.currentThread().getId());
			try {
				sleep(2000);
			}catch(Exception e) {
				System.out.println(e);
			}
		}
	}
}
public class SleepMethod {

	public static void main(String[] args) {
		Eclips obj=new Eclips();
		obj.start();
	}

}
