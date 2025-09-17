public class PruebaInterfazPorPagar {
    public static void main(String[] args) {

        PorPagar[] objetosPorPagar = new PorPagar[6];

        objetosPorPagar[0] = new Factura("01234", "asiento", 2, 375.00);
        objetosPorPagar[1] = new Factura("56789", "llanta", 4, 79.95);
        objetosPorPagar[2] = new EmpleadoAsalariado("John", "Smith", "111-11-1111", 800.00);
        objetosPorPagar[3] = new EmpleadoPorHoras("Karen", "Price", "222-22-2222", 16.75, 40);
        objetosPorPagar[4] = new EmpleadoPorComision("Sue", "Jones", "333-33-3333", 10000, 0.06);
        objetosPorPagar[5] = new EmpleadoBaseMasComision("Bob", "Lewis", "444-44-4444", 5000, 0.04, 300);

        System.out.println("Facturas y Empleados procesados en forma polimórfica:\n");

        for (PorPagar porPagarActual : objetosPorPagar) {
            System.out.printf("%s%nPago vencido: $%,.2f%n%n",
                    porPagarActual.toString(),
                    porPagarActual.obtenerMontoPago());

            if (porPagarActual instanceof EmpleadoPorComision) {
                EmpleadoPorComision emp = (EmpleadoPorComision) porPagarActual;
                System.out.println(" Procesando empleado por comisión:");
                System.out.println("   Ventas brutas: " + emp.obtenerVentasBrutas());
                System.out.println("   Comisión: " + emp.obtenerTarifaComision());
                System.out.printf("   Pago calculado: $%,.2f%n%n", emp.obtenerMontoPago());
            }

            if (porPagarActual instanceof EmpleadoBaseMasComision) {
                EmpleadoBaseMasComision empBase = (EmpleadoBaseMasComision) porPagarActual;

                double salarioBaseAntiguo = empBase.obtenerSalarioBase();
                double nuevoSalarioBase = salarioBaseAntiguo * 1.10;
                empBase.establecerSalarioBase(nuevoSalarioBase);

                System.out.println("Se incrementó el salario base en 10%:");
                System.out.printf("   Salario base anterior: $%,.2f%n", salarioBaseAntiguo);
                System.out.printf("   Nuevo salario base: $%,.2f%n", nuevoSalarioBase);
                System.out.printf("   Nuevo pago calculado: $%,.2f%n%n", empBase.obtenerMontoPago());
            }
        }
    }
}
//try{
