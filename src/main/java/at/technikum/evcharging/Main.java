package at.technikum.evcharging;

import at.technikum.evcharging.demo.ExampleData;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import at.technikum.evcharging.model.OperatingStatus;
import at.technikum.evcharging.support.DomainException;

/** Demonstrates every static MVP story with the business objects, independent of the test code. */
public final class Main {
    private final LocationManager locationManager = new LocationManager();
    private final CustomerManager customerManager = new CustomerManager();

    public static void main(String[] args) {
        new Main().runDemo();
    }

    private void runDemo() {
        System.out.println("EV Charging Network - Group 4 - MVP Part 1");

        section("O-01 / O-05: Owner creates 10 Locations and installs their Charging Points");
        ExampleData.configureNetwork(locationManager);
        System.out.printf("  Created %d Locations%n", locationManager.getLocations().size());
        System.out.println("  Creating \"VIENNA CENTRAL\" a second time:");
        refused(() -> locationManager.createLocation("VIENNA CENTRAL"));

        section("O-02: Owner views all Locations");
        int points = 0;
        for (Location location : locationManager.getLocations()) {
            System.out.printf("%s (%d Charging Points)%n", location.getName(), location.getChargingPoints().size());
            for (ChargingPoint point : location.getChargingPoints()) {
                System.out.printf("  %s | %s | %s%n", point.getId(), point.getChargingMode(),
                        point.getOperatingStatus().getLabel());
                points++;
            }
        }
        System.out.printf("Total: %d Locations, %d Charging Points%n", locationManager.getLocations().size(), points);

        section("O-06: Owner updates the Operating Status of Vienna Central / CP-01");
        ChargingPoint point = locationManager.getLocation("Vienna Central").getChargingPoint("CP-01");
        setStatus(point, OperatingStatus.OCCUPIED);
        setStatus(point, OperatingStatus.OUT_OF_ORDER);
        System.out.println("  Recording Occupied while Out of Order:");
        refused(() -> point.setOperatingStatus(OperatingStatus.OCCUPIED));
        setStatus(point, OperatingStatus.AVAILABLE);

        section("C-01: Customers register and receive a prepaid Customer Account");
        ExampleData.registerCustomers(customerManager);
        Customer namesake = customerManager.registerCustomer("Alex Morgan");
        System.out.printf("  Registered %d Customers; a second Customer named %s registered with Customer ID %s%n",
                customerManager.getCustomers().size(), namesake.getName(), namesake.getId());
        System.out.println("  Registering without a name:");
        refused(() -> customerManager.registerCustomer("  "));

        section("O-14: Owner views registered Customers");
        for (Customer customer : customerManager.getCustomers()) {
            System.out.printf("  %s | %-12s | %s | prepaid credit EUR %s%n", customer.getId(), customer.getName(),
                    customer.getCustomerAccount().getId(), customer.getCustomerAccount().getPrepaidCredit());
        }
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("== " + title);
    }

    private static void setStatus(ChargingPoint point, OperatingStatus status) {
        point.setOperatingStatus(status);
        System.out.printf("  %s / %s is now %s%n", point.getLocation().getName(), point.getId(),
                point.getOperatingStatus().getLabel());
    }

    private static void refused(Runnable request) {
        try {
            request.run();
            System.out.println("  Unexpected: the request was accepted");
        } catch (DomainException ex) {
            System.out.println("  Refused: " + ex.getMessage());
        }
    }
}
