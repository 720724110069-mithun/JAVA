abstract class Vehicle {
    private final String registrationNumber;
    protected double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRentalAmount(int days);

    void displayRental(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Amount: " + calculateRentalAmount(days));
    }
}

class Car extends Vehicle {
    Car(String number, double rate) {
        super(number, rate);
    }

    double calculateRentalAmount(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {
    Bike(String number, double rate) {
        super(number, rate);
    }

    double calculateRentalAmount(int days) {
        return rentalRate * days;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {
        Vehicle car = new Car("TN38AB1234", 1500);
        Vehicle bike = new Bike("TN38CD5678", 500);

        car.displayRental(3);
        System.out.println();
        bike.displayRental(3);
    }
}
