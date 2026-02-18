import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ChargeManager {
    private Map<Integer, Charge> charges;
    private IChargeCostCalculator calculator;


    public ChargeManager() {
        this.charges = new HashMap<>();
        this.calculator = new StandardChargeCostCalculator();
    }

    public void addCharge(Charge t) {
        charges.put(t.getId(), t);
    }

    public boolean removeCharge(int id) {
        return charges.remove(id) != null;
    }

    public Charge getCharge(int id) {
        return charges.get(id);
    }

    public double calculateChargeCost(int id) {
        Charge c = charges.get(id);
        if (c == null) return -1;
        return calculator.calculateChargeCost(c);
    }

    public void printAllCharges() {
        if (charges.isEmpty()) {
            System.out.println("Sem carregamentos registados.");
            return;
        }
        for (Charge c : charges.values()) {
            System.out.printf("%s | Custo: $%.2f\n", c, calculateChargeCost(c.getId()));
        }
    }

    public void sortChargesByCost() {
        List<Charge> sorted = new ArrayList<>(charges.values());
        sorted.sort((c1, c2) -> Double.compare(
            calculateChargeCost(c2.getId()),
            calculateChargeCost(c1.getId()))
        );

        for (Charge c : sorted) {
            System.out.printf("%s | Custo: $%.2f\n", c, calculateChargeCost(c.getId()));
        }
    }

public void readFile(String fich) {
    try (BufferedReader reader = new BufferedReader(new FileReader(fich))) {
        String linha;
        linha = reader.readLine();

        while ((linha = reader.readLine()) != null) {
            String[] partes = linha.split(";");
            if (partes.length < 4) {
                System.out.println("Linha ignorada (formato inválido): " + linha);
                continue;
            }

            int id = Integer.parseInt(partes[0].trim());
            double energia = Double.parseDouble(partes[1].trim());
            String local = partes[2].trim();
            String dataHoraStr = partes[3].trim();

            Charge c = new Charge(id, energia, local, dataHoraStr);

            charges.put(id, c);
        }
    } catch (Exception e) {
        System.out.println("Erro ao ler ficheiro: " + e.getMessage());
        e.printStackTrace();
    }
}




      public void writeFile(String fich) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fich))) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            for (Charge c : charges.values()) {
                double custo = calculateChargeCost(c.getId());
                writer.write(String.format("%d;%.2f;%s;%s;%.2f\n",
                        c.getId(),
                        c.getEnergyConsumed(),
                        c.getLocation(),
                        c.getChargeDateTime().format(formatter),
                        custo));
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever ficheiro: " + e.getMessage());
        }
    }
}
