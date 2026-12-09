package at.technikum.evcharging.steps;

import at.technikum.evcharging.demo.ExampleData;
import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import at.technikum.evcharging.model.OperatingStatus;
import at.technikum.evcharging.support.DomainException;
import at.technikum.evcharging.support.DomainException.Reason;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/** Shared vocabulary across three Epics; Cucumber creates fresh state per scenario. */
public class StaticMvpSteps {
    private final LocationManager locations = new LocationManager();
    private final CustomerManager customers = new CustomerManager();
    private List<Location> locationOverview;
    private List<Customer> customerOverview;
    private DomainException rejection;

    @Given("Location {string} exists")
    @When("the Owner creates Location {string}")
    public void createLocation(String name) {
        locations.createLocation(name);
    }

    @When("the Owner tries to create Location {string}")
    public void tryCreateLocation(String name) {
        attempt(() -> locations.createLocation(name));
    }

    @Then("Location {string} has {int} Charging Points")
    public void pointCount(String name, int count) {
        assertEquals(count, locations.getLocation(name).getChargingPoints().size());
    }

    @Then("the EV Charging Network has {int} Locations")
    public void locationCount(int count) {
        assertEquals(count, locations.getLocations().size());
    }

    @Given("the shared example EV Charging Network is configured")
    public void configureNetwork() {
        ExampleData.configureNetwork(locations);
    }

    @When("the Owner views all Locations")
    public void viewLocations() {
        locationOverview = locations.getLocations();
    }

    @Then("the Location overview is:")
    public void locationOverview(DataTable expected) {
        List<List<String>> actual = locationOverview.stream().flatMap(location ->
                location.getChargingPoints().stream().map(point -> List.of(location.getName(),
                        point.getId(), point.getChargingMode().name(), point.getOperatingStatus().getLabel())))
                .toList();
        assertEquals(expected.asLists().subList(1, expected.height()), actual);
    }

    @Then("the Locations have the following Charging Point counts:")
    public void counts(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            pointCount(row.get("Location"), Integer.parseInt(row.get("Charging Points")));
        }
    }

    @Then("the Location overview has no Locations")
    public void emptyLocations() {
        assertTrue(locationOverview.isEmpty());
    }

    @Then("the Location names in the overview are:")
    public void locationNames(DataTable expected) {
        assertEquals(expected.asMaps().stream().map(row -> row.get("Location")).toList(),
                locationOverview.stream().map(Location::getName).toList());
    }

    @Given("Charging Point {string} with Charging Mode {string} exists at Location {string}")
    @When("the Owner adds Charging Point {string} with Charging Mode {string} to Location {string}")
    public void addPoint(String id, String mode, String name) {
        locations.getLocation(name).addChargingPoint(id, ChargingMode.valueOf(mode));
    }

    @When("the Owner tries to add Charging Point {string} with Charging Mode {string} to Location {string}")
    public void tryAddPoint(String id, String mode, String name) {
        attempt(() -> addPoint(id, mode, name));
    }

    @Then("Charging Point {string} at Location {string} has Charging Mode {string}")
    public void pointMode(String id, String name, String mode) {
        assertEquals(ChargingMode.valueOf(mode), locations.getLocation(name).getChargingPoint(id).getChargingMode());
    }

    @Then("Charging Point {string} at Location {string} has Operating Status {string}")
    public void pointStatus(String id, String name, String expected) {
        assertEquals(status(expected), locations.getLocation(name).getChargingPoint(id).getOperatingStatus());
    }

    @Given("Charging Point {string} at Location {string} has been set to {string}")
    @When("the Owner sets Charging Point {string} at Location {string} to {string}")
    public void setStatus(String id, String name, String value) {
        locations.getLocation(name).getChargingPoint(id).setOperatingStatus(status(value));
    }

    @When("the Owner tries to set Charging Point {string} at Location {string} to {string}")
    public void tryStatus(String id, String name, String value) {
        attempt(() -> setStatus(id, name, value));
    }

    @Given("Customer {string} named {string} is registered")
    @When("Customer {string} named {string} registers")
    public void register(String id, String name) {
        customers.registerCustomer(id, name);
    }

    @When("Customer {string} named {string} tries to register")
    public void tryRegister(String id, String name) {
        attempt(() -> register(id, name));
    }

    @When("the following Customers register:")
    public void registerTable(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            register(row.get("Customer ID"), row.get("Name"));
        }
    }

    @Given("the shared example Customers are registered")
    public void exampleCustomers() {
        ExampleData.registerCustomers(customers);
    }

    @Then("the registered Customers and their Customer Accounts are:")
    public void registeredAccounts(DataTable table) {
        compareCustomers(table, customers.getCustomers());
    }

    @Then("{int} Customers are registered")
    public void customerCount(int count) {
        assertEquals(count, customers.getCustomers().size());
    }

    @Then("Customer {string} has Customer Account {string} with prepaid credit {string}")
    public void account(String id, String accountId, String credit) {
        var account = customers.getCustomer(id).getCustomerAccount();
        assertEquals(accountId, account.getId());
        assertEquals(0, account.getPrepaidCredit().compareTo(new BigDecimal(credit)));
    }

    @Then("Customer {string} is named {string}")
    public void customerName(String id, String name) {
        assertEquals(name, customers.getCustomer(id).getName());
    }

    @When("the Owner views registered Customers")
    public void viewCustomers() {
        customerOverview = customers.getCustomers();
    }

    @Then("the Customer overview is:")
    public void customerOverview(DataTable table) {
        compareCustomers(table, customerOverview);
    }

    @Then("the Customer overview has no Customers")
    public void emptyCustomers() {
        assertTrue(customerOverview.isEmpty());
    }

    @Then("the request is refused because the Location already exists")
    public void duplicateLocation() { refused(Reason.LOCATION_EXISTS); }
    @Then("the request is refused because a Location name is required")
    public void missingLocationName() { refused(Reason.LOCATION_NAME_REQUIRED); }
    @Then("the request is refused because the Charging Point already exists")
    public void duplicatePoint() { refused(Reason.POINT_EXISTS); }
    @Then("the request is refused because the Location is unknown")
    public void unknownLocation() { refused(Reason.LOCATION_NOT_FOUND); }
    @Then("the request is refused because the Charging Point is Out of Order")
    public void faultyPoint() { refused(Reason.POINT_OUT_OF_ORDER); }
    @Then("the request is refused because the Charging Point is unknown")
    public void unknownPoint() { refused(Reason.POINT_NOT_FOUND); }
    @Then("the request is refused because the Customer identifier is already registered")
    public void duplicateCustomer() { refused(Reason.CUSTOMER_EXISTS); }
    @Then("the request is refused because a Customer name is required")
    public void missingCustomerName() { refused(Reason.CUSTOMER_NAME_REQUIRED); }
    @Then("the request is refused because a Customer identifier is required")
    public void missingCustomerId() { refused(Reason.CUSTOMER_ID_REQUIRED); }

    private void compareCustomers(DataTable expected, List<Customer> actual) {
        List<List<String>> rows = actual.stream().map(customer -> List.of(customer.getId(), customer.getName(),
                customer.getCustomerAccount().getId(), customer.getCustomerAccount().getPrepaidCredit().toPlainString())).toList();
        assertEquals(expected.asLists().subList(1, expected.height()), rows);
    }

    private void refused(Reason expected) {
        assertNotNull(rejection, "Expected the business request to be refused");
        assertEquals(expected, rejection.getReason());
    }

    private void attempt(Runnable operation) {
        rejection = null;
        try {
            operation.run();
        } catch (DomainException ex) {
            rejection = ex;
        }
    }

    private OperatingStatus status(String label) {
        return switch (label) {
            case "Available" -> OperatingStatus.AVAILABLE;
            case "Occupied" -> OperatingStatus.OCCUPIED;
            case "Out of Order" -> OperatingStatus.OUT_OF_ORDER;
            default -> throw new IllegalArgumentException("Unknown test fixture status: " + label);
        };
    }
}
