// Exercise: difference between pre-increment (++x) and post-increment (x++)
public class Incremento {

    // Main method: the program's entry point
    public static void main(String[] args) {

        // Integer variable with initial value 10
        int x = 10;

        System.out.println(x);    // prints 10
        x++;                      // adds 1: x becomes 11
        System.out.println(x);    // prints 11
        System.out.println(++x);  // pre-increment: adds 1 first (x = 12), then prints 12
        System.out.println(x++);  // post-increment: prints 12 first, then adds 1 (x = 13)
        System.out.println(x);    // prints 13
        System.out.println(x++);  // prints 13, then x becomes 14
        System.out.println(++x);  // x becomes 15, then prints 15
        System.out.println(++x);  // x becomes 16, then prints 16
    }
}
