class Customer {
    String name;
    int cartProducts;
    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        cartProducts = 0;
    }

    void addProduct(int quantity) {
        cartProducts += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Products in Cart: " + cartProducts);
    }

    static void displayTotalProducts() {
        System.out.println("Total Products in All Carts: " + totalProducts);
    }
}

public class Q5_OnlineShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Charan");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotalProducts();
    }
}
