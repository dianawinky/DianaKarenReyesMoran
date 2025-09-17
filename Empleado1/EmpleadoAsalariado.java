// La clase concreta EmpleadoAsalariado extiende a la clase abstracta Empleado
public class EmpleadoAsalariado extends Empleado {

    private double salarioSemanal;

    // constructor
    public EmpleadoAsalariado(String primerNombre, String apellidoPaterno,
        String numeroSeguroSocial, double salario) {
        super(primerNombre, apellidoPaterno, numeroSeguroSocial);

        if(salarioSemanal < 0.0)
        //lanza una nueva exception (error) si el numero ed menor 0
            throw new IllegalArgumentException(
                "El salario semanal debe ser >= 0.0");

        salarioSemanal = salario;
    }

    // establece el salario
    public void establecerSalarioSemanal(double salario) {
        if(salarioSemanal < 0.0)
            throw new IllegalArgumentException(
                "El salario semanal debe ser >= 0.0");

        salarioSemanal = salario;
    }

    // devuelve el salario
    public double obtenerSalarioSemanal() {
        return salarioSemanal;
    }

    // calcula los ingresos; sobrescribe el método abstracto ingresos en Empleado
    @Override
    public double ingresos() {
        return obtenerSalarioSemanal();
    }

    // devuelve representación String de un objeto EmpleadoAsalariado
    @Override
    public String toString() {
        //puedo mandar a llamar cualquiers de los metodos ingrsos o salario:
        return String.format("empleado asalariado: %s%n%s: $%,.2f",
            super.toString(), "salario semanal", obtenerSalarioSemanal());
    }
} // fin de la clase EmpleadoAsalariado