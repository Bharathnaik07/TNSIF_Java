package org.tnsif.cg.c2tc.array;

public class LinearArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] nums= {2,3,4,5,9};     //Static Initialization
//		System.out.println(nums[3]);
//		nums[3]=7;
//		System.out.println(nums[3]);
//		
		
		int[] nums=new int[4];   // Dynamic Initialization
		nums[0]=7;
		nums[1]=3;
		nums[2]=2;
		nums[3]=8;
		for(int n:nums) {
			System.out.print(n+" ");
		}
		
		
	}
	

}
