package assignment10dec;

import java.util.Scanner;

public class Student {
	
	private String name;
	private int age;
	private int id;
	private long phoneno;
	 
	// Non Parameterized constructor 
	public Student() {
		acceptStudentData();
		showStudentData();
	}
	// Parameterized constructor 
	public Student(String n,int a ,int i, long p) {
		setName(n);
		setAge(a);
		setId(i);
		setPhoneno(p);
		showStudentData();
	}

	public void setName(String n) {
		name = n;
	}

	public String getName() {
		return name;
	}

	public void setAge(int a) {
		age = a;
	}

	public int getAge() {
		return age;
	}
	public void setId(int i) {
		id = i;
	}

	public int getId() {
		return id;
	}
	public void setPhoneno(long p) {
		phoneno= p;
	}

	public long  getPhoneno() {
		return phoneno;
	}
	
	

	public void acceptStudentData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name=");
		setName(sc.next());
		System.out.println("Enter Student age=");
		setAge(sc.nextInt());
		System.out.println("Enter Student Id=");
		setId(sc.nextInt());
		System.out.println("Enter Student Phone Number =");
		setPhoneno(sc.nextLong());

	}

	public void showStudentData() {
		
		System.out.println("Student Name =" + getName());
		System.out.println("Student Age =" + getAge());
		System.out.println("Student Id =" + getId());
		System.out.println("Student Phone Number =" + getPhoneno());


	}
}
