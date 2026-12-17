class Product {
    int productId;
    String name;
    double price;
    static double taxPercentage;

    static {
        taxPercentage = 18.0;
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void setTaxPercentage(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculateFinalPrice(price));
    }
}

public class Q10_ProductInventoryManagement {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Phone", 20000);
        Product p3 = new Product(103, "Headphones", 2000);

        System.out.println("Initial Tax: " + Product.taxPercentage + "%");
        p1.display();
        p2.display();
        p3.display();

        Product.setTaxPercentage(12.0);

        System.out.println("Revised Tax: " + Product.taxPercentage + "%");
        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final price for Rs. 1000: " + Product.calculateFinalPrice(1000));
    }
}
