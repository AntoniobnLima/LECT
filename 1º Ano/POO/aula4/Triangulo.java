public class Triangulo extends FiguraGeometrica {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double lado1, double lado2, double lado3) {
        setLados(lado1, lado2, lado3);
    }

    public void setLados(double lado1, double lado2, double lado3) {
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            throw new IllegalArgumentException("Os lados devem ser positivos.");
        }
        if (!(lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1)) {
            throw new IllegalArgumentException("Os lados não satisfazem a desigualdade triangular.");
        }
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double area() {
        double s = perimetro() / 2;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    @Override
    public double perimetro() {
        return lado1 + lado2 + lado3;
    }

    @Override
    public String toString() {
        return "Triângulo: Lados = " + lado1 + ", " + lado2 + ", " + lado3;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Triangulo)) return false;
        Triangulo outro = (Triangulo) obj;
        return lado1 == outro.lado1 && lado2 == outro.lado2 && lado3 == outro.lado3;
    }
}

