
package Constructor;

public class Mobile {

    String brand;
    String model;
    double price;

    // Default Constructor
    Mobile() {
        brand = "Samsung";
        model = "Galaxy S24";
        price = 80000;
    }

    // Display Method
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    // Main Method
    public static void main(String[] args) {

        // Creating object
        Mobile m1 = new Mobile();

        // Calling display method
        m1.display();
    }
}
