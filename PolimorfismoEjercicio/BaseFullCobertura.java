public class BaseFullCobertura extends BaseLiquida {
    private String resistencia;

    public BaseFullCobertura(String marca, String pais, String cobertura, String acabado, String resistencia) {
        super(marca, pais, cobertura, acabado);
        this.resistencia = resistencia;
    }

    public String getResistencia() {
        return resistencia;
    }

    public void setResistencia(String resistencia) {
        this.resistencia = resistencia;
    }

    @Override
    public String tipoProducto() {
        return "Base Full Cobertura - Resistencia: " + getResistencia();
    }
}