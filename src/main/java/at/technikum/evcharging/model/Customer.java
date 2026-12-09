package at.technikum.evcharging.model;

/** A registered Customer with exactly one prepaid Customer Account. */
public class Customer {
    private final String id;
    private final String name;
    private final CustomerAccount customerAccount;

    Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.customerAccount = new CustomerAccount("ACC-" + id);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }
}
