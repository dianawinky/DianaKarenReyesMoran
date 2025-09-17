// Demostración del mecanismo de manejo de excepciones
public class UsoDeExcepciones {

    public static void main(String args[]) {
        try {
            // Llama al método que lanza una excepción
            lanzaExcepcion();
        } 
        catch (Exception excepcion) { 
            // Maneja la excepción relanzada desde lanzaExcepcion()
            System.err.println("La excepción se manejó en main");
        }

        // Llama al método que no lanza excepción
        noLanzaExcepcion();
    }

    // Método que genera una excepción, la atrapa y la vuelve a lanzar
    public static void lanzaExcepcion() throws Exception {
        try {
            System.out.println("Método lanzaExcepcion");
            throw new Exception(); // Genera una excepción
        } 
        catch (Exception excepcion) {
            // La excepción se captura aquí primero
            System.err.println("La excepción se manejó en el método lanzaExcepcion");
            throw excepcion; // Relanza la excepción al método que lo llamó
        } 
        finally {
            // El bloque finally SIEMPRE se ejecuta
            System.err.println("Se ejecutó finally en lanzaExcepcion");
        }
    }

    // Método que no lanza excepción, pero igual ejecuta el finally
    public static void noLanzaExcepcion() {
        try {
            System.out.println("Método noLanzaExcepcion");
        } 
        catch (Exception excepcion) {
            // Este bloque nunca se ejecuta porque no ocurre excepción
            System.err.println(excepcion);
        } 
        finally {
            // Aun sin excepción, este bloque se ejecuta
            System.err.println("Se ejecutó finally en noLanzaExcepcion");
        }

        System.out.println("Fin del método noLanzaExcepcion");
    }
}
