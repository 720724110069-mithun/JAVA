class Consumer {
    int consumerNumber;
    double units;
    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void setPricePerUnit(double price) {
        pricePerUnit = price;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs. " + calculateBill(units));
    }
}

public class Q6_ElectricityBillingSystem {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(501, 100);
        Consumer c2 = new Consumer(502, 150);

        System.out.println("Initial Rate: Rs. " + Consumer.pricePerUnit);
        c1.display();
        c2.display();

        Consumer.setPricePerUnit(6.50);

        System.out.println("Revised Rate: Rs. " + Consumer.pricePerUnit);
        c1.display();
        c2.display();

        System.out.println("Bill for 200 units: Rs. " + Consumer.calculateBill(200));
    }
}
