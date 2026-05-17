package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//Find the duplicate elements in a list
public class DuplicateElementsList {
	public static void main(String[] args) {
		List<Integer> str = Arrays.asList(1,2,3,4,5,1);
		
	Set<Integer> result = str.stream().filter(c -> Collections.frequency(str, c)>1).collect(Collectors.toSet());
	System.out.println(result);
	}

}
