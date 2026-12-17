class Vehicle {
    String registrationNumber;
    String vehicleType;
    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static void displayTotal() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}

public class Q7_VehicleRentalManagement {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.displayTotal();

        System.out.println("Vehicle 1 and Vehicle 2 same category: " + Vehicle.sameCategory(v1, v2));
        System.out.println("Vehicle 1 and Vehicle 3 same category: " + Vehicle.sameCategory(v1, v3));
    }
}
