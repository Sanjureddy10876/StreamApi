package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// sort Strings by length
public class SortStringByLength {
	public static void main(String[] args) {
		List<String> str = Arrays.asList("kiwi", "apple", "grap", "bannana");

		List<String> result = str.stream().sorted(Comparator.comparingInt(n -> n.length()))
				.collect(Collectors.toList());
		System.out.println(result);
	}

}
