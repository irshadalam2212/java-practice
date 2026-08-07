package Module2;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product();
        Product product2 = new Product("Mobile Phone");
        Product product3 = new Product("Laptop", 50000.00);
        Product product4 = new Product("Television", 42000.00, 5);
        // product1.displayProduct();
        // product2.displayProduct();
        // product3.displayProduct();
        // product4.displayProduct();

        Car car1 = new Car();
        Car car2 = new Car("Toyota");
        Car car3 = new Car("Honda", "City");
        Car car4 = new Car("BMW", "X5", 2025, 7500000);

        Patient p1 = new Patient(25.5, 101);
        Patient p2 = new Patient(-5, 102);

        p1.display();
        p2.display();

        // car4.displayDetails();
    }
}

class Product {
    private String name;
    private double price;
    private int quantity;

    Product() {
    }

    Product(String name) {
        this.name = name;
    }

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayProduct() {
        System.out.println("Name: " + name);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity);
    }
}

class Car {
    private String brand;
    private String model;
    private int makeYear;
    private double price;

    // constructors
    Car() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.makeYear = 0;
        this.price = 0;
    }

    Car(String brand) {
        this();
        this.brand = brand;
    }

    Car(String brand, String model) {
        this(brand);
        this.model = model;
    }

    Car(String brand, String model, int makeYear) {
        this(brand, model);
        this.makeYear = makeYear;
    }

    Car(String brand, String model, int makeYear, double price) {
        this(brand, model, makeYear);
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0;
        }
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Make year: " + makeYear);
        System.out.println("Price: " + price);
    }
}

class Patient {
    private double age;
    private int id;

    Patient(double age, int id) {
        if (age >= 0) {
            this.age = age;
        } else {
            this.age = 0;
        }
        if (id > 0) {
            this.id = id;
        } else {
            this.id = 0;
        }
    }

    double getAge() {
        return age;
    }

    int getId() {
        return id;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Age: " + age);
    }
}