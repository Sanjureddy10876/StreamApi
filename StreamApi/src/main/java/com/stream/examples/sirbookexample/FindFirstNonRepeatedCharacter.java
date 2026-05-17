package com.stream.examples.sirbookexample;

//Find fist non - repeated character in a string
public class FindFirstNonRepeatedCharacter {
	public static void main(String[] args) {
		String str = "helloH";
	Character result = str.chars().mapToObj(n ->(char) n).filter(c -> str.indexOf(c) == str.lastIndexOf(c))
		.findFirst().get();
	System.out.println(result);
	}

}
