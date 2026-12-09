package at.technikum.evcharging.model;

import java.util.ArrayList;
import java.util.List;

/** Registers Customers and assigns their Customer IDs (C001, C002, ...). Names may repeat. */
public class CustomerManager {
    private final List<Customer> customers = new ArrayList<>();

    public Customer registerCustomer(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Registration needs a Customer name");
        }
        String id = "C%03d".formatted(customers.size() + 1);
        Customer customer = new Customer(id, name.strip());
        customers.add(customer);
        return customer;
    }

    public Customer getCustomer(String id) {
        for (Customer customer : customers) {
            if (customer.getId().equalsIgnoreCase(id)) {
                return customer;
            }
        }
        throw new IllegalArgumentException("Unknown Customer: " + id);
    }

    public List<Customer> getCustomers() {
        return List.copyOf(customers);
    }
}
