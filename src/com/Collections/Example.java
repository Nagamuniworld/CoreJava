package com.Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Example {
	public static void main(String[] args) {
		List<String> employees = new ArrayList<>();
		employees.add("Naga");
		employees.add("Muni");
		
		System.out.println(employees);
		
		Set<Integer> accountNumber = new HashSet<>();
		accountNumber.add(1235486);
		accountNumber.add(8502366);
		accountNumber.add(78946513);
		accountNumber.add(78946513);
		
		System.out.println(accountNumber);
		
		Map<Integer, String> employees1= new HashMap<>();
		employees1.put(101, "Nagamuni");
		employees1.put(102, "Nagamuni");
		employees1.put(103, "NagaRaju");
		
		System.out.println(employees1);
		
	}
}
