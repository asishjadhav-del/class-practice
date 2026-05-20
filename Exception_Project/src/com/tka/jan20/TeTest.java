package com.tka.jan20;

public class TeTest {
	public static void main(String[] args) throws AgeTooHighException, AgeTooSmallExceptionm {

		int age = 28;
		if (age < 18) {
			throw new AgeTooSmallExceptionm("your not eligible for Rto licence Because Small Age ");

		} else if (age > 75)

		{
			throw new AgeTooHighException("your not eligible for Rto licence because High Age ");
		} else {
			System.out.println("welcome to pune RTO website");
		}

	}
}
