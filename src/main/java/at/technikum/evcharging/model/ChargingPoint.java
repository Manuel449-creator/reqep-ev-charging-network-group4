package at.technikum.evcharging.model;
/** Belongs to one Location; its Charging Mode cannot change. */
public final class ChargingPoint {
    private final String id;
    private final ChargingMode chargingMode;
    private OperatingStatus operatingStatus = OperatingStatus.AVAILABLE;
    ChargingPoint(String id, ChargingMode chargingMode) {
        this.id = Names.require(id, "Charging Point identifier");
        if (chargingMode == null) {
            throw new IllegalArgumentException("Charging Mode must not be null");
        }
        this.chargingMode = chargingMode;
    }
    public String getId() { return id; }
    public ChargingMode getChargingMode() { return chargingMode; }
    public OperatingStatus getOperatingStatus() { return operatingStatus; }
    public void setOperatingStatus(OperatingStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Operating Status must not be null");
        }
        operatingStatus = status;
    }
    public boolean isAvailable() { return operatingStatus == OperatingStatus.AVAILABLE; }
}
