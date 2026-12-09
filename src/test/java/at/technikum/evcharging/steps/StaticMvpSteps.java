package at.technikum.evcharging.steps;

import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import at.technikum.evcharging.model.OperatingStatus;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Step definitions for the static MVP. Cucumber creates a new instance for every scenario. */
public class StaticMvpSteps {
    private final LocationManager locationManager = new LocationManager();
    private final CustomerManager customerManager = new CustomerManager();
    private final List<List<String>> installedPoints = new ArrayList<>();
    private List<Location> locationOverview;
    private List<Customer> customerOverview;
    private String refusal;

    // ---------- Locations (O-01, O-02) ----------

    @Given("Location {string} exists")
    @When("the Owner creates Location {string}")
    public void createLocation(String name) {
        locationManager.createLocation(name);
    }

    @When("the Owner tries to create Location {string}")
    public void tryCreateLocation(String name) {
        tryRequest(() -> locationManager.createLocation(name));
    }

    @Then("the EV Charging Network has {int} Locations")
    public void checkLocationCount(int count) {
        assertEquals(count, locationManager.getLocations().size());
    }

    @Given("the Owner has installed the following Charging Points:")
    public void installChargingPoints(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            String name = row.get("Location");
            boolean exists = false;
            for (Location location : locationManager.getLocations()) {
                if (location.getName().equals(name)) {
                    exists = true;
                }
            }
            if (!exists) {
                locationManager.createLocation(name);
            }
            addChargingPoint(row.get("Charging Point"), row.get("Charging Mode"), name);
            installedPoints.add(List.of(name, row.get("Charging Point"), row.get("Charging Mode")));
        }
    }

    @When("the Owner views all Locations")
    public void viewLocations() {
        locationOverview = locationManager.getLocations();
    }

    @Then("the overview lists the Locations in this order with these numbers of Charging Points:")
    public void checkOverviewCounts(DataTable table) {
        List<Map<String, String>> expected = table.asMaps();
        assertEquals(expected.size(), locationOverview.size());
        for (int i = 0; i < expected.size(); i++) {
            Location location = locationOverview.get(i);
            assertEquals(expected.get(i).get("Location"), location.getName());
            assertEquals(Integer.parseInt(expected.get(i).get("Charging Points")), location.getChargingPoints().size());
        }
    }

    @Then("the overview shows every installed Charging Point with its Charging Mode and Operating Status {string}")
    public void checkOverviewPoints(String status) {
        List<List<String>> shown = new ArrayList<>();
        for (Location location : locationOverview) {
            for (ChargingPoint point : location.getChargingPoints()) {
                shown.add(List.of(location.getName(), point.getId(), point.getChargingMode().name()));
                assertEquals(status, point.getOperatingStatus().getLabel());
            }
        }
        assertEquals(installedPoints, shown);
    }

    @Then("the Location overview has no Locations")
    public void checkNoLocations() {
        assertTrue(locationOverview.isEmpty());
    }

    @Then("the Location names in the overview are:")
    public void checkLocationNames(DataTable table) {
        List<String> names = new ArrayList<>();
        for (Location location : locationOverview) {
            names.add(location.getName());
        }
        assertEquals(table.asList().subList(1, table.height()), names);
    }

    // ---------- Charging Points (O-05, O-06) ----------

    @Given("Charging Point {string} with Charging Mode {string} exists at Location {string}")
    @When("the Owner adds Charging Point {string} with Charging Mode {string} to Location {string}")
    public void addChargingPoint(String id, String mode, String name) {
        locationManager.getLocation(name).addChargingPoint(id, ChargingMode.valueOf(mode));
    }

    @When("the Owner tries to add Charging Point {string} with Charging Mode {string} to Location {string}")
    public void tryAddChargingPoint(String id, String mode, String name) {
        tryRequest(() -> addChargingPoint(id, mode, name));
    }

    @Then("Location {string} has {int} Charging Points")
    public void checkPointCount(String name, int count) {
        assertEquals(count, locationManager.getLocation(name).getChargingPoints().size());
    }

    @Then("Charging Point {string} at Location {string} has Charging Mode {string}")
    public void checkMode(String id, String name, String mode) {
        assertEquals(ChargingMode.valueOf(mode), locationManager.getLocation(name).getChargingPoint(id).getChargingMode());
    }

    @Then("Charging Point {string} at Location {string} has Operating Status {string}")
    public void checkStatus(String id, String name, String status) {
        assertEquals(status, locationManager.getLocation(name).getChargingPoint(id).getOperatingStatus().getLabel());
    }

    @Given("Charging Point {string} at Location {string} has been set to {string}")
    @When("the Owner sets Charging Point {string} at Location {string} to {string}")
    public void setStatus(String id, String name, String status) {
        locationManager.getLocation(name).getChargingPoint(id).setOperatingStatus(toStatus(status));
    }

    @When("the Owner tries to set Charging Point {string} at Location {string} to {string}")
    public void trySetStatus(String id, String name, String status) {
        tryRequest(() -> setStatus(id, name, status));
    }

    // ---------- Customers (C-01, O-14) ----------

    @Given("a Customer named {string} has registered")
    @When("a Customer named {string} registers")
    @When("another Customer named {string} registers")
    public void register(String name) {
        customerManager.registerCustomer(name);
    }

    @When("a Customer named {string} tries to register")
    public void tryRegister(String name) {
        tryRequest(() -> customerManager.registerCustomer(name));
    }

    @Given("the following Customers have registered:")
    @When("the following Customers register:")
    public void registerAll(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            customerManager.registerCustomer(row.get("Name"));
        }
    }

    @Then("the registered Customers and their Customer Accounts are:")
    public void checkRegisteredCustomers(DataTable table) {
        checkCustomers(table, customerManager.getCustomers());
    }

    @Then("{int} Customers are registered")
    public void checkCustomerCount(int count) {
        assertEquals(count, customerManager.getCustomers().size());
    }

    @Then("Customer {string} named {string} has Customer Account {string} with prepaid credit {string}")
    public void checkCustomer(String id, String name, String accountId, String credit) {
        Customer customer = customerManager.getCustomer(id);
        assertEquals(name, customer.getName());
        assertEquals(accountId, customer.getCustomerAccount().getId());
        assertEquals(credit, customer.getCustomerAccount().getPrepaidCredit().toPlainString());
    }

    @When("the Owner views registered Customers")
    public void viewCustomers() {
        customerOverview = customerManager.getCustomers();
    }

    @Then("the Customer overview is:")
    public void checkCustomerOverview(DataTable table) {
        checkCustomers(table, customerOverview);
    }

    @Then("the Customer overview has no Customers")
    public void checkNoCustomers() {
        assertTrue(customerOverview.isEmpty());
    }

    // ---------- Refused requests ----------

    @Then("the request is refused with {string}")
    public void checkRefusal(String message) {
        assertEquals(message, refusal);
    }

    // ---------- Helpers ----------

    private void checkCustomers(DataTable table, List<Customer> customers) {
        List<Map<String, String>> expected = table.asMaps();
        assertEquals(expected.size(), customers.size());
        for (int i = 0; i < expected.size(); i++) {
            Customer customer = customers.get(i);
            assertEquals(expected.get(i).get("Customer ID"), customer.getId());
            assertEquals(expected.get(i).get("Name"), customer.getName());
            assertEquals(expected.get(i).get("Customer Account"), customer.getCustomerAccount().getId());
            assertEquals(expected.get(i).get("Prepaid credit"), customer.getCustomerAccount().getPrepaidCredit().toPlainString());
        }
    }

    private void tryRequest(Runnable request) {
        refusal = null;
        try {
            request.run();
        } catch (IllegalArgumentException e) {
            refusal = e.getMessage();
        }
    }

    private OperatingStatus toStatus(String label) {
        for (OperatingStatus status : OperatingStatus.values()) {
            if (status.getLabel().equals(label)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown Operating Status: " + label);
    }
}
