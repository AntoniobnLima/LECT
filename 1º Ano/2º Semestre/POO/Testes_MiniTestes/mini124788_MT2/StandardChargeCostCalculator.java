import java.time.LocalTime;

public class StandardChargeCostCalculator implements IChargeCostCalculator {

    private static final double BASE_RATE = 0.15;     
    private static final double SUPPLEMENT = 5.00;     
    private static final LocalTime LUNCH_START = LocalTime.of(12, 0);
    private static final LocalTime LUNCH_END = LocalTime.of(14, 0);
    private static final LocalTime DINNER_START = LocalTime.of(19, 0);
    private static final LocalTime DINNER_END = LocalTime.of(21, 0);
    private static final LocalTime NIGHT_START = LocalTime.of(22, 0);
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0); 

    @Override
    public double calculateChargeCost(Charge c) {
        double cost = c.getEnergyConsumed() * BASE_RATE;
        LocalTime chargeTime = c.getChargeDateTime().toLocalTime();

        
        boolean isLunchTime = !chargeTime.isBefore(LUNCH_START) && chargeTime.isBefore(LUNCH_END);
        boolean isDinnerTime = !chargeTime.isBefore(DINNER_START) && chargeTime.isBefore(DINNER_END);

        if (isLunchTime || isDinnerTime) {
            cost += SUPPLEMENT;
        }

        
        boolean isNight = chargeTime.isAfter(NIGHT_START) || chargeTime.isBefore(NIGHT_END);
        if (isNight) {
            cost *= 0.5; 
        }

        return cost;
    }
}

