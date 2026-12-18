package org.tnsif.cg.c2tc.logical;

import java.util.Arrays;

public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {2,3,4,5,6,9};
		int target=9;
		int[] twosum=TwoSum(nums,target);
		System.out.println(Arrays.toString(twosum));
		
		
		}
	static int[] TwoSum(int[] nums,int target) {
		for(int i=0;i<nums.length;i++) {
			for(int j=i+1;j<nums.length;j++) {
				if(nums[i]+nums[j]==target) {
					return new int[]{i,j};
				}
			}
		}
		return new int[]{};
		
	}

}
