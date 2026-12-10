// Import the Scanner class to read user input from the keyboard
import java.util.Scanner;

// Exercise: read one value of each basic type from the keyboard and print them
public class KeyboardInput {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Create a single Scanner to read from the keyboard (System.in)
        Scanner keyboard = new Scanner(System.in);

        // Variable declarations: one for each type we are going to read
        int integerNumber;
        double decimalNumber;
        String text;
        boolean booleanValue;

        // Read an int
        System.out.print("Enter an integer: ");
        integerNumber = keyboard.nextInt();

        // Read a double. The decimal separator depends on the system language:
        // on a computer set to Spanish you type 3,5 instead of 3.5
        System.out.print("Enter a decimal number: ");
        decimalNumber = keyboard.nextDouble();

        // nextInt() and nextDouble() read the number but leave the Enter key
        // (line break) in the buffer. This extra nextLine() consumes it;
        // without it, the next nextLine() would return an empty text.
        keyboard.nextLine();

        // Read a whole line of text (it can contain spaces)
        System.out.print("Enter a text: ");
        text = keyboard.nextLine();

        // Read a boolean: only true or false are accepted
        System.out.print("Enter a boolean (true/false): ");
        booleanValue = keyboard.nextBoolean();

        // Print every value that was read
        System.out.println("The integer is: " + integerNumber);
        System.out.println("The decimal number is: " + decimalNumber);
        System.out.println("The text is: " + text);
        System.out.println("The boolean is: " + booleanValue);

        // Close the Scanner when we no longer need it
        keyboard.close();
    }
}
