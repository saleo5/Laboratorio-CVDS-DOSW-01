public class Resultados {
    private int maximo;
    private int minimo;
    private int cantidad;
    private String propiedades;

    public Resultados(int maximo, int minimo, int cantidad, String propiedades) {
        this.maximo = maximo;
        this.minimo = minimo;
        this.cantidad = cantidad;
        this.propiedades = propiedades;
    }

    public int getMaximo() {
        return maximo;
    }

    public int getMinimo() {
        return minimo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getPropiedades() {
        return propiedades;
    }

    @Override
    public String toString() {
        return "Resultados {" +
                "maximo=" + maximo +
                ", minimo=" + minimo +
                ", cantidad=" + cantidad +
                ", propiedades='" + propiedades + '\'' +
                '}';
    }
}
