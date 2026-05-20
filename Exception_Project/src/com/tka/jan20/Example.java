package com.tka.jan20;

public class Example {
public static void main (String[]args) {
	int[] numbers = {10,20,30,40,50};
	
	System.out.println(4/5);
	System.out.println(4.0/5);

	System.out.println(4/2);
	try {
		System.out.println(numbers [2] / numbers [5]);
	}
	catch(ArithmeticException e) {
		System.out.println("INFINITY");

	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("array index is invalid");
	}
	System.out.println(4/6);
	System.out.println(4.0/7);

}
}