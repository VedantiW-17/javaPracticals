package assignment21dec;

import java.util.Scanner;

public class ElectricalAutoRikshaw extends AutoRikshaw {

    private double batteryCapacity;
    private int drivingRange;
    private double chargingTime;
    
    public static Scanner sc=new Scanner(System.in); 

    public ElectricalAutoRikshaw() {
        super();
    }

    public ElectricalAutoRikshaw(String brand, String model, String color, double price,
            int passengerCapacity, boolean meterAvailable, String autoType) {

        super(brand, model, color, price, passengerCapacity, meterAvailable, autoType);
    }

    public ElectricalAutoRikshaw(String brand, String model, String color, double price,
            int passengerCapacity, boolean meterAvailable, String autoType,
            double batteryCapacity, int drivingRange, double chargingTime) {

        super(brand, model, color, price, passengerCapacity, meterAvailable, autoType);

        this.batteryCapacity = batteryCapacity;
        this.drivingRange = drivingRange;
        this.chargingTime = chargingTime;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getDrivingRange() {
        return drivingRange;
    }

    public void setDrivingRange(int drivingRange) {
        this.drivingRange = drivingRange;
    }

    public double getChargingTime() {
        return chargingTime;
    }

    public void setChargingTime(double chargingTime) {
        this.chargingTime = chargingTime;
    }

    public void acceptElectricalAutoData() {

        acceptAutoData();

        System.out.println("Enter the Battery Capacity:- ");
        setBatteryCapacity(sc.nextDouble());

        System.out.println("Enter the Driving Range:- ");
        setDrivingRange(sc.nextInt());

        System.out.println("Enter the Charging Time:- ");
        setChargingTime(sc.nextDouble());

        sc.nextLine();
    }

    public void displayElectricalAutoData() {

        displayAutoData();

        System.out.println("Battery Capacity:- " + getBatteryCapacity());
        System.out.println("Driving Range:- " + getDrivingRange());
        System.out.println("Charging Time:- " + getChargingTime());
    }
}


