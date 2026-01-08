package com.Employee;
	
	interface OrderService {
		void placeOrder();
	}
	
	class OrderServiceImpl implements OrderService {
		public void placeOrder() {
			System.out.println("Order is placed");
		}
	}
	//This is for Loose coupling(Spring heavily uses this)
	
	
