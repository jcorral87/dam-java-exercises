// Public class named ConversionNumero.
// In Java all code lives inside a class, and the file must have the same name: ConversionNumero.java
public class ConversionNumero {

    // Main method: the program's entry point, the first thing that runs.
    // String[] args holds any arguments passed when starting the program (not used here).
    public static void main(String[] args) {

        // Declare a double variable (number with decimals) and assign it the value 8.3
        double numero_real = 8.3;

        // Convert the double to an int (whole number) with an explicit cast: (int).
        // Casting truncates the decimals, it does not round, so 8.3 becomes 8.
        int numero_entero = (int) numero_real;

        // Print the value of numero_entero. Output: 8
        System.out.println(numero_entero);
    }
}
