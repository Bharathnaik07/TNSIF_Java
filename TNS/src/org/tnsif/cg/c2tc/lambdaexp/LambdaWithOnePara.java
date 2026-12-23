package org.tnsif.cg.c2tc.lambdaexp;

interface Bonus2{
	
	double calculate(double salary);
}
public class LambdaWithOnePara {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bonus2 bonus=salary->salary*10/100;    //lambda expression
		
		double result=bonus.calculate(40000);
		System.out.println("Bonus result: "+result);
	}

}
