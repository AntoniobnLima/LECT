abstract class Veiculo implements IKmPercorridos {
    protected String matricula, marca, modelo;
    protected int potencia;
    private int kmTotal = 0, ultimoKm = 0;
    
    public Veiculo(String matricula, String marca, String modelo, int potencia) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
    }
    
    @Override
    public void trajeto(int quilometros) {
        this.ultimoKm = quilometros;
        this.kmTotal += quilometros;
    }
    
    @Override
    public int ultimoTrajeto() { return ultimoKm; }
    
    @Override
    public int distanciaTotal() { return kmTotal; }
    
    @Override
    public String toString() {
        return String.format("%s %s %s (%d CV) - %d km percorridos", marca, modelo, matricula, potencia, kmTotal);
    }
}