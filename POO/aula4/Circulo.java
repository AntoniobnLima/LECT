public class Circulo extends FiguraGeometrica {
    private double raio;

    public Circulo(double raio) {
        setRaio(raio);
    }

    public void setRaio(double raio) {
        if (raio <= 0) {
            throw new IllegalArgumentException("O raio deve ser positivo.");
        }
        this.raio = raio;
    }

    public double getRaio() {
        return this.raio;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public String toString() {
        return "Círculo: Raio = " + raio;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Circulo)) return false;
        Circulo outro = (Circulo) obj;
        return Double.compare(raio, outro.raio) == 0;
    }
}
