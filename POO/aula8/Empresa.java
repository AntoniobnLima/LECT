import java.util.ArrayList;
import java.util.List;


class EmpresaAluguer {
    private String nome, codigoPostal, email;
    private List<Veiculo> veiculos = new ArrayList<>();
    
    public EmpresaAluguer(String nome, String codigoPostal, String email) {
        this.nome = nome;
        this.codigoPostal = codigoPostal;
        this.email = email;
    }
    
    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
    }
    
    public Veiculo veiculoMenosKm() {
        return veiculos.stream().min((v1, v2) -> Integer.compare(v1.distanciaTotal(), v2.distanciaTotal())).orElse(null);
    }
}