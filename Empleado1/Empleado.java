public abstract class Empleado {
   //final ya no modifica el valor de la variable
   private final String primerNombre;
   private final String apellidoPaterno;
   private final String numeroSeguroSocial;
//metodo permite crear objetos este constructor inicializa las variables les da un valor
   public Empleado(String primerNombre, String apellidoPaterno, String numeroSeguroSocial)
   {
    this.primerNombre = primerNombre;
    this.apellidoPaterno = apellidoPaterno;
    this.numeroSeguroSocial = numeroSeguroSocial;
   }
//al tener final el valor de las variables no cambia y solo se usa getter 
   public String getPrimerNombre(){
    return primerNombre;
   }
   public String getApellidoPaterno(){
    return apellidoPaterno;
   }
   public String getNumeroSeguroSocial(){
    return numeroSeguroSocial;
   }

   @Override
   public String toString()
   {
    return String.format("%s %s%nnumero de seguro social: %s", 
    getPrimerNombre(), getApellidoPaterno(), getNumeroSeguroSocial());
   }
//Metodo abstracto oblicatorio para nuestra clase abstracta
   public abstract double ingresos();
}
