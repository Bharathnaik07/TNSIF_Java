package org.tnsif.cg.c2tc.logical;

public class SecondLargestWithoutSorting {

	public static void main(String[] args) {
		int[] nums= {1,2,3,43,56,23,9,56};
		
		int largest=Integer.MIN_VALUE;  //inbuilt consnt
		int secondLg=Integer.MAX_VALUE;
		
		for(int i=0;i<nums.length;i++) {
			if(nums[i]>largest) {
				secondLg=largest;
				largest=nums[i];
			}else if(nums[i]>secondLg  && nums[i]!=largest){
				secondLg=nums[i];
			}
		}
		System.out.println(secondLg);
	}

}
