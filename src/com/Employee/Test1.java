package com.Employee;
	class Payment {
		void pay() {
			System.out.println("General Payment is done");
		}
	}
	
	class Creditcard extends Payment {
		void pay() {
			System.out.println("Creditcard payment is done");
		}
	}

public class Test1 {
	public static void main(String[] args) {
		Payment p= new Creditcard();
		p.pay();
		
	}
}

// This is the Polymorphism method.
// This is the update varsion we can develop without removing anything right 
