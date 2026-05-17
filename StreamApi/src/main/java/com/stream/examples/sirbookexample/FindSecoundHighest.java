package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// Find the second-Highest number in a list using streams
public class FindSecoundHighest {
	public static void main(String[] args) {
		List<Integer> str = Arrays.asList(25, 65, 97, 32, 64, 99, 23);

		Optional<Integer> result = str.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println(result);
	}

}
