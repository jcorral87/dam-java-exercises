public class EntradaDatosTeclado {
    
        public static void main (String[] args){
        // Se crea un unico Scanner para leer datos por teclado
        Scanner teclado = new Scanner(System.in);

        // Declaración de variables
        int numero_entero;
        double numero_real;
        String cadena;
        boolean booleano;

        // Se leen los datos por teclado
        System.out.println("Introduce un numero entero: ");
        numero_entero = teclado.nextInt();
        System.out.println("Introduce un numero decimal: ");
        numero_real = teclado.nextDouble();
        teclado.nextLine();
        System.out.println("Introduce un cadena: ");
        cadena = teclado.nextLine();
        System.out.println("Introduce un booleano: ");
        booleano = teclado.nextBoolean();

        // Se muestran los datos por pantalla
        System.out.println("El numero entero es: " + numero_entero);
        System.out.println("El numero decimal es: " + numero_real);
        System.out.println("La cadena es: " + cadena);
        System.out.println("El booleano es: " + booleano);
    
    }
}
