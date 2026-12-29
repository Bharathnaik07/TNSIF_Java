package org.tnsif.cg.c2tc.array;

import java.util.Scanner;

public class MultidimesionalArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] nums=new int[2][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the elements");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				nums[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print( nums[i][j]+" ");
			}
			System.out.println();
		}
		
//		for(int[] n:nums) {
//			System.out.println();
//		}
		
	}

}
