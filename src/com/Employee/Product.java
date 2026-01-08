package com.Employee;

public class Product {
	int id;
	String name;
	
	Product (int id, String name){
		this.id=id;
		this.name=name;
	}
	public static void main(String[] args) {
		Product p = new Product(101,"MangoJuice");
		System.out.println(p.name);
		System.out.println(p.id);
	}
}

//This is for the Initialize the Object data from DB/ user input
