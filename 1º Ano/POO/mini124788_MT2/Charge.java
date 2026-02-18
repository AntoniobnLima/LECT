import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Charge {
    private static int nextId = 1;
    private final int id;
    private double energyConsumed;
    private String location;
    private LocalDateTime chargeDateTime;


    public Charge(String location, String dateTimeString, double energyConsumed) {
    this.id = nextId++;
    this.energyConsumed = energyConsumed;
    this.location = location;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    this.chargeDateTime = LocalDateTime.parse(dateTimeString, formatter);
}


    public Charge(int id, double energyConsumed, String location, String dateTimeString) {
    this.id = id;
    this.energyConsumed = energyConsumed;
    this.location = location;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    this.chargeDateTime = LocalDateTime.parse(dateTimeString, formatter);
    if (id >= nextId) {
        nextId = id + 1;
    }
}


    // Getters e Setters
    public int getId() {
        return id;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getChargeDateTime() {
        return chargeDateTime;
    }

    public void setEnergyConsumed(double energyConsumed) {
        this.energyConsumed = energyConsumed;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setChargeDateTime(LocalDateTime chargeDateTime) {
        this.chargeDateTime = chargeDateTime;
    }

    @Override
    public String toString() {
        return String.format("Charge #%d - Energia: %.2f KW/h | Local: %s | Data/Hora: %s",
                id, energyConsumed, location, chargeDateTime.toString());
    }
}
