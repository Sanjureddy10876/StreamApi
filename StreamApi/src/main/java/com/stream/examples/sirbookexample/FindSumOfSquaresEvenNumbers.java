package com.stream.examples.sirbookexample;

import java.util.Arrays;
import java.util.List;

//Find the sum of squares of even numbers
public class FindSumOfSquaresEvenNumbers {
	public static void main(String[] args) {
		List<Integer> str = Arrays.asList(1,2,3,4,5);
	Integer result =str.stream().filter(n -> n % 2==0).mapToInt(n -> n*n).sum();
	System.out.println(result);
	}

}
