class Vehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    Vehicle(String reg, String brand, double rent) {

        this.registrationNumber = reg;
        this.brand = brand;
        this.rentPerDay = rent;

        System.out.println("Vehicle parameterized constructor");
    }

    Vehicle(Vehicle v) {

        this(v.registrationNumber, v.brand, v.rentPerDay);

        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {

    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor");
    }

    Car(String reg, String brand, double rent,
        int seats, boolean ac) {

        super(reg, brand, rent);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car parameterized constructor");
    }

    Car(Car c) {

        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car copy constructor");
    }

    double calculateRent(int days) {

        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    void display() {

        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Vehiclerental {

    public static void main(String[] args) {

        System.out.println("Full Details:");

        Car c1 = new Car("TN01AB1234", "Toyota",
                         2000, 5, true);

        c1.display();

        System.out.println("Rent for 3 days: " +
                           c1.calculateRent(3));

        System.out.println("\nPlaceholder:");

        Car c2 = new Car();
        c2.display();

        System.out.println("\nCopy:");

        Car c3 = new Car(c1);
        c3.display();
    }
}