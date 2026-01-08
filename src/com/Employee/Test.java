package com.Employee;

	class User {
		void login() {
			System.out.println("Login");
		}
	}
	class Admin extends User {
		void UserManages() {
			System.out.println("Admin are checking the properties of Users");
		}
	}
public class Test {
	public static void main(String[] args) {
		Admin a= new Admin();
		a.login();
		a.UserManages();
	}
}

//This for code ReUse like this is the inheritance, one class can extends another class by using Extending keyword.
