package assignment21dec;

import java.util.Scanner;

public class Vehicle {
	private String brand;
	private String model;
	private String color;
	private double price;
	
	public Vehicle(String brand, String model, String color, double price) {
		super();
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
	}

	
	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}



	private static  Scanner sc=new Scanner(System.in);
	
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	 public void  acceptData() {
		  System.out.println("Enter the  Brand name:- ");
		  setBrand(sc.nextLine());
		  System.out.println("Enter the  Model name:- ");
		  setModel(sc.nextLine());
		  System.out.println("Enter the  Color name:- ");
		  setColor(sc.nextLine());
		  System.out.println("Enter the  Price :- ");
		  setPrice(sc.nextDouble());
		  sc.nextLine();
	 }
	  
	 public void displayData() {
		 System.out.println("the  Brand name:-" + getBrand());
		 System.out.println("the Model name:-" + getModel());
		 System.out.println("the  Color name:-" + getColor());
		 System.out.println("Price :-" + getPrice());
		 
	 }
	
}
