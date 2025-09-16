class Atleta implements IKmPercorridos {
    private int kmTotal = 0, ultimoKm = 0;
    
    @Override
    public void trajeto(int quilometros) {
        this.ultimoKm = quilometros;
        this.kmTotal += quilometros;
    }
    
    @Override
    public int ultimoTrajeto() { return ultimoKm; }
    
    @Override
    public int distanciaTotal() { return kmTotal; }
}