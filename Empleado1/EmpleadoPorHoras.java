public class EmpleadoPorHoras extends Empleado {

    private double horas;
    private double sueldo;

    public EmpleadoPorHoras(String nombre, String apellidoPaterno, String numeroSeguroSocial, double sueldo, double horas) {
        super(nombre, apellidoPaterno, numeroSeguroSocial);
        establecerSueldo(sueldo);
        establecerHoras(horas);
    }

    public void establecerSueldo(double sueldo) {
        if (sueldo < 0.0)
            throw new IllegalArgumentException("El sueldo por hora debe ser >= 0.0");

        this.sueldo = sueldo;
    }

    public double obtenerSueldo() {
        return sueldo;
    }

    public void establecerHoras(double horas) {
        if ((horas < 0.0) || (horas > 168.0))
            throw new IllegalArgumentException("Las horas trabajadas deben estar entre 0.0 y 168.0");

        this.horas = horas;
    }

    public double obtenerHoras() {
        return horas;
    }

    @Override
    public double ingresos() {
        if (obtenerHoras() <= 40.0)
            return obtenerSueldo() * obtenerHoras();
        else
            return 40.0 * obtenerSueldo() + (obtenerHoras() - 40.0) * obtenerSueldo() * 1.5;
    }

    @Override
    public String toString() {
        return String.format("empleado por horas: %s%n%s: $%,.2f%n%s: %,.2f",
            super.toString(), "sueldo por hora", obtenerSueldo(),
            "horas trabajadas", obtenerHoras());
    }
}