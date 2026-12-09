package at.technikum.evcharging.model;

import java.math.BigDecimal;

/** An identified prepaid Customer Account, owned by exactly one Customer. */
public final class CustomerAccount {
    private final String id;
    private final BigDecimal prepaidCredit = new BigDecimal("0.00");

    CustomerAccount(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getPrepaidCredit() {
        return prepaidCredit;
    }
}
