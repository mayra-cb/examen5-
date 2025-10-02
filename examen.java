import java.util.Scanner;

public class Factorial2909 {
    public static int factorial(int n) {
        if (n <= 1) { // Caso base
            return 1;
        } else {
            return n * factorial(n - 1); // Llamada recursiva
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese un número:");
        int numero = teclado.nextInt();

        if (numero < 0) {
            System.out.println("El factorial no está definido para números negativos.");
        } else {
            int resultado = factorial(numero);
            System.out.println("El factorial del número es: " + resultado);
        }

        teclado.close();
    }
}