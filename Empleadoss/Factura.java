public class Factura implements PorPagar {
    private final String numeroPieza;
    private final String descripcionPieza;
    private int cantidad;
    private double precioPorArticulo;

    public Factura(String numeroPieza, String descripcionPieza, int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.cantidad = cantidad;

        if (precioPorArticulo < 0.0)
            throw new IllegalArgumentException("El precio por artículo debe ser >= 0.0");

        this.precioPorArticulo = precioPorArticulo;
    }

    public String obtenerNumeroPieza() { return numeroPieza; }
    public String obtenerDescripcionPieza() { return descripcionPieza; }
    public int obtenerCantidad() { return cantidad; }
    public double obtenerPrecioPorArticulo() { return precioPorArticulo; }

    @Override
    public String toString() {
        return String.format("Factura:%nNúmero de pieza: %s (%s)%nCantidad: %d%nPrecio por artículo: $%,.2f",
                obtenerNumeroPieza(), obtenerDescripcionPieza(),
                obtenerCantidad(), obtenerPrecioPorArticulo());
    }

    @Override
    public double obtenerMontoPago() {
        return obtenerCantidad() * obtenerPrecioPorArticulo();
    }
}
