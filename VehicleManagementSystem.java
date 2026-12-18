// Parent class
class Vehicle {
    protected String brand;
    protected String model;
    protected int speed; // in km/h

    public Vehicle(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    public void displayDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Speed : " + speed + " km/h");
    }
}

// Child class: Car
class Car extends Vehicle {
    private int doors;

    public Car(String brand, String model, int speed, int doors) {
        super(brand, model, speed);
        this.doors = doors;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Car Details ---");
        super.displayDetails();
        System.out.println("Doors : " + doors);
    }
}

// Child class: Bike
class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, String model, int speed, boolean hasGear) {
        super(brand, model, speed);
        this.hasGear = hasGear;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Bike Details ---");
        super.displayDetails();
        System.out.println("Has Gear : " + (hasGear ? "Yes" : "No"));
    }
}

// Child class: Truck
class Truck extends Vehicle {
    private double loadCapacity; // in tons

    public Truck(String brand, String model, int speed, double loadCapacity) {
        super(brand, model, speed);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Truck Details ---");
        super.displayDetails();
        System.out.println("Load Capacity : " + loadCapacity + " tons");
    }
}

// Main class
public class VehicleManagementSystem {
    public static void main(String[] args) {
        System.out.println("===== Vehicle Management System =====\n");

        Vehicle car = new Car("Toyota", "Innova", 180, 4);
        Vehicle bike = new Bike("Yamaha", "R15", 140, true);
        Vehicle truck = new Truck("Tata", "Prima", 90, 25.5);

        car.displayDetails();
        System.out.println();

        bike.displayDetails();
        System.out.println();

        truck.displayDetails();
    }
}
