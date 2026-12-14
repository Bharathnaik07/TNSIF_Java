package org.tnsif.cg.c2tc.keywords;

class Patient1{
	String patientID="p123";
	String name= "Harish";
	void showBill() {
		System.out.println("Patient ID: "+patientID);
		System.out.println("Name: "+name);
	}
}

class InsuredPatient1 extends Patient1{
	String insuranceCompany="star health";
	
	void showBill() {
		super.showBill();                                //Super keyword used to print parent method
		System.out.println("Insurance: "+insuranceCompany);
		
	}
}

public class SuperOnMethodDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InsuredPatient1 obj=new InsuredPatient1();
		
		obj.showBill();
	}

}
