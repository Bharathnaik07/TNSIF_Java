package org.tnsif.cg.c2tc.collections;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> history=new LinkedList<>();
		history.add("Google.com");
		history.add("youtube.com");
		history.addFirst("Udemy");
		history.addLast("Gmail.com");
		System.out.println("List: "+history);
		System.out.println(history.getFirst());
		System.out.println(history.getLast());
		history.removeFirst();
		history.removeLast();
		
		System.out.println("After remove: "+history);
		history.add(1,"Geeks");
		
		System.out.println("Final: "+history);
	}

}
