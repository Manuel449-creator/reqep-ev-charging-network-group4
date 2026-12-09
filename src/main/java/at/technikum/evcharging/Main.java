package at.technikum.evcharging;

import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import at.technikum.evcharging.model.OperatingStatus;

import static at.technikum.evcharging.model.ChargingMode.AC;
import static at.technikum.evcharging.model.ChargingMode.DC;

/** Demonstrates the six static MVP stories with the business objects, independent of the test code. */
public class Main {
    public static void main(String[] args) {
        LocationManager locationManager = new LocationManager();
        CustomerManager customerManager = new CustomerManager();
        System.out.println("EV Charging Network - Group 4 - MVP Part 1");

        System.out.println();
        System.out.println("== O-01 / O-05: Owner creates 10 Locations and installs their Charging Points");
        createLocation(locationManager, "Vienna Central", AC, DC);
        createLocation(locationManager, "Vienna North", AC, AC, DC);
        createLocation(locationManager, "Vienna South", AC, DC, DC, AC);
        createLocation(locationManager, "Vienna West", DC, AC, DC, AC, DC);
        createLocation(locationManager, "Graz Central", DC, AC);
        createLocation(locationManager, "Linz Central", AC, DC, AC);
        createLocation(locationManager, "Salzburg Central", DC, DC, AC, AC);
        createLocation(locationManager, "Innsbruck Central", AC, DC, AC, DC, AC);
        createLocation(locationManager, "Klagenfurt Central", AC, DC);
        createLocation(locationManager, "St Poelten Central", DC, AC, DC);
        System.out.println("Creating \"VIENNA CENTRAL\" a second time:");
        tryRequest(() -> locationManager.createLocation("VIENNA CENTRAL"));

        System.out.println();
        System.out.println("== O-02: Owner views all Locations");
        for (Location location : locationManager.getLocations()) {
            System.out.println(location.getName() + " (" + location.getChargingPoints().size() + " Charging Points)");
            for (ChargingPoint point : location.getChargingPoints()) {
                System.out.println("  " + point.getId() + " | " + point.getChargingMode()
                        + " | " + point.getOperatingStatus().getLabel());
            }
        }

        System.out.println();
        System.out.println("== O-06: Owner updates the Operating Status of Vienna Central / CP-01");
        ChargingPoint point = locationManager.getLocation("Vienna Central").getChargingPoint("CP-01");
        setStatus(point, OperatingStatus.OCCUPIED);
        setStatus(point, OperatingStatus.OUT_OF_ORDER);
        setStatus(point, OperatingStatus.AVAILABLE);
        System.out.println("Updating the unknown Charging Point CP-09:");
        tryRequest(() -> locationManager.getLocation("Vienna Central").getChargingPoint("CP-09"));

        System.out.println();
        System.out.println("== C-01: Customers register and receive a prepaid Customer Account");
        for (String name : new String[]{"Alex Morgan", "Sam Taylor", "Jamie Lee", "Robin Parker", "Casey Jordan"}) {
            customerManager.registerCustomer(name);
        }
        Customer namesake = customerManager.registerCustomer("Alex Morgan");
        System.out.println("A second Customer named Alex Morgan registered with Customer ID " + namesake.getId());
        System.out.println("Registering without a name:");
        tryRequest(() -> customerManager.registerCustomer("  "));

        System.out.println();
        System.out.println("== O-14: Owner views registered Customers");
        for (Customer customer : customerManager.getCustomers()) {
            System.out.println("  " + customer.getId() + " | " + customer.getName() + " | "
                    + customer.getCustomerAccount().getId() + " | prepaid credit EUR "
                    + customer.getCustomerAccount().getPrepaidCredit());
        }
    }

    /** Creates a Location and installs one Charging Point (CP-01, CP-02, ...) per given Charging Mode. */
    private static void createLocation(LocationManager manager, String name, ChargingMode... modes) {
        Location location = manager.createLocation(name);
        for (int i = 0; i < modes.length; i++) {
            location.addChargingPoint("CP-%02d".formatted(i + 1), modes[i]);
        }
    }

    private static void setStatus(ChargingPoint point, OperatingStatus status) {
        point.setOperatingStatus(status);
        System.out.println("  " + point.getId() + " is now " + point.getOperatingStatus().getLabel());
    }

    private static void tryRequest(Runnable request) {
        try {
            request.run();
            System.out.println("  Accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("  Refused: " + e.getMessage());
        }
    }
}
