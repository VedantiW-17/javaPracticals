package assignment22dec;

import java.util.Scanner;

public class CellPhone extends Phone {
	private long phoneNumber;
	private int batteryCapacity;
	
	private static Scanner sc=new Scanner(System.in);
	
	public CellPhone() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CellPhone(long phoneNumber, int batteryCapacity) {
		super();
		this.phoneNumber = phoneNumber;
		this.batteryCapacity = batteryCapacity;
	}
	public long getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public int getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(int batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	
	 public void acceptCellPhoneData() {
		 acceptData() ;
		 System.out.println();
		 System.out.println("Enter the  Phone Number :-");
		 setPhoneNumber(sc.nextLong());
		 System.out.println("Enter the Battery Capacity :-");
		 setBatteryCapacity(sc.nextInt());
	 }
	 public void displayCellPhoneData() {
		 displayData();
		 System.out.println();
		 System.out.println("the Phone Number :- " + getPhoneNumber());
		 System.out.println("the Battery Capacity:- " + getBatteryCapacity());
		 
	 }

}
