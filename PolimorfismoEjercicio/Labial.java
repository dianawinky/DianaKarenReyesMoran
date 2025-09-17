public class Labial extends Maquillaje {
    private String color;
    private String textura;

    public Labial(String marca, String pais, String color, String textura) {
        super(marca, pais);
        this.color = color;
        this.textura = textura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTextura() {
        return textura;
    }

    public void setTextura(String textura) {
        this.textura = textura;
    }

    @Override
    public String tipoProducto() {
        return "Labial - " + getTextura();
    }
}
