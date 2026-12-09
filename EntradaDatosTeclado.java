// Import the Scanner class to read user input from the keyboard
import java.util.Scanner;

/**
 * Program that asks for an integer and tells whether it is even or odd.
 * @author jcorr
 */
public class ParImpar {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Create a single Scanner to read from the keyboard (System.in)
        Scanner teclado = new Scanner(System.in);

        // Variable to store the number entered by the user
        int numero_entero;

        // Ask for the number (print keeps the cursor on the same line)
        System.out.print("Introduce un número entero: ");
        numero_entero = teclado.nextInt(); // read an int

        // The % (modulo) operator returns the remainder of a division.
        // Any number divided by 2 leaves remainder 0 if it is even.
        int resto = numero_entero % 2;

        // If the remainder is 0, the number is even; otherwise it is odd
        if (resto == 0) {
            System.out.println("El número introducido " + numero_entero + " es par.");
        } else {
            System.out.println("El número introducido " + numero_entero + " es impar.");
        }
    }
}
