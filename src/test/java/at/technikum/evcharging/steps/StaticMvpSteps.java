package at.technikum.evcharging.steps;

import at.technikum.evcharging.management.CustomerManager;
import at.technikum.evcharging.management.LocationManager;
import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.OperatingStatus;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/** Each scenario receives fresh managers; no scenario depends on another one. */
public class StaticMvpSteps {
    private final LocationManager locations = new LocationManager();
    private final CustomerManager customers = new CustomerManager();
    private List<Map<String, String>> expectedLocations = List.of();
    private List<String> expectedCustomers = List.of();
    private List<Location> locationOverview;
    private List<Customer> customerOverview;
    private IllegalArgumentException rejection;

    @Given("Location {string} exists")
    @When("the Owner creates Location {string}")
    public void createLocation(String name) { locations.createLocation(name); }

    @When("the Owner tries to create Location {string}")
    public void tryCreateLocation(String name) { attempt(() -> locations.createLocation(name)); }

    @Then("Location {string} exists without Charging Points")
    public void emptyLocation(String name) {
        Location location = locations.getLocation(name);
        assertEquals(name, location.getName());
        assertTrue(location.getChargingPoints().isEmpty());
    }

    @Then("the operation is rejected with {string}")
    public void operationRejected(String message) {
        assertNotNull(rejection, "Expected the business operation to reject the input");
        assertEquals(message, rejection.getMessage());
    }

    @Then("the EV Charging Network contains {int} Locations")
    public void locationCount(int count) { assertEquals(count, locations.getLocations().size()); }

    @Given("the following Locations and Charging Points exist:")
    public void exampleNetwork(DataTable table) {
        expectedLocations = table.asMaps(String.class, String.class);
        for (Map<String, String> row : expectedLocations) {
            Location location = locations.createLocation(row.get("Location"));
            int count = Integer.parseInt(row.get("Charging Points"));
            for (int i = 1; i <= count; i++) {
                location.addChargingPoint("CP-%02d".formatted(i), i % 2 == 1 ? ChargingMode.AC : ChargingMode.DC);
            }
        }
    }

    @When("the Owner views all Locations")
    public void viewLocations() { locationOverview = locations.getLocations(); }

    @Then("the Location overview contains exactly the listed Locations in creation order")
    public void verifyLocations() {
        assertEquals(expectedLocations.stream().map(row -> row.get("Location")).toList(),
                locationOverview.stream().map(Location::getName).toList());
    }

    @Then("every listed Location has the specified number of Charging Points")
    public void verifyPointCounts() {
        for (Map<String, String> row : expectedLocations) {
            assertEquals(Integer.parseInt(row.get("Charging Points")),
                    locations.getLocation(row.get("Location")).getChargingPoints().size(), row.get("Location"));
        }
    }

    @Then("every listed Location has both AC and DC Charging Points")
    public void verifyModes() {
        for (Location location : locationOverview) {
            assertTrue(location.getChargingPoints().stream().anyMatch(p -> p.getChargingMode() == ChargingMode.AC));
            assertTrue(location.getChargingPoints().stream().anyMatch(p -> p.getChargingMode() == ChargingMode.DC));
        }
    }

    @Then("all listed Charging Points are Available")
    public void verifyInitialAvailability() {
        for (Location location : locationOverview) {
            for (ChargingPoint point : location.getChargingPoints()) {
                assertEquals(OperatingStatus.AVAILABLE, point.getOperatingStatus());
            }
        }
    }

    @Then("the Location overview is empty")
    public void noLocations() { assertTrue(locationOverview.isEmpty()); }

    @Then("the Location overview cannot be modified")
    public void readOnlyLocations() { assertThrows(UnsupportedOperationException.class, () -> locationOverview.clear()); }

    @Given("Charging Point {string} with Charging Mode {string} exists at Location {string}")
    public void existingPoint(String id, String mode, String name) { addPoint(id, mode, name); }

    @When("the Owner adds Charging Point {string} with Charging Mode {string} to Location {string}")
    public void addPoint(String id, String mode, String name) {
        locations.getLocation(name).addChargingPoint(id, ChargingMode.valueOf(mode));
    }

    @When("the Owner tries to add Charging Point {string} with Charging Mode {string} to Location {string}")
    public void tryAddPoint(String id, String mode, String name) { attempt(() -> addPoint(id, mode, name)); }

    @Then("Charging Point {string} at Location {string} has Charging Mode {string}")
    public void verifyMode(String id, String name, String mode) {
        assertEquals(ChargingMode.valueOf(mode), locations.getLocation(name).getChargingPoint(id).getChargingMode());
    }

    @Then("Charging Point {string} at Location {string} has Operating Status {string}")
    public void verifyStatus(String id, String name, String status) {
        assertEquals(status(status), locations.getLocation(name).getChargingPoint(id).getOperatingStatus());
    }

    @Then("Location {string} contains {int} Charging Points")
    public void pointsCount(String name, int count) { assertEquals(count, locations.getLocation(name).getChargingPoints().size()); }

    @Given("Charging Point {string} at Location {string} has been set to {string}")
    @When("the Owner sets Charging Point {string} at Location {string} to {string}")
    public void setStatus(String id, String name, String status) {
        locations.getLocation(name).getChargingPoint(id).setOperatingStatus(status(status));
    }

    @When("the Owner tries to set Charging Point {string} at Location {string} to {string}")
    public void trySetStatus(String id, String name, String status) { attempt(() -> setStatus(id, name, status)); }

    @Then("Charging Point {string} at Location {string} reports availability {string}")
    public void verifyAvailable(String id, String name, String expected) {
        assertEquals(Boolean.parseBoolean(expected), locations.getLocation(name).getChargingPoint(id).isAvailable());
    }

    @Given("Customer {string} is registered")
    public void registerCustomer(String name) { customers.registerCustomer(name); }

    @Given("the following Customers are registered:")
    @When("the following Customers register:")
    public void registerCustomers(DataTable table) {
        expectedCustomers = new ArrayList<>();
        for (Map<String, String> row : table.asMaps(String.class, String.class)) {
            String name = row.get("Customer");
            expectedCustomers.add(name.strip());
            customers.registerCustomer(name);
        }
    }

    @Then("exactly those {int} Customers are registered")
    public void verifyRegistrations(int count) {
        assertEquals(count, customers.getCustomers().size());
        assertEquals(expectedCustomers, customers.getCustomers().stream().map(Customer::getName).toList());
    }

    @Then("every new Customer Account has a Balance of {string}")
    public void verifyNewBalances(String balance) {
        for (Customer customer : customers.getCustomers()) {
            assertEquals(0, new BigDecimal(balance).compareTo(customer.getBalance()));
        }
    }

    @When("a Customer tries to register as {string}")
    public void tryRegister(String name) { attempt(() -> customers.registerCustomer(name)); }

    @Then("{int} Customers are registered")
    public void customerCount(int count) { assertEquals(count, customers.getCustomers().size()); }

    @Then("Customer {string} has registered name {string}")
    public void registeredName(String query, String expected) { assertEquals(expected, customers.getCustomer(query).getName()); }

    @When("the Owner views registered Customers")
    public void viewCustomers() { customerOverview = customers.getCustomers(); }

    @Then("the Customer overview contains exactly the listed Customers in registration order")
    public void verifyCustomerOverview() {
        assertEquals(expectedCustomers, customerOverview.stream().map(Customer::getName).toList());
    }

    @Then("the Customer overview is empty")
    public void noCustomers() { assertTrue(customerOverview.isEmpty()); }

    @Then("the Customer overview cannot be modified")
    public void readOnlyCustomers() { assertThrows(UnsupportedOperationException.class, () -> customerOverview.clear()); }

    private void attempt(Runnable operation) {
        rejection = null;
        try { operation.run(); }
        catch (IllegalArgumentException ex) { rejection = ex; }
    }

    private OperatingStatus status(String label) {
        for (OperatingStatus status : OperatingStatus.values()) {
            if (status.getLabel().equals(label)) { return status; }
        }
        throw new IllegalArgumentException("Unknown Operating Status in test: " + label);
    }
}
