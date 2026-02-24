// Class for electricity billing
class Electricity {

    int units;

    // Domestic billing method
    double calculateBill() {
        if (units <= 100) return units * 10;
        else if (units <= 300) return units * 15;
        else return units * 25;
    }

    // Overloaded method for commercial consumers
    double calculateBill(double commercialRate) {
        return units * commercialRate;
    }
}

// Main class
public class ElectricityBill {

    public static void main(String[] args) {

        Electricity e = new Electricity();
        e.units = 200;

        System.out.println("Domestic Bill: " + e.calculateBill());
        System.out.println("Commercial Bill: " + e.calculateBill(30));
    }
}