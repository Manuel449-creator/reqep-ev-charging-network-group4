package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import static at.technikum.evcharging.support.DomainException.Reason.*;

/** A Charging Point has a fixed Charging Mode and belongs to exactly one Location. */
public final class ChargingPoint {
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

    /**
     * IA6: the Owner records the observed physical status. Team assumption (not stated in the
     * Customer Needs): a faulty Charging Point must be repaired (Available) before it can be Occupied.
     */
    public void setOperatingStatus(OperatingStatus status) {
        if (status == null) {
            throw new DomainException(STATUS_REQUIRED, "An Operating Status is required");
        }
        if (operatingStatus == OperatingStatus.OUT_OF_ORDER && status == OperatingStatus.OCCUPIED) {
            throw new DomainException(POINT_OUT_OF_ORDER, "Charging Point " + id + " is Out of Order and must be set to Available before it can be Occupied");
        }
        operatingStatus = status;
    }

    public boolean isAvailable() {
        return operatingStatus == OperatingStatus.AVAILABLE;
    }
}
