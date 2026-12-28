package org.tnsif.cg.c2tc.logical;

public class LargestSmallest {

	public static void main(String[] args) {
int[] nums= {1,2,3,43,56,23,9,56};
		
		int largest=Integer.MIN_VALUE;  //inbuilt consnt
		int smallest=Integer.MAX_VALUE;
		
		for(int i=0;i<nums.length;i++) {
			if(nums[i]>largest) {
				largest=nums[i];
			}else if(nums[i]<smallest){
				smallest=nums[i];
	}
		}
		System.out.println(largest+" "+smallest);
}
}
