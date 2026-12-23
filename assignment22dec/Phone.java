package assignment22dec;

import java.util.Scanner;

public class Phone {
	private String Brand;
	private String color;
	private Double price;
	
	public Phone() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Phone(String brand, String color, Double price) {
		super();
		Brand = brand;
		this.color = color;
		this.price = price;
	}
	public String getBrand() {
		return Brand;
	}
	public void setBrand(String brand) {
		Brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
  
	 public void acceptData() {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the Phone Brand name:- ");
		 setBrand(sc.nextLine());
		 System.out.println("Enter the Phone Color:- ");
		 setColor(sc.nextLine());
		 System.out.println("Enter the Phone Price :- ");
		 setPrice(sc.nextDouble());
	 }
	 
	 public void displayData() {
		 System.out.println("the Phone Brand name:-" + getBrand());
		 System.out.println("the Phone Color name:-" + getColor());
		 System.out.println("the Phone Price:-" + getPrice());
		 
	 }
	
}
