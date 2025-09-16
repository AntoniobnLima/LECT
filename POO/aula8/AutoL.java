class AutomovelLigeiro extends Veiculo {
    protected String numeroQuadro;
    protected int capacidadeBagageira;
    
    public AutomovelLigeiro(String matricula, String marca, String modelo, int potencia, String numeroQuadro, int capacidadeBagageira) {
        super(matricula, marca, modelo, potencia);
        this.numeroQuadro = numeroQuadro;
        this.capacidadeBagageira = capacidadeBagageira;
    }
}
