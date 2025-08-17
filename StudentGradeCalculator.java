import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables to store student details and marks
        String studentName;
        int numSubjects;
        double totalMarks = 0;
        double percentage;

        // Input: Get student name
        System.out.print("Enter the student's name: ");
        studentName = scanner.nextLine();

        // Input: Get the number of subjects
        System.out.print("Enter the number of subjects: ");
        numSubjects = scanner.nextInt();

        // Input: Enter marks for each subject
        double[] marks = new double[numSubjects]; // Array to store marks
        System.out.println("Enter the marks for each subject:");
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextDouble();
            totalMarks += marks[i]; // Accumulate the total marks
        }

        // Calculate percentage
        percentage = (totalMarks / (numSubjects * 100)) * 100;

        // Determine grade based on percentage
        String grade;
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Output results
        System.out.println("\n=== STUDENT GRADE REPORT ===");
        System.out.println("Student Name: " + studentName);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        // Close the scanner
        scanner.close();
    }
}