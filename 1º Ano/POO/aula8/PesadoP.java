class PesadoPassageiros extends Veiculo {
    private String numeroQuadro;
    private int peso, maxPassageiros;
    
    public PesadoPassageiros(String matricula, String marca, String modelo, int potencia, String numeroQuadro, int peso, int maxPassageiros) {
        super(matricula, marca, modelo, potencia);
        this.numeroQuadro = numeroQuadro;
        this.peso = peso;
        this.maxPassageiros = maxPassageiros;
    }
}