// Car.java
class Car extends Vehicle {
    private final String fuelType;

    // Constructor
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // Call Vehicle constructor
        this.fuelType = fuelType;
    }

    // Override displayDetails
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent method
        System.out.println("Fuel Type: " + fuelType);
    }
}
