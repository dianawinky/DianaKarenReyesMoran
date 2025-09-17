public class Sombras extends Maquillaje {
    private String paleta;
    private String pigmentacion;

    public Sombras(String marca, String pais, String paleta, String pigmentacion) {
        super(marca, pais);
        this.paleta = paleta;
        this.pigmentacion = pigmentacion;
    }

    public String getPaleta() {
        return paleta;
    }

    public void setPaleta(String paleta) {
        this.paleta = paleta;
    }

    public String getPigmentacion() {
        return pigmentacion;
    }

    public void setPigmentacion(String pigmentacion) {
        this.pigmentacion = pigmentacion;
    }

    @Override
    public String tipoProducto() {
        return "Sombras - Pigmentación: " + getPigmentacion();
    }
}
