package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;



public class ArrayListDemo {
	public static void main(String[] args) {
		//Array List Student Names
		
		List<String> students=new ArrayList<>();
		students.add("Karna");
		students.add("Dharma");
		students.add("Balram");
		students.add("Radhey");
		students.add(1,"Kiwi");
		System.out.println("List"+students);
		System.out.println("Index 2:"+students.get(2));
		students.set(2,"Pawan");
		students.remove("Radhey");
		System.out.println("Update List:"+students);
		System.out.println("Has anitha:"+students.contains("Karna"));
		System.out.println("Size:"+students.size());
		Collections.sort(students);
		System.out.println("Sorted list:"+students);
		
	}
}
