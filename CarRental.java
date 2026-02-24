// Class to manage car rental
class Car {

    String model;
    int days;
    double rentPerDay;

    // Parameterized constructor
    Car(String model, double rentPerDay, int days) {
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.days = days;
    }

    // Method to calculate total rent
    double totalRent() {
        return rentPerDay * days;
    }

    // Method to calculate discount
    double calculateDiscount() {
        if (days > 15) return totalRent() * 0.10;
        else if (days > 7) return totalRent() * 0.05;
        else return 0;
    }

    // Method to calculate final payable amount
    double finalAmount() {
        return totalRent() - calculateDiscount();
    }
}

// Main class
public class CarRental {

    public static void main(String[] args) {

        Car[] cars = {
                new Car("Civic", 5000, 10),
                new Car("Corolla", 4000, 5),
                new Car("City", 4500, 20),
                new Car("Alto", 2000, 3),
                new Car("Swift", 3000, 12)
        };

        Car highest = cars[0];

        // Display details
        for (Car c : cars) {
            System.out.println(c.model +
                    " | Total: " + c.totalRent() +
                    " | Discount: " + c.calculateDiscount() +
                    " | Final: " + c.finalAmount());

            // Find highest income car
            if (c.finalAmount() > highest.finalAmount()) {
                highest = c;
            }
        }

        System.out.println("Car generating highest income: " + highest.model);
    }
}