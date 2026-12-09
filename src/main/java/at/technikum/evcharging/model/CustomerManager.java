package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import at.technikum.evcharging.support.TextValues;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import static at.technikum.evcharging.support.DomainException.Reason.*;

/** Registry of Customers keyed by Customer ID, in registration order. */
public final class CustomerManager {
    private final Map<String, Customer> customers = new LinkedHashMap<>();

    public Customer registerCustomer(String id, String name) {
        String customerId = TextValues.require(id, CUSTOMER_ID_REQUIRED).toUpperCase(Locale.ROOT);
        String customerName = TextValues.require(name, CUSTOMER_NAME_REQUIRED);
        if (customers.containsKey(customerId)) {
            throw new DomainException(CUSTOMER_EXISTS, "Customer ID is already registered: " + customerId);
        }
        Customer customer = new Customer(customerId, customerName);
        customers.put(customerId, customer);
        return customer;
    }

    public Customer getCustomer(String id) {
        String customerId = TextValues.require(id, CUSTOMER_ID_REQUIRED).toUpperCase(Locale.ROOT);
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
