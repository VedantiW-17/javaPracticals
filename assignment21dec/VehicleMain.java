package assignment21dec;

public class VehicleMain {

    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();
        Truck t = new Truck();
        AutoRikshaw a = new AutoRikshaw();

        ElectricalCar ec = new ElectricalCar();
        ElectricalBike eb = new ElectricalBike();
        ElectricalAutoRikshaw ea = new ElectricalAutoRikshaw();

        System.out.println("----- CAR DETAILS -----");
        c.acceptCarData();
        c.displayCarData();

        System.out.println("----- BIKE DETAILS -----");
        b.acceptBikeData();
        b.displayBikeData();

        System.out.println("----- TRUCK DETAILS -----");
        t.acceptTruckData();
        t.displayTruckData();

        System.out.println("----- AUTO RICKSHAW DETAILS -----");
        a.acceptAutoData();
        a.displayAutoData();

        System.out.println("----- ELECTRICAL CAR DETAILS -----");
        ec.acceptElectricalCarData();
        ec.displayElectricalCarData();

        System.out.println("----- ELECTRICAL BIKE DETAILS -----");
        eb.acceptElectricalBikeData();
        eb.displayElectricalBikeData();

        System.out.println("----- ELECTRICAL AUTO RICKSHAW DETAILS -----");
        ea.acceptElectricalAutoData();
        ea.displayElectricalAutoData();
    }
}


