public class EmpleadoPorHoras extends Empleado {
    private double sueldo;
    private double horas;
    public EmpleadoPorHoras(String primerNombre, String apellidoPaterno, String numeroSeguroSocial, double sueldo, double horas){
super(primerNombre, apellidoPaterno, numeroSeguroSocial);
if(sueldo <0.0 )
throw new IllegalArgumentException("El sueldo por hora debe ser >=0")
if((horas<0.0)
    }

    
}
