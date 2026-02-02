package com.example.demo;


public class PaymentService {

private PaymentGateway paymentGateway;
private NotificationService notificationService;
	
	public PaymentService(PaymentGateway paymentGateway)
	{
		this.paymentGateway=paymentGateway;
	}
	
	public void setNotificationService(NotificationService notificationService)
	{
		this.notificationService=notificationService;
	}
	
	public void start()
	{
		paymentGateway.pay("upi");
		notificationService.send("payment success");
	}
}
