// Class to store and process student result
class Student {

    // Basic student information
    String name;
    int roll;

    // Array to store marks of 5 subjects
    int[] marks = new int[5];

    double percentage;
    int attendance;

    // Method to calculate percentage
    void calculatePercentage() {
        int sum = 0;

        // Loop to add all subject marks
        for (int i = 0; i < 5; i++) {
            sum += marks[i];
        }

        // Calculate average
        percentage = sum / 5.0;
    }

    // Method to assign grade based on percentage
    char grade() {
        if (percentage >= 85) return 'A';
        else if (percentage >= 70) return 'B';
        else if (percentage >= 50) return 'C';
        else return 'F';
    }

    // Method to check scholarship eligibility
    boolean scholarship(double per, int att) {
        return (per > 85 && att > 90);
    }

    // Method to display student result
    void display() {
        System.out.println("Name: " + name +
                " | Percentage: " + percentage +
                " | Grade: " + grade() +
                " | Scholarship: " +
                scholarship(percentage, attendance));
    }
}

// Main class
public class ResultSystem {

    public static void main(String[] args) {

        // Create array to store student objects
        Student[] students = new Student[5];

        String[] names = {"Ali", "Ahmed", "Sara", "Bilal", "Sahar"};

        // Initialize student data
        for (int i = 0; i < students.length; i++) {
            students[i] = new Student();

            students[i].name = names[i];
            students[i].roll = i + 1;
            students[i].attendance = 95;

            // Assign marks
            for (int j = 0; j < 5; j++) {
                students[i].marks[j] = 80 + i + j;
            }

            students[i].calculatePercentage();
            students[i].display();
        }

        // Find topper
        Student topper = students[0];

        for (Student s : students) {
            if (s.percentage > topper.percentage) {
                topper = s;
            }
        }

        System.out.println("Topper of the class: " + topper.name);
    }
}