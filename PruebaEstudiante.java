import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PruebaEstudiante {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        // Datos personales
        System.out.println("Ingrese nombre:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese apellido paterno:");
        String apPat = sc.nextLine();
        System.out.println("Ingrese apellido materno:");
        String apMat = sc.nextLine();
        System.out.println("Ingrese fecha de nacimiento (Dia/Mes/Año):");
        String fechaStr = sc.nextLine();
        Date fechaNac = formato.parse(fechaStr);

        System.out.println("Ingrese ID de estudiante:");
        String id = sc.nextLine();
        System.out.println("Ingrese carrera:");
        String carrera = sc.nextLine();
        System.out.println("Ingrese título (Licenciatura, Master, Ph.D):");
        String titulo = sc.nextLine();
        System.out.println("Ingrese año de graduación:");
        int anio = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Crear estudiante
        Estudiante est = new Estudiante(nombre, apPat, apMat, fechaNac, id, carrera, titulo, anio);

        // Calificaciones
        System.out.println("¿Cuántas calificaciones desea ingresar?");
        int n = sc.nextInt();
        sc.nextLine();
        String[] califs = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese calificación " + (i + 1) + " (A, A-, B+, B, B-, C+, C, D, F):");
            califs[i] = sc.nextLine();
        }

        // Calcular promedio
        est.calcularPromedio(califs);

        // Mostrar información
        System.out.println("\n DATOS DEL ESTUDIANTE");
        System.out.println(est.toString());

        // Cambio de carrera
        System.out.println("\n¿Desea cambiar de carrera?");
        String resp = sc.nextLine();
        if (resp.equalsIgnoreCase("si")) {
            System.out.println("Ingrese la nueva carrera:");
            String nuevaCarrera = sc.nextLine();
            est.cambiarCarrera(nuevaCarrera);
            System.out.println("Nueva carrera asignada: " + est.getCarrera());
            System.out.println("Fin del programa.");
        } else {
            System.out.println("Fin del programa.");
        }

        sc.close();
    }
}
