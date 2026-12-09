package practicals;

import java.util.Scanner;

public class Car {
	private String carName;
	private String carColor;
	private int carModel;
	private double carPrice;

	public Car(String n, String c, int m, double p) {
		setcarName(n);
		setcarColor(c);
		setcarModel(m);
		setcarPrice(p);
		displayCarProperties();
	}

	public Car() {
		acceptCarProperties();
		displayCarProperties();
	}

	public void setcarName(String n) {
		carName = n;
	}

	public String getcarName() {
		return carName;
	}

	public void setcarColor(String c) {
		carColor = c;
	}

	public String getcarColor() {
		return carColor;
	}

	public void setcarModel(int m) {
		carModel = m;
	}

	public int getcarModel() {
		return carModel;
	}

	public void setcarPrice(double p) {
		carPrice = p;
	}

	public double getcarPrice() {
		return carPrice;
	}

	public void acceptCarProperties() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Car Name = ");
		setcarName(sc.next());
		System.out.println("Enter the Car Color = ");
		setcarColor(sc.next());
		System.out.println("Enter the Car Model = ");
		setcarModel(sc.nextInt());
		System.out.println("Enter the Car Price = ");
		setcarPrice(sc.nextDouble());
	}

	public void displayCarProperties() {
		System.out.println("  Car Name =  " + getcarName());
		System.out.println("  Car Color =  " + getcarColor());
		System.out.println("  Car Model =  " + getcarModel());
		System.out.println("  Car Price =  " + getcarPrice());
	}

}
