public class StandardConcertProfitCalculator implements IConcertProfitCalculator {

    private static final double BASE_PROFIT_PER_MINUTE = 1500.0 / 60.0; 
    private static final double EXTRA_COST_OUTSIDE_IBERIAN = 800.0;

    @Override
    public double calculateConcertProfit(Concert c) {
        double profit = c.getDuracao() * BASE_PROFIT_PER_MINUTE;

        String localizacao = c.getLocalizacao().toLowerCase();

        boolean isPortugal = localizacao.contains("portugal");
        boolean isSpain = localizacao.contains("espanha") || localizacao.contains("spain");

        if (!isPortugal) {
            profit *= 2; 
        }

        if (!isPortugal && !isSpain) {
            profit -= EXTRA_COST_OUTSIDE_IBERIAN; 
        }

        return profit;
    }
}
