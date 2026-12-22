import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.*;



public class ConcertManager {
    private Map<Integer, Concert> concertMap;
    private IConcertProfitCalculator profitCalculator;

    public ConcertManager() {
        this.concertMap = new HashMap<>();
        this.profitCalculator = new StandardConcertProfitCalculator();
    }

    public void addConcert(Concert c) {
        concertMap.put(c.getId(), c);
    }

    public void removeConcert(int id) {
        concertMap.remove(id);
    }

    public Concert getConcert(int id) {
        return concertMap.get(id);
    }

    public double calculateConcertProfit(int id) {
        Concert c = concertMap.get(id);
        if (c == null) return -1;
        return profitCalculator.calculateConcertProfit(c);
    }

    public void printAllConcerts() {
        for (Concert c : concertMap.values()) {
            System.out.println(c);
        }
    }

    public void sortConcertsByProfit() {
    Map<String, List<Concert>> grouped = new TreeMap<>();
    DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");

    for (Concert c : concertMap.values()) {
        String month = c.getDataTempo().format(monthFormatter);

    
        if (!grouped.containsKey(month)) {
            grouped.put(month, new ArrayList<>());
        }

        grouped.get(month).add(c);
    }

    for (String month : grouped.keySet()) {
        System.out.println("\n--- Mês: " + month + " ---");

        List<Concert> list = grouped.get(month);
        list.sort((a, b) -> Double.compare(
                profitCalculator.calculateConcertProfit(b),
                profitCalculator.calculateConcertProfit(a)
        ));

        for (Concert c : list) {
            System.out.printf("%s | Lucro: %.2f €%n", c, profitCalculator.calculateConcertProfit(c));
        }
    }
    }
   
    
    public void readFile(String fich) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    int maxId = 0;

    try {
        Scanner scanner = new Scanner(new File(fich));

        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine();
            String[] campos = linha.split(";");
            if (campos.length < 4) continue;

            try {
                int id = Integer.parseInt(campos[0].trim());
                double duracao = Double.parseDouble(campos[1].trim());
                String local = campos[2].trim();
                String data = campos[3].trim();

                Concert concert = new Concert(id, duracao, local, data);
                addConcert(concert);

                if (id > maxId) {
                    maxId = id;
                }
            } catch (Exception e) {
                System.out.println("Linha ignorada: " + linha);
            }
        }

        scanner.close();

    } catch (Exception e) {
        System.out.println("Erro ao ler ficheiro: " + e.getMessage());
    }
}

    
    public void writeFile(String fich) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try {
         PrintWriter writer = new PrintWriter(fich);
            for (Concert c : concertMap.values()) {
                double lucro = profitCalculator.calculateConcertProfit(c);
                String linha = String.format("%d;%.2f;%s;%s;%.2f",
                        c.getId(),
                        c.getDuracao(),
                        c.getLocalizacao(),
                        c.getDataTempo().format(formatter),
                        lucro
                );
                writer.println(linha);
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao escrever no ficheiro: " + e.getMessage());
        }
    }
}

