import java.util.Date;
import java.text.SimpleDateFormat;

public class Persona {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private Date fechaNacimiento;

    public Persona(String nombre, String apellidoPaterno,
                   String apellidoMaterno, Date fechaNacimiento) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String obtenerNombre() {
    return nombre;
    }
    public String obtenerApellidoPaterno() { 
    return apellidoPaterno;
    }
    public String obtenerApellidoMaterno() {
    return apellidoMaterno;
    }
    public Date obtenerFechaNacimiento() { 
    return fechaNacimiento;
    }
    public String obtenerNombreCompleto() {
        return nombre + " " + apellidoPaterno + " " + apellidoMaterno;
    }

    // Método para mostrar la fecha de forma legible
    public String obtenerFechaFormateada() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(fechaNacimiento);
    }
}
