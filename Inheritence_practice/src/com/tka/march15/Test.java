package com.tka.march15;

public class Test {
public static void main (String[]args) {
//	A a =new A();
//	System.out.println(a.a);
//	System.out.println(a.b);
//	a.m1();
//	a.m2();
//	B b = new B(); //Differenhjjt scenarios
//	System.out.println(b.a);
//    System.out.println(b.b);
//    System.out.println(b.c);
//	b.m1();
//	b.m2();
	//assign sub class with parent class
	A a = new B();
	System.out.println(a.a);
	System.out.println(a.b);
	a.m1();
	a.m2();
}

}