package assignment21dec;

import java.util.Scanner;

public class AutoRikshaw extends Vehicle {

    private int passengerCapacity;
    private boolean meterAvailable;
    private String autoType;
    
    public static Scanner sc=new Scanner(System.in);


    public AutoRikshaw() {
        super();
    }

    public AutoRikshaw(String brand, String model, String color, double price) {
        super(brand, model, color, price);
    }

    public AutoRikshaw(String brand, String model, String color, double price,
            int passengerCapacity, boolean meterAvailable, String autoType) {

        super(brand, model, color, price);
        this.passengerCapacity = passengerCapacity;
        this.meterAvailable = meterAvailable;
        this.autoType = autoType;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    public boolean isMeterAvailable() {
        return meterAvailable;
    }

    public void setMeterAvailable(boolean meterAvailable) {
        this.meterAvailable = meterAvailable;
    }

    public String getAutoType() {
        return autoType;
    }

    public void setAutoType(String autoType) {
        this.autoType = autoType;
    }

    public void acceptAutoData() {

        acceptData();

        System.out.println("Enter the Passenger Capacity:- ");
        setPassengerCapacity(sc.nextInt());

        System.out.println("Is Meter Available (true/false):- ");
        setMeterAvailable(sc.nextBoolean());

        sc.nextLine();

        System.out.println("Enter the Auto Type:- ");
        setAutoType(sc.nextLine());
    }

    public void displayAutoData() {

        displayData();

        System.out.println("Passenger Capacity:- " + getPassengerCapacity());
        System.out.println("Meter Available:- " + isMeterAvailable());
        System.out.println("Auto Type:- " + getAutoType());
    }
}


