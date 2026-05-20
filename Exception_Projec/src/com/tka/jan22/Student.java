package com.tka.jan22;

public class Student {
	private int id;
	private String name;
	private int age;
	private double marks;
	private String email;

	// treat as normal instance method
	public Student(int id, String name, int age, double marks) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.marks = marks;

	}

	public Student(int id, String name, int age, double marks, String Studentemail) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.marks = marks;
		this.email = Studentemail;
	}

	public void DisplayStudentData() {

		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
		System.out.println(marks);
		System.out.println(email);
	}

	/// same name as class
	///// it has no return type
	///// itexcecutes automaticall while object Creation
	///// intializes object
	///
	///
	public Student() {

		System.out.println("Constructor called");
	}

	public static void main(String[] args) {
		Student st1 = new Student();
		Student st2 = new Student(101, "Ram Shinde", 22, 90.78);
		st2.DisplayStudentData();
		System.out.println("____________________________");
		Student st3 = new Student(102, "Shyam Chaudhari", 24, 91.78,"shaym@gamil.com");
	st3.DisplayStudentData();
	}

}
