public class Rectangulo extends FigurasGeometricas{
    private double base;
    private double altura;

    public Rectangulo() {
    }
    public Rectangulo(String nombre, byte cantLados, double base, double altura) {
        super (nombre, cantLados);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double areaFigura() {
        return base * altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}
