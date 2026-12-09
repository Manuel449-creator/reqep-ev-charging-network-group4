package at.technikum.evcharging.model;

import java.math.BigDecimal;

/** The prepaid Customer Account of one Customer. A new account has no prepaid credit. */
public class CustomerAccount {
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
