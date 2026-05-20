package com.tka.jan22;

public class Puneproject {
	static void checkAge(int age) throws AgeTooSmallException {

        if (age < 18) {
            throw new AgeTooSmallException("Age is too small. Minimum age is 18.");
        } 
        else if (age > 75) {
//            throw new AgeTooHighException("Age is too high. Maximum age is 75.");
        } 
        else {
            System.out.println("Welcome to Pune RTO website");
        }
    }
	public static void main(String[] args) {

        int age = 25; // change age to test

        try {
            checkAge(age);
        } 
        catch (AgeTooSmallException e) {
            System.out.println(e.getMessage());
        } 
//        catch (AgeTooHighException e) {
//            System.out.println(e.getMessage());
        }
    }

