package at.technikum.evcharging.management;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.Names;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Manages Customer registrations, with unique names in this in-memory MVP. */
public final class CustomerManager {
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    public Customer registerCustomer(String name) {
        String cleanName = Names.require(name, "Customer name");
        String key = Names.key(cleanName);
        if (customers.containsKey(key)) {
            throw new IllegalArgumentException("Customer already exists: " + cleanName);
        }
        Customer customer = new Customer(cleanName);
        customers.put(key, customer);
        return customer;
    }
    public Customer getCustomer(String name) {
        String cleanName = Names.require(name, "Customer name");
        Customer customer = customers.get(Names.key(cleanName));
        if (customer == null) { throw new IllegalArgumentException("Unknown Customer: " + cleanName); }
        return customer;
    }
    public List<Customer> getCustomers() { return List.copyOf(customers.values()); }
}
