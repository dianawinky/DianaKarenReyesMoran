 public class PruebaInterfazPorPagar {
    public static void main(String[] args) {
        PorPagar[]objetosPorPagar=new PorPagar[4];
        objetosPorPagar[0]=new Factura("01234", "asiento", 2, 375.000);
        objetosPorPagar[1]=new Factura("56789", "llanta", 4, 79.95);
        objetosPorPagar[2]=new EmpleadoAsalariado("john", "smith", "111-11-111",
         800.000);
        objetosPorPagar[3]=new EmpleadoAsalariado("Lisa", "barns", 
        "888-88-888", 1200.000);

        System.out.println("Facturas y Empleados procesados en forma polimorfica");
        for(PorPagar porPagarActual:objetosPorPagar){
            System.out.printf("%n%s %n%s: $%,.2f%n",porPagarActual.toString(),"pago vencido",
            porPagarActual.obtenerMontoPago());
        }
    }
}
