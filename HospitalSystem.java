// Class to store patient details
class Patient {

    String name;
    int age;
    double temperature;
    int oxygenLevel;

    // Method to check critical condition
    boolean isCritical() {
        return oxygenLevel < 90;
    }

    // Method to assign ward
    String assignWard() {
        if (oxygenLevel < 90) return "ICU";
        else if (oxygenLevel <= 95) return "Emergency Ward";
        else return "General Ward";
    }
}

// Main class
public class HospitalSystem {

    public static void main(String[] args) {

        Patient[] patients = new Patient[3];
        int[] oxygen = {88, 93, 97};

        int criticalCount = 0;

        // Create and assign patient data
        for (int i = 0; i < patients.length; i++) {

            patients[i] = new Patient();
            patients[i].name = "Patient" + (i + 1);
            patients[i].age = 30 + i;
            patients[i].temperature = 98.6 + i;
            patients[i].oxygenLevel = oxygen[i];

            // Display ward
            System.out.println(patients[i].name +
                    " | Ward: " + patients[i].assignWard());

            // Count critical patients
            if (patients[i].isCritical()) {
                criticalCount++;
            }
        }

        System.out.println("Total Critical Patients: " + criticalCount);
    }
}