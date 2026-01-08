package com.Employee;

public class LoginCheck {
    public static void main(String[] args) {
    	String username ="Admin";
    	String password="1234";
    	
    	if (username.equals("Admin")  && password.equals("1234")) {
    		System.out.println("Login Success");
    	}else {
    		System.out.println("Invalid Credentials");
    	}
	}
}
