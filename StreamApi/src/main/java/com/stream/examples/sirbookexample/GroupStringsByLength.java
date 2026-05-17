package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Group strings by their length
public class GroupStringsByLength {
	public static void main(String[] args) {
		
		List<String> str = Arrays.asList("one","two","three","four");
		
		System.out.println(str.stream().collect(Collectors.groupingBy(c -> c.length())));
	}

}
