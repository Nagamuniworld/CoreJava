package com.Employee;

public class TaxService {
	static double calculateTax(double salary) {
		return salary *0.10;
	}
	public static void main(String[] args) {
		System.out.println(calculateTax(1000));
	}
}
