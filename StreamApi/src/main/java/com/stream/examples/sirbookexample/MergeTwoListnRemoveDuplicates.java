package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Merge two list and remove duplicates
public class MergeTwoListnRemoveDuplicates {
	public static void main(String[] args) {
		List<Integer> str1 = Arrays.asList(1, 2, 3);
		List<Integer> str2 = Arrays.asList(3, 4, 5);

		List<Integer> result = Stream.concat(str1.stream(), str2.stream()).distinct()
				.collect(Collectors.toList());
		System.out.println(result);
	}

}
