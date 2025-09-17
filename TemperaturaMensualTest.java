package Programas;
import java.util.Scanner;

public class TemperaturaMensualTest {
    public static void main(String[] args) {
        String[] ciudades = {"Ciudad1", "Ciudad2", "Ciudad3"};
        double[][] temperaturas = {
            {30.5, 31.2, 29.8, 32.1, 28.5, 30.0, 31.3, 32.0, 29.5, 30.6, 31.1, 32.5, 30.8, 29.9, 31.2, 30.7, 31.4, 29.6, 28.7, 30.5, 31.1, 32.0, 29.9, 30.5, 31.7, 32.3, 30.9, 29.8, 31.5, 30.3, 31.0},
            {25.1, 26.0, 24.8, 26.5, 23.0, 24.2, 25.3, 26.0, 23.9, 25.6, 26.1, 26.8, 25.4, 24.8, 26.2, 25.7, 26.3, 24.5, 23.6, 25.2, 26.0, 26.4, 24.5, 25.1, 26.5, 26.9, 25.3, 24.2, 26.0, 25.0, 26.1},
            {18.0, 19.2, 17.8, 19.5, 16.3, 17.6, 18.7, 19.0, 17.5, 18.6, 19.1, 19.7, 18.5, 17.8, 19.2, 18.9, 19.3, 17.5, 16.9, 18.1, 19.0, 19.6, 17.4, 18.5, 19.3, 19.7, 18.2, 17.1, 19.0, 18.5, 19.1}
        };

        TemperaturaMensual obj = new TemperaturaMensual(temperaturas, ciudades);

        for (String ciudad : ciudades) {
           
            System.out.println("Resultados para " + ciudad + ":"+"Suma de temperaturas: " + obj.calcularSuma(ciudad)+"Promedio de temperaturas: " + obj.calcularPromedio(ciudad)+"Temperatura máxima: " + obj.calcularMaximo(ciudad)+"Temperatura mínima: " + obj.calcularMinimo(ciudad));
        
        }
    }
}
