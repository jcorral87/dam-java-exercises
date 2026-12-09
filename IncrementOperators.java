// Exercise: difference between pre-increment (++counter) and post-increment (counter++)
public class IncrementOperators {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Integer variable with initial value 10
        int counter = 10;

        System.out.println(counter);    // prints 10
        counter++;                      // adds 1: counter becomes 11
        System.out.println(counter);    // prints 11
        System.out.println(++counter);  // pre-increment: adds 1 first (counter = 12), then prints 12
        System.out.println(counter++);  // post-increment: prints 12 first, then adds 1 (counter = 13)
        System.out.println(counter);    // prints 13
        System.out.println(counter++);  // prints 13, then counter becomes 14
        System.out.println(++counter);  // counter becomes 15, then prints 15
        System.out.println(++counter);  // counter becomes 16, then prints 16
    }
}
