package com.Employee;
	abstract class Notification {
		abstract void send();
	}
	
	abstract class Email extends Notification {
		void send() {
			System.out.println("Email sent");
		}
	}
