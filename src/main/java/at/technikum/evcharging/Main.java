package at.technikum.evcharging;

import at.technikum.evcharging.demo.ExampleData;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import at.technikum.evcharging.model.OperatingStatus;
import at.technikum.evcharging.support.DomainException;

/** Demonstrates the static MVP using the same explicit example data as the scenarios. */
public final class Main {
    private final LocationManager locationManager = new LocationManager();
    private final CustomerManager customerManager = new CustomerManager();

    public static void main(String[] args) {
        new Main().runDemo();
    }

    private void runDemo() {
        ExampleData.configureNetwork(locationManager);
        ExampleData.registerCustomers(customerManager);
        System.out.println("EV Charging Network - Group 4 - MVP Part 1");
        System.out.println("Locations and installed Charging Points (O-01, O-02, O-05):");
        for (Location location : locationManager.getLocations()) {
            System.out.printf("%s (%d Charging Points)%n", location.getName(), location.getChargingPoints().size());
            for (ChargingPoint point : location.getChargingPoints()) {
                System.out.printf("  %s | %s | %s%n", point.getId(), point.getChargingMode(),
                        point.getOperatingStatus().getLabel());
            }
        }
        ChargingPoint point = locationManager.getLocation("Vienna Central").getChargingPoint("CP-01");
        System.out.println("Operating Status observations (O-06):");
        for (OperatingStatus status : new OperatingStatus[]{OperatingStatus.OCCUPIED,
                OperatingStatus.OUT_OF_ORDER, OperatingStatus.AVAILABLE}) {
            point.setOperatingStatus(status);
            System.out.printf("  %s / %s: %s%n", point.getLocation().getName(),
                    point.getId(), point.getOperatingStatus().getLabel());
        }
        System.out.println("Registered Customers and Customer Accounts (C-01, O-14):");
        for (Customer customer : customerManager.getCustomers()) {
            System.out.printf("  %s | %s | %s | prepaid credit EUR %s%n", customer.getId(),
                    customer.getName(), customer.getCustomerAccount().getId(),
                    customer.getCustomerAccount().getPrepaidCredit());
        }
        try {
            locationManager.createLocation("Vienna Central");
        } catch (DomainException ex) {
            System.out.println("Duplicate Location refused: " + ex.getReason());
        }
    }
}
