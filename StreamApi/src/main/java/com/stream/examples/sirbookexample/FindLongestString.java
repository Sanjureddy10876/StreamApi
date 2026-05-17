package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.List;

//Find the longest String in a list
public class FindLongestString {

	public static void main(String[] args) {
		List<String> str = Arrays.asList("cat","dog","elephant");
	String res = str.stream().sorted((a,b) -> b.length()-a.length()).findFirst().get();
		System.out.println(res);
		

	}
	
	
}
