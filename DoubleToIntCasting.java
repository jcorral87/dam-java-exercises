// Exercise: convert a decimal number (double) to an integer (int)
public class DoubleToIntCasting {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // double variable (number with decimals) with the value 8.3
        double decimalNumber = 8.3;

        // Convert the double to an int with an explicit cast: (int).
        // Casting truncates the decimals, it does not round, so 8.3 becomes 8.
        int integerNumber = (int) decimalNumber;

        // Print the result. Output: 8
        System.out.println(integerNumber);
    }
}
