// Import the Scanner class to read user input from the keyboard
import java.util.Scanner;

// Exercise: ask for a grade from 0 to 10 and show its rating
// (if / else if / else chain, Topic 3: structured programming)
public class GradeCalculator {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Create a Scanner object to read from the keyboard (System.in)
        Scanner keyboard = new Scanner(System.in);

        // Ask for the grade and read it as an integer
        System.out.print("Enter your grade (0-10): ");
        int grade = keyboard.nextInt();

        // Conditions are checked from top to bottom and the first true one wins,
        // so the order matters:
        // 1) Validate the range first: anything outside 0-10 is rejected.
        // 2) Then go from the highest grade to the lowest one. If we checked
        //    ">= 5" first, a 9 would be reported as a pass, not as excellent.
        if (grade < 0 || grade > 10) {
            System.out.println("You have entered an invalid value.");
        } else if (grade >= 9) {
            System.out.println("Your grade is: excellent.");
        } else if (grade >= 7) {
            System.out.println("Your grade is: very good.");
        } else if (grade >= 6) {
            System.out.println("Your grade is: good.");
        } else if (grade >= 5) {
            System.out.println("Your grade is: pass.");
        } else {
            // No condition needed: if we get here, the grade is between 0 and 4
            System.out.println("You have failed. You need to study more.");
        }

        // Close the Scanner when we no longer need it
        keyboard.close();
    }
}
