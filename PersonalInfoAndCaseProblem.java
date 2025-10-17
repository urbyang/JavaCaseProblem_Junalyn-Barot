import java.util.Scanner;

public class PersonalInfoAndCaseProblem {
    public static void main(String[] args) {

        // Display personal information
        System.out.println("=======================================");
        System.out.println("        PERSONAL INFORMATION");
        System.out.println("=======================================");
        System.out.println("Name: Junalyn Barot");
        System.out.println("School ID: 2024303285");
        System.out.println();

        // Case Problem: Conditional Logic (Grading System)
        System.out.println("=======================================");
        System.out.println("     CASE PROBLEM: GRADING SYSTEM");
        System.out.println("=======================================");

        Scanner input = new Scanner(System.in);

        // Get user's score
        System.out.print("Enter your score (0 - 100): ");
        int score = input.nextInt();

        // Determine grade using conditional logic
        String grade;

        if (score >= 90 && score <= 100) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else if (score >= 0) {
            grade = "F";
        } else {
            grade = "Invalid";
        }

        // Display the result
        System.out.println("---------------------------------------");
        if (grade.equals("Invalid")) {
            System.out.println("Invalid score! Please enter a number between 0 and 100.");
        } else {
            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
        }

        input.close();
    }
}
