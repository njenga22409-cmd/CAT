// Showroom.java
import java.util.Scanner;

class Showroom {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        // Prompt user for input
        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Year: ");
        int year = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Fuel Type: ");
        String fuelType = scanner.nextLine();

        // Create Car object
        Car car = new Car(brand, model, year, fuelType);

        // Display car details
        car.displayDetails();
        }
    }
}
