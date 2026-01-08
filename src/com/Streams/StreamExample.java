package com.Streams;

import java.util.Arrays;
import java.util.List;

public class StreamExample {
	public static void main(String[] args) {
		List<Integer> ages = Arrays.asList(12,21,25,30);
		ages.stream()
			.filter(a -> a >=13)
			.forEach(System.out::println);
	}
}
