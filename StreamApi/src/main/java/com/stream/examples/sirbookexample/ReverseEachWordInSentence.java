package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.stream.Collectors;

//Reverse each word in a sentence
public class ReverseEachWordInSentence {
	public static void main(String[] args) {
		String str = "kodewala is java training academy";
		
	String result = Arrays.stream(str.split(" ")).map(word -> new StringBuilder(word).reverse())
		.collect(Collectors.joining(" "));
	System.out.println(result);
	}

}
