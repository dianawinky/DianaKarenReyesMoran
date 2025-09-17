// Demostración de la limpieza de la pila cuando ocurre una excepción
public class UsoDeExcepciones2 {

    public static void main(String args[]) {
        try {
            // Llama al método que lanza la excepción
            lanzaExcepcion();
        } 
        catch (Exception excepcion) {
            // Aquí finalmente se maneja la excepción
            System.err.println("La excepción se manejó en main");
        }
    }

    // Método que genera una excepción
    public static void lanzaExcepcion() throws Exception {
        try {
            System.out.println("Método lanzaExcepcion");
            throw new Exception(); // Genera una excepción
        } 
        catch (RuntimeException runtimeException) {
            // Este bloque NO se ejecuta porque se lanza "Exception", no "RuntimeException"
            System.err.println("La excepción se manejó en el método lanzaExcepcion");
        } 
        finally {
            // Este bloque SIEMPRE se ejecuta aunque la excepción no se atrape aquí
            System.err.println("Finally siempre se ejecuta");
        }
    }
}
