package assignment21dec;

import java.util.Scanner;

public class Bike extends Vehicle {

    private int engineCC;
    private String bikeType;
    private boolean hasGear;
    
    private static Scanner sc=new Scanner(System.in);

    public Bike() {
        super();
    }

    public Bike(String brand, String model, String color, double price) {
        super(brand, model, color, price);
    }

    public Bike(String brand, String model, String color, double price,
            int engineCC, String bikeType, boolean hasGear) {

        super(brand, model, color, price);
        this.engineCC = engineCC;
        this.bikeType = bikeType;
        this.hasGear = hasGear;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public String getBikeType() {
        return bikeType;
    }

    public void setBikeType(String bikeType) {
        this.bikeType = bikeType;
    }

    public boolean isHasGear() {
        return hasGear;
    }

    public void setHasGear(boolean hasGear) {
        this.hasGear = hasGear;
    }

    public void acceptBikeData() {
    	    acceptData();
        System.out.println("Enter the Engine CC:- ");
        setEngineCC(sc.nextInt());
        System.out.println("Enter the Bike Type:- ");
        setBikeType(sc.nextLine());
        System.out.println("Does Bike have Gear (true/false):- ");
        setHasGear(sc.nextBoolean());
        sc.nextLine();
    }

    public void displayBikeData() {

        displayData();

        System.out.println("Engine CC:- " + getEngineCC());
        System.out.println("Bike Type:- " + getBikeType());
        System.out.println("Has Gear:- " + isHasGear());
    }
}


