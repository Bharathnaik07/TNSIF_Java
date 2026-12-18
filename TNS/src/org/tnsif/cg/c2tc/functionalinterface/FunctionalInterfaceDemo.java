package org.tnsif.cg.c2tc.functionalinterface;

@FunctionalInterface
interface Notification{
	void notifyUser(String message);
}
class EmailNotification implements Notification{

	@Override
	public void notifyUser(String message) {
		// TODO Auto-generated method stub
		System.out.println("Sending Email :"+message);
	}
	
	
	}

class SmsNotification implements Notification{

	@Override
	public void notifyUser(String message) {
		// TODO Auto-generated method stub
		System.out.println("Sending sms :"+message);
	}
}
public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Notification email=new EmailNotification();
		Notification sms=new SmsNotification();
		
		email.notifyUser("Sending Email Meeting at 10am");
		System.out.println("---------------------------");
		email.notifyUser("Sending SMS Assignment Uploaded");
	}

}
