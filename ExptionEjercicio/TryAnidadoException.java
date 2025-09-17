public class TryAnidadoException {
    public static void main(String[] args) {
        try {
            int c = args.length;
            int a = 10 / c;
            System.out.println("Resultado:\n" + a);

            try {
                if (c == 1) {
                    a = a / (c - 1); // división por cero si c==1
                    System.out.println("Resultado:\n" + a);
                }

                if (c == 2) {
                    int[] b = {100, 5};
                    b[3] = 0; // índice fuera de rango
                }
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Segunda excepción:\n" + e);
            }
            catch (Exception x) {
                System.out.println("Excepción general. No especifica\n" + x);
            }
        }
        catch (ArithmeticException z) {
            System.out.println("Primera excepción. División por cero\n" + z);
        }
    }
}