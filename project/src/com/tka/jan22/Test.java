package com.tka.jan22;

public class Test {
public static void main(String[]args) {
	 Animal[] Animals = new Animal[3];
	 
	Animals[0]=new Dog();
	Animals [1]= new Cat();
	Animals [2]= new Cow();
	
//	 for (Animal a : Animals) {
//         a.sound();   // Runtime Polymorphism
	
for (Animal a : Animals) {
	a.sound();
}
}}
