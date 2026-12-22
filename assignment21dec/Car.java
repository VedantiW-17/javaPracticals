package assignment21dec;

import java.util.Scanner;

public class Car extends Vehicle {
	private int numberOfDoors;
	private int numberOfSeats;
	private String fuelType;
	
	private static Scanner sc=new Scanner(System.in);

	
	
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(String brand, String model, String color, double price) {
		super(brand, model, color, price);
		// TODO Auto-generated constructor stub
	}

	public Car(String brand, String model, String color, double price, int numberOfDoors, int numberOfSeats,
			String fuelType) {
		super(brand, model, color, price);
		this.numberOfDoors = numberOfDoors;
		this.numberOfSeats = numberOfSeats;
		this.fuelType = fuelType;
	}

	public int getNumberOfDoors() {
		return numberOfDoors;
	}

	public void setNumberOfDoors(int numberOfDoors) {
		this.numberOfDoors = numberOfDoors;
	}

	public int getNumberOfSeats() {
		return numberOfSeats;
	}

	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	
	public void  acceptCarData() {
		acceptData();
		 System.out.println("Enter the  number Of Doors:- ");
		  setNumberOfDoors(sc.nextInt());
		  System.out.println("Enter the  number Of Seats:- ");
		  setNumberOfSeats(sc.nextInt());
		  System.out.println("Enter the Fuel Type:- ");
		  setFuelType(sc.next());
	}
	
	public void displayCarData() {
		displayData();
		System.out.println("the  number Of Doors:-" + getNumberOfDoors());
		System.out.println("the  number Of Seats:-" + getNumberOfSeats());
		System.out.println("the  Fuel Type:-" + getFuelType());
	}

}
