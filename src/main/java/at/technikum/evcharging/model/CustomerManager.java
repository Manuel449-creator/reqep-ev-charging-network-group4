package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import at.technikum.evcharging.support.TextValues;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import static at.technikum.evcharging.support.DomainException.Reason.*;

/**
 * Registers Customers and assigns their Customer IDs (C001, C002, ...) in registration order.
 * Names do not identify a Customer, so two people with the same name get different IDs.
 */
public final class CustomerManager {
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private int lastNumber;

    public Customer registerCustomer(String name) {
        String customerName = TextValues.require(name, CUSTOMER_NAME_REQUIRED, "Registration needs a Customer name");
        String customerId = "C%03d".formatted(++lastNumber);
        Customer customer = new Customer(customerId, customerName);
        customers.put(customerId, customer);
        return customer;
    }

    public Customer getCustomer(String id) {
        String customerId = TextValues.require(id, CUSTOMER_NOT_FOUND, "A Customer ID is required")
                .toUpperCase(Locale.ROOT);
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new DomainException(CUSTOMER_NOT_FOUND, "Unknown Customer ID: " + customerId);
        }
        return customer;
    }

    public List<Customer> getCustomers() {
        return List.copyOf(customers.values());
    }
}
