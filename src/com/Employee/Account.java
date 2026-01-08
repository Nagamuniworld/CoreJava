package com.Employee;

public class Account {
	int accNo;
	double balance;
	
	void deposit(double amount) {
		balance +=amount;
	}
	public static void main(String[] args) {
		Account a= new Account();
		a.accNo=123456;
		a.deposit(5000);
		
		System.out.println(a.balance);
	}
}
