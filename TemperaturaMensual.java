package Programas;

public class TemperaturaMensual {
    double[][] temperaturas;
    String[] ciudades;
    double sumaTemperaturas;

    public TemperaturaMensual(double[][] temperaturas, String[] ciudades) {
        this.temperaturas = temperaturas;
        this.ciudades = ciudades;
        this.sumaTemperaturas = 0;  
    }

    public TemperaturaMensual() {
    }

    public void setTemperaturas(double[][] temperaturas) {
        this.temperaturas = temperaturas;
    }

    public void setCiudades(String[] ciudades) {
        this.ciudades = ciudades;
    }

    public double[][] getTemperaturas() {
        return temperaturas;
    }

    public String[] getCiudades() {
        return ciudades;
    }

    public double calcularSuma(String ciudad) {
        int ciudadI = -1;

        for (int i = 0; i < ciudades.length; i++) {
            if (ciudades[i].equals(ciudad)) {
                ciudadI = i;
            }
        }

        if (ciudadI == -1) {
            return 0;
        }

        sumaTemperaturas = 0;
        for (int i = 0; i < temperaturas[ciudadI].length; i++) {
            sumaTemperaturas += temperaturas[ciudadI][i];
        }
        return sumaTemperaturas;
    }

    public double calcularPromedio(String ciudad) {
        int ciudadI = -1;
        for (int i = 0; i < ciudades.length; i++) {
            if (ciudades[i].equals(ciudad)) {
                ciudadI = i;
            }
        
        }

        double suma = calcularSuma(ciudad);
        return suma / temperaturas[ciudadI].length;
    }

    public double calcularMaximo(String ciudad) {
        int ciudadI = -1;
        // Buscar el índice de la ciudad sin break
        for (int i = 0; i < ciudades.length; i++) {
            if (ciudades[i].equals(ciudad)) {
                ciudadI = i;
            }
        }

      

        double maximo = temperaturas[ciudadI][0];
        for (int i = 1; i < temperaturas[ciudadI].length; i++) {
            if (temperaturas[ciudadI][i] > maximo) {
                maximo = temperaturas[ciudadI][i];
            }
        }
        return maximo;
    }

    public double calcularMinimo(String ciudad) {
        int ciudadI = -1;
     
        for (int i = 0; i < ciudades.length; i++) {
            if (ciudades[i].equals(ciudad)) {
                ciudadI = i;
            }
        }

      
        double minimo = temperaturas[ciudadI][0];
        for (int i = 1; i < temperaturas[ciudadI].length; i++) {
            if (temperaturas[ciudadI][i] < minimo) {
                minimo = temperaturas[ciudadI][i];
            }
        }
        return minimo;
    }
}
