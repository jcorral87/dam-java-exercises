// Import the Scanner class to read user input from the keyboard
import java.util.Scanner;

// Exercise: ask for an integer and tell whether it is even or odd
public class EvenOddChecker {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Create a single Scanner to read from the keyboard (System.in)
        Scanner keyboard = new Scanner(System.in);

        // Ask for the number (print keeps the cursor on the same line) and read it
        System.out.print("Enter an integer: ");
        int number = keyboard.nextInt();

        // The % (modulo) operator returns the remainder of a division.
        // If the remainder of dividing by 2 is 0, the number is even.
        int remainder = number % 2;

        // If the remainder is 0, the number is even; otherwise it is odd
        if (remainder == 0) {
            System.out.println("The number " + number + " is even.");
        } else {
            System.out.println("The number " + number + " is odd.");
        }
    }
}
