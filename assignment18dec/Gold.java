package assignment18dec;

import java.util.Scanner;

public class Gold extends Metal {
	private double purity;
	private double pricePerGram;

	private static Scanner sc = new Scanner(System.in);
	
	public Gold() {
		super();
		
	}

	public Gold(String name, String symbol, double density) {
		super(name, symbol, density);
		
	}

	public Gold(double purity, double pricePerGram) {
		super();
		this.purity = purity;
		this.pricePerGram = pricePerGram;
	}

	public double getPurity() {
		return purity;
	}

	public void setPurity(double purity) {
		this.purity = purity;
	}

	public double getPricePerGram() {
		return pricePerGram;
	}

	public void setPricePerGram(double pricePerGram) {
		this.pricePerGram = pricePerGram;
	}

	public void acceptGoldData() {
		acceptData();
		System.out.println("Enter the Gold Purity :-");
		setPurity(sc.nextDouble());
		System.out.println("Enter the Gold Price Per Gram :-");
		setPricePerGram(sc.nextDouble());
	}

	public void displayGoldData() {
		displayData();
		System.out.println(" Gold Purity :-" + getPurity());
		System.out.println(" Gold Price Per Gram  :-" + getPricePerGram());
	}
}
