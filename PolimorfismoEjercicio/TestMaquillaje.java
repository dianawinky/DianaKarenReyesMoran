public class TestMaquillaje {
    public static void main(String[] args) {
        
               Labial labial = new Labial("MAC", "EE.UU.", "Rojo", "Mate");
        Sombras sombras = new Sombras("Urban Decay", "EE.UU.", "Naked", "Alta");
        BaseLiquida base = new BaseLiquida("L'Oréal", "Francia", "Media", "Natural");
        BaseFullCobertura baseFull = new BaseFullCobertura("Huda Beauty", "Dubái", "Alta", "Mate", "24h");

       
        Maquillaje[] productos = new Maquillaje[4];
        productos[0] = labial;
        productos[1] = sombras;
        productos[2] = base;
        productos[3] = baseFull;

    
        for (Maquillaje prod : productos) {
            System.out.println("Marca: " + prod.getMarca());
            System.out.println("País: " + prod.getPais());
            System.out.println("Tipo: " + prod.tipoProducto());

            if (prod instanceof BaseFullCobertura) {
                BaseFullCobertura bf = (BaseFullCobertura) prod;
                System.out.println("Cobertura especial: " + bf.getResistencia());
            }

            if (prod instanceof Labial) {
                Labial l = (Labial) prod;
                System.out.println("Color: " + l.getColor());
            }

            System.out.println("---------------------");
        }
    }
}
