public abstract class Maquillaje {
    private String marca;
    private String pais;

    public Maquillaje(String marca, String pais) {
        this.marca = marca;
        this.pais = pais;
    }

    public String getMarca() {
        return marca;
    }

    public String getPais() {
        return pais;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    // Método abstracto
    public abstract String tipoProducto();
}