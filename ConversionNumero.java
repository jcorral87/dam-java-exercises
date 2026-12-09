// Declaramos una clase pública llamada ConversionNumero.
// En Java todo el código va dentro de una clase, y el archivo debe llamarse igual: ConversionNumero.java
public class ConversionNumero {

    // Método main: es el punto de entrada del programa, lo primero que se ejecuta.
    // String[] args recoge los argumentos que se le pasen al programa al arrancarlo (aquí no los usamos).
    public static void main(String[] args) {

        // Creamos una variable de tipo double (número con decimales) y le asignamos el valor 8.3
        double numero_real = 8.3;

        // Convertimos el double a int (número entero) con un "casting" explícito: (int).
        // El casting corta los decimales, no redondea, así que 8.3 pasa a ser 8.
        int numero_entero = (int) numero_real;

        // Mostramos por pantalla el valor de numero_entero. Imprimirá: 8
        System.out.println(numero_entero);
    }
}
