package assignment18dec;

import java.util.Scanner;

public class Metal {
  private String name;
  private String symbol;
  private double density;
  
  private static Scanner sc=new Scanner (System.in);
  
  public Metal() {
	super();
	
}
  public Metal(String name, String symbol, double density) {
	super();
	this.name = name;
	this.symbol = symbol;
	this.density = density;
}
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getSymbol() {
	return symbol;
  }
  public void setSymbol(String symbol) {
	this.symbol = symbol;
  }
  public double getDensity() {
	return density;
  }
  public void setDensity(double density) {
	this.density = density;
  }
  
   public void acceptData() {
	   System.out.println("Enter the metal  name :-");
	   setName(sc.nextLine());
	   System.out.println("Enter the metal symbol name :-");
	   setSymbol(sc.nextLine());
	   System.out.println("Enter the metal density :-");
	   setDensity(sc.nextDouble());
   }
   public void displayData() {
	   System.out.println(" Metal Name :-" +getName());
	   System.out.println("Metal Symbol name :-" + getSymbol());
	   System.out.println("Metal Density :-"+ getDensity());
   }
  
}
