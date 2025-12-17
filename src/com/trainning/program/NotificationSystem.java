package com.trainning.program;

public class NotificationSystem {

	public static void main(String[] args) {
	
		SmsNotification smsNotification = new SmsNotification();
		smsNotification.genericMsg("Your Phone recharge pack is expiring");
	}
}

class GenericMessage{	
	public void genericMsg(String msg) {
		System.out.println("Generic Message: "+ msg); 
	}
}
class EmailNotification extends GenericMessage{
	@Override
	public void genericMsg(String msg) {
		System.out.println("Email Message: "+ msg); 
	}
	
}
class SmsNotification extends EmailNotification {
	
	@Override
	public void genericMsg(String msg) {
		System.out.println("SmsMessage Message: "+ msg); 
	}
}
