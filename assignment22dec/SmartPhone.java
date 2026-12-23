package assignment22dec;

import java.util.Scanner;

public class SmartPhone extends Phone {
	private int ram;
	private int storage;
	
	private static Scanner sc=new Scanner(System.in);
	
	public SmartPhone() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SmartPhone(String brand, String color, Double price) {
		super(brand, color, price);
		// TODO Auto-generated constructor stub
	}
	public SmartPhone(int ram, int storage) {
		super();
		this.ram = ram;
		this.storage = storage;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getStorage() {
		return storage;
	}
	public void setStorage(int storage) {
		this.storage = storage;
	}
	

	 public void acceptSmartPhoneData() {
		 acceptData() ;
		 System.out.println();
		 System.out.println("Enter the Ram :-");
		 setRam(sc.nextInt());
		 System.out.println("Enter the Storage :-");
		 setStorage(sc.nextInt());
	 }
	 
	 public void displaySmartPhoneData() {
		 displayData();
		 System.out.println();
		 System.out.println("the Phone Ram :-" + getRam());
		 System.out.println("the Phone Storage :-" + getStorage());
		 
	 }
	
}
