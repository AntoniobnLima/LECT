public class Main {
    public static void main(String[] args) {
        EmpresaAluguer empresa = new EmpresaAluguer("Rent-a-Car", "3810-193", "contato@rentacar.com");
        
        AutomovelLigeiro carro1 = new AutomovelLigeiro("AA-123-BB", "Toyota", "Corolla", 120, "123456789", 450);
        Taxi taxi1 = new Taxi("BB-456-CC", "Mercedes", "Classe E", 150, "987654321", 500, 1001);
        PesadoMercadorias camião = new PesadoMercadorias("CC-789-DD", "Volvo", "FH16", 500, "111222333", 12000, 30000);
        PesadoPassageiros autocarro = new PesadoPassageiros("DD-321-EE", "MAN", "Lion's Coach", 350, "444555666", 16000, 55);
        
        empresa.adicionarVeiculo(carro1);
        empresa.adicionarVeiculo(taxi1);
        empresa.adicionarVeiculo(camião);
        empresa.adicionarVeiculo(autocarro);
        
        Atleta atleta = new Atleta();
        atleta.trajeto(500);
        carro1.trajeto(10000);
        taxi1.trajeto(5000);
        
        Veiculo menosKm = empresa.veiculoMenosKm();
        System.out.println("Veículo com menos km: " + menosKm);
        
        System.out.println("Atleta alugando carro para Berlim...");
        atleta.trajeto(2700);
        menosKm.trajeto(2700);
    }
}