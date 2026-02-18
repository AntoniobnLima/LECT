public class Retangulo extends FiguraGeometrica {
    private double comprimento;
    private double altura;

    public Retangulo(double comprimento, double altura) {
        setDimensoes(comprimento, altura);
    }

    public void setDimensoes(double comprimento, double altura) {
        if (comprimento <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Comprimento e altura devem ser positivos.");
        }
        this.comprimento = comprimento;
        this.altura = altura;
    }

    @Override
    public double area() {
        return comprimento * altura;
    }

    @Override
    public double perimetro() {
        return 2 * (comprimento + altura);
    }

    @Override
    public String toString() {
        return "Retângulo: Comprimento = " + comprimento + ", Altura = " + altura;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Retangulo)) return false;
        Retangulo outro = (Retangulo) obj;
        return comprimento == outro.comprimento && altura == outro.altura;
    }
}
