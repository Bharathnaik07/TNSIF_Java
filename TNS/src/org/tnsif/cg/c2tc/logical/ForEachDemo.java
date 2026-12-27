package org.tnsif.cg.c2tc.logical;

import java.util.Arrays;
import java.util.List;

public class ForEachDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> nums=Arrays.asList(1,2,3,5,7,9);
	
		
		
		nums.forEach(n->System.out.print(n+" "));
		
	}
}
