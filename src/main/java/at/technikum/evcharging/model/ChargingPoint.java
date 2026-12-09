package at.technikum.evcharging.model;

/** A Charging Point belongs to one Location and has a fixed Charging Mode. */
public class ChargingPoint {
    private final String id;
    private final ChargingMode chargingMode;
    private OperatingStatus operatingStatus = OperatingStatus.AVAILABLE;

    ChargingPoint(String id, ChargingMode chargingMode) {
        this.id = id;
        this.chargingMode = chargingMode;
    }

    public String getId() {
        return id;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public void setOperatingStatus(OperatingStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("An Operating Status is required");
        }
        operatingStatus = status;
    }
}
