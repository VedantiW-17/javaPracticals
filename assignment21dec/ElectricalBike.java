package assignment21dec;

import java.util.Scanner;

public class ElectricalBike extends Bike {

    private double batteryCapacity;
    private int drivingRange;
    private double chargingTime;

    public static Scanner sc=new Scanner(System.in);
    
    public ElectricalBike() {
        super();
    }

    public ElectricalBike(String brand, String model, String color, double price,
            int engineCC, String bikeType, boolean hasGear) {

        super(brand, model, color, price, engineCC, bikeType, hasGear);
    }

    public ElectricalBike(String brand, String model, String color, double price,
            int engineCC, String bikeType, boolean hasGear,
            double batteryCapacity, int drivingRange, double chargingTime) {

        super(brand, model, color, price, engineCC, bikeType, hasGear);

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

    public void acceptElectricalBikeData() {

        acceptBikeData();

        System.out.println("Enter the Battery Capacity:- ");
        setBatteryCapacity(sc.nextDouble());

        System.out.println("Enter the Driving Range:- ");
        setDrivingRange(sc.nextInt());

        System.out.println("Enter the Charging Time:- ");
        setChargingTime(sc.nextDouble());

        sc.nextLine();
    }

    public void displayElectricalBikeData() {

        displayBikeData();

        System.out.println("Battery Capacity:- " + getBatteryCapacity());
        System.out.println("Driving Range:- " + getDrivingRange());
        System.out.println("Charging Time:- " + getChargingTime());
    }
}


