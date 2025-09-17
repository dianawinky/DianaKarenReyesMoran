public class BaseLiquida extends Maquillaje {
    private String cobertura;
    private String acabado;

    public BaseLiquida(String marca, String pais, String cobertura, String acabado) {
        super(marca, pais);
        this.cobertura = cobertura;
        this.acabado = acabado;
    }

    public String getCobertura() {
        return cobertura;
    }

    public void setCobertura(String cobertura) {
        this.cobertura = cobertura;
    }

    public String getAcabado() {
        return acabado;
    }

    public void setAcabado(String acabado) {
        this.acabado = acabado;
    }

    @Override
    public String tipoProducto() {
        return "Base líquida - " + getAcabado();
    }
}
