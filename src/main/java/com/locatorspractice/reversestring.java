package com.locatorspractice;

public class reversestring {

	public static void main(String[] args) {
		
		String original = "Dipak";

		String Reversed = "";

		for (int i = original.length() - 1; i >= 0; i--) {

			Reversed += original.charAt(i);

		}
		
		System.out.println("Reversed: " + Reversed);

	}

}
