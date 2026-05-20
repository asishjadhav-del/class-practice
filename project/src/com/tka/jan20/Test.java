package com.tka.jan20;

public class Test {
	//Globle Variables-instance , static 
	//local variables-
	protected String Name="Ram";
	static String Email="abc"+"Gail.com";
	
	 public static void main(String[] args) {
		 //for Static Data
	String email=	 Test.Email;
		 //For Instance Data
		 Test t= new Test();
		 String name = t.Name;
		//Object creation
	
		 Calculation obj= new Calculation();
		
//		int sum= obj.num1+ obj.num2;
//		System.out.println(sum);
//		System.out.println(obj.Name);
	}

}
