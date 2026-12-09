package at.technikum.evcharging.model;

/** A Charging Point belongs to one Location and has a fixed Charging Mode. */
public class ChargingPoint {
    private final String id;
    private final ChargingMode chargingMode;
    private final Location location;
    private OperatingStatus operatingStatus = OperatingStatus.AVAILABLE;

    ChargingPoint(String id, ChargingMode chargingMode, Location location) {
        this.id = id;
        this.chargingMode = chargingMode;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public Location getLocation() {
        return location;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    /** Team assumption: a Charging Point that is Out of Order must be Available again before it can be Occupied. */
    public void setOperatingStatus(OperatingStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("An Operating Status is required");
        }
        if (operatingStatus == OperatingStatus.OUT_OF_ORDER && status == OperatingStatus.OCCUPIED) {
            throw new IllegalArgumentException("Charging Point " + id + " is Out of Order and must be Available before it can be Occupied");
        }
        operatingStatus = status;
    }

    public boolean isAvailable() {
        return operatingStatus == OperatingStatus.AVAILABLE;
    }
}
