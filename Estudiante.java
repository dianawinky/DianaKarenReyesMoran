import java.util.Date;

public class Estudiante extends Persona {
    private String id;
    private double promCalif;
    private String carrera;
    private String titulo;
    private int anioGraduacion;

    public Estudiante(String nombre, String apellidoPaterno, String apellidoMaterno,
                      Date fechaNacimiento, String id, String carrera, String titulo, int anioGraduacion) {
        super(nombre, apellidoPaterno, apellidoMaterno, fechaNacimiento);
        this.id = id;
        this.carrera = carrera;
        this.titulo = titulo;
        this.anioGraduacion = anioGraduacion;
        this.promCalif = 0.0;
    }

    public String getId() { return id; }
    public double getPromCalif() {
    	return promCalif; }
    public String getCarrera() { 
    	return carrera; }
    public String getTitulo() {
    	return titulo; }
    public int getAnioGraduacion() {
    	return anioGraduacion; }

    public void cambiarCarrera(String nuevaCarrera) {
        this.carrera = nuevaCarrera;
    }

    public void calcularPromedio(String[] calificaciones) {
        double suma = 0;
        for (String c : calificaciones) {
            suma += convertirCalificacion(c);
        }
        this.promCalif = suma / calificaciones.length;
    }

    private double convertirCalificacion(String calif) {
        switch (calif) {
            case "A": return 4;
            case "A-": return 3.67;
            case "B+": return 3.33;
            case "B": return 3;
            case "B-": return 2.67;
            case "C+": return 2.33;
            case "C": return 2;
            case "D": return 1;
            case "F": return 0;
            default: return 0;
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + obtenerNombreCompleto() +
               "\nFecha Nacimiento: " + obtenerFechaFormateada() +
               "\nID: " + id +
               "\nPromedio: " + promCalif +
               "\nCarrera: " + carrera +
               "\nTítulo: " + titulo +
               "\nAño de Graduación: " + anioGraduacion;
    }
}
