package com.stream.examples.sirbookexample;

import java.util.Map;
import java.util.stream.Collectors;

//Count the frequency of each character in a string
public class CountFrequencyOfString {

	public static void main(String[] args) {
		String input = "bannana";

		Map<Character, Long> result = input.chars().mapToObj(n -> (char) n)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(result);
	}
}
