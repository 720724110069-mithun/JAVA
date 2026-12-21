public class Q5 {
    static class Vehicle {
        protected void startEngine() { System.out.println("Vehicle engine started"); }
        protected double calculateMileage() { return 0; }
        public void displayVehicleDetails() { System.out.println("General Vehicle"); }
        public final void serviceVehicle() { System.out.println("Vehicle servicing"); }
    }

    static class PetrolCar extends Vehicle {
        @Override public void startEngine() { System.out.println("Petrol engine ignition started"); }
        @Override public double calculateMileage() { return 18.5; }
        @Override public void displayVehicleDetails() { System.out.println("Petrol Car"); }
    }

    static class ElectricCar extends Vehicle {
        @Override public void startEngine() { System.out.println("Electric motor activated"); }
        @Override public double calculateMileage() { return 8.5; }
        @Override public void displayVehicleDetails() { System.out.println("Electric Car"); }
    }

    static class HybridCar extends Vehicle {
        @Override public void startEngine() { System.out.println("Petrol and electric systems activated"); }
        @Override public double calculateMileage() { return 25.0; }
        @Override public void displayVehicleDetails() { System.out.println("Hybrid Car"); }
    }

    public static void main(String[] args) {
        Vehicle v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();

        System.out.println();
        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();

        System.out.println();
        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " (illustrative value)");
        v.displayVehicleDetails();

        v.serviceVehicle(); // final method is inherited, not overridden
    }
}