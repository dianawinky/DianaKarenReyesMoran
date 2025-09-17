// Ejemplo de manejo de excepciones con entrada de usuario
import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionEntreCeroConManejoDeExcepciones {

    // Método que calcula el cociente
    // Puede lanzar ArithmeticException si el denominador es cero
    public static int cociente(int numerador, int denominador)
            throws ArithmeticException {
        return numerador / denominador;
    }

    public static void main(String args[]) {
        Scanner explorador = new Scanner(System.in);
        boolean continuarCiclo = true; // Controla si se sigue pidiendo entrada

        do {
            try {
                // Solicita datos al usuario
                System.out.print("Introduzca un numerador entero: ");
                int numerador = explorador.nextInt();
                System.out.print("Introduzca un denominador entero: ");
                int denominador = explorador.nextInt();

                // Realiza la división
                int resultado = cociente(numerador, denominador);
                System.out.printf("\nResultado: %d / %d = %d\n",
                                  numerador, denominador, resultado);

                continuarCiclo = false; // Entrada correcta → termina el ciclo
            } 
            catch (InputMismatchException inputMismatchException) {
                // Se ejecuta si el usuario no introduce un número entero
                System.err.printf("\nExcepción: %s\n", inputMismatchException);
                explorador.nextLine(); // Limpia el buffer
                System.out.println("Debe introducir enteros. Intente de nuevo.\n");
            } 
            catch (ArithmeticException arithmeticException) {
                // Se ejecuta si el denominador es cero
                System.err.printf("\nExcepción: %s\n", arithmeticException);
                System.out.println("Cero es un denominador inválido. Intente de nuevo.\n");
            }
        } while (continuarCiclo); // Repite hasta que la entrada sea válida
    }
}
