import java.util.Scanner;

// Student Class
class Student {
    private String name;
    private double marks;

    // Constructor
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

// GradeCalculator Class
class GradeCalculator {

    public String calculateGrade(double marks) {

        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "D";
        }
    }
}

// MainApp Class
public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Accept user input
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student marks: ");
        double marks = scanner.nextDouble();

        // Create objects
        Student student = new Student(name, marks);
        GradeCalculator gradeCalculator = new GradeCalculator();

        // Calculate grade
        String grade = gradeCalculator.calculateGrade(student.getMarks());

        // Display results
        System.out.println("\n--- Student Details ---");
        student.displayDetails();
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}