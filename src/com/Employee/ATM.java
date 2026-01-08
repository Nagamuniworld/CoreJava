package com.Employee;

public class ATM {
	public static void main(String[] args) {
		try {
			int withdraw=500;
			int balance=1000;
			if(withdraw>balance) {
				throw new Exception("Insufficient balance");
			}else {
				System.out.println("Amount is successfully draw");
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
