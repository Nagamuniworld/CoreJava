package com.Employee;

public class BankAccount {
	private double balance;
	
	public void deposit(double amount) {
		if(amount>0) {
			balance +=amount;
		}else {
			System.out.println("Amount must be positive");
		}
		
	}
	public double getBalance() {
		return balance;
	}
}


///This is used in Encapsulation like for Bank balance protection
//Data protection

