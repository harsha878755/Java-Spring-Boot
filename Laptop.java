
package Constructor;

public class Laptop {

    String brand;
    String model;
    double price;
    Laptop(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
    public static void main(String[] args) {
        Laptop l1 = new Laptop("Dell", "Inspiron 15", 55000);
        Laptop l2 = new Laptop("HP", "Pavilion", 65000);
        Laptop l3 = new Laptop("Lenovo", "ThinkPad", 75000);
        System.out.println("Laptop 1 Details:");
        l1.display();
        System.out.println("\nLaptop 2 Details:");
        l2.display();
        System.out.println("\nLaptop 3 Details:");
        l3.display();
    }
}
