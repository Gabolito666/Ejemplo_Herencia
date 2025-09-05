public class Cuadrado extends FigurasGeometricas {

    private double lado;

    public Cuadrado() {
    }

    public Cuadrado(String nombre, byte cantLados, double lado) {
        super (nombre, cantLados);
        this.lado = lado;
    }

    @Override
    public double areaFigura() {
        return lado * lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
}
