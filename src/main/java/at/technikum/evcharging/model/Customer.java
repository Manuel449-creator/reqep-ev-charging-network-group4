package at.technikum.evcharging.model;
import java.math.BigDecimal;
/** A registered Customer with a new prepaid Customer Account (IA6 scope). */
public final class Customer {
    private final String name;
    private final BigDecimal balance = new BigDecimal("0.00");
    public Customer(String name) { this.name = Names.require(name, "Customer name"); }
    public String getName() { return name; }
    public BigDecimal getBalance() { return balance; }
}
