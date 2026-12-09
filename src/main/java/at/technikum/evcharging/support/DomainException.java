package at.technikum.evcharging.support;

/** A refused business request with a stable reason (for tests) and a readable message (for users). */
public final class DomainException extends RuntimeException {
    public enum Reason {
        LOCATION_NAME_REQUIRED, LOCATION_EXISTS, LOCATION_NOT_FOUND,
        POINT_ID_REQUIRED, POINT_EXISTS, POINT_NOT_FOUND, MODE_REQUIRED,
        STATUS_REQUIRED, POINT_OUT_OF_ORDER,
        CUSTOMER_NAME_REQUIRED, CUSTOMER_NOT_FOUND
    }

    private final Reason reason;

    public DomainException(Reason reason, String message) {
        super(message);
        this.reason = reason;
    }

    public Reason getReason() {
        return reason;
    }
}
