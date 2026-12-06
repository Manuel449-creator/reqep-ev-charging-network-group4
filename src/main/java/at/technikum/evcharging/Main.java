package at.technikum.evcharging;
import at.technikum.evcharging.management.CustomerManager;
import at.technikum.evcharging.management.LocationManager;
import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.ChargingPoint;
import at.technikum.evcharging.model.Customer;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.OperatingStatus;
/** Demonstrates every IA6 story directly, without calling any test code. */
public final class Main {
    private final LocationManager locationManager = new LocationManager();
    private final CustomerManager customerManager = new CustomerManager();
    public static void main(String[] args) { new Main().runDemo(); }
    private void runDemo() {
        String[] names = {"Vienna Central", "Vienna North", "Vienna South", "Vienna West",
                "Graz Central", "Linz Central", "Salzburg Central", "Innsbruck Central",
                "Klagenfurt Central", "St Poelten Central"};
        for (int i = 0; i < names.length; i++) {
            Location location = locationManager.createLocation(names[i]);
            int pointCount = 2 + i % 4;
            for (int point = 1; point <= pointCount; point++) {
                location.addChargingPoint("CP-%02d".formatted(point),
                        point % 2 == 1 ? ChargingMode.AC : ChargingMode.DC);
            }
        }
        for (String name : new String[]{"Alex Morgan", "Sam Taylor", "Jamie Lee", "Robin Parker", "Casey Jordan"}) {
            customerManager.registerCustomer(name);
        }
        System.out.println("EV Charging Network - Group 4 - IA6 static MVP");
        System.out.println("O-01 / O-05: Created 10 Locations, each with 2 to 5 Charging Points.");
        System.out.println("O-02: Location overview");
        for (Location location : locationManager.getLocations()) {
            System.out.printf("%s (%d Charging Points)%n", location.getName(), location.getChargingPoints().size());
            for (ChargingPoint point : location.getChargingPoints()) {
                System.out.printf("  %s | %s | %s%n", point.getId(), point.getChargingMode(), point.getOperatingStatus().getLabel());
            }
        }
        ChargingPoint point = locationManager.getLocation("Vienna Central").getChargingPoint("CP-01");
        System.out.println("O-06: Status changes for Vienna Central / CP-01 (AC)");
        for (OperatingStatus status : new OperatingStatus[]{OperatingStatus.OCCUPIED, OperatingStatus.OUT_OF_ORDER, OperatingStatus.AVAILABLE}) {
            point.setOperatingStatus(status);
            System.out.printf("  %s | available=%s%n", status.getLabel(), point.isAvailable());
        }
        System.out.println("C-01 / O-14: Five registered Customers with new prepaid Customer Accounts");
        for (Customer customer : customerManager.getCustomers()) {
            System.out.printf("  %s | Balance EUR %s%n", customer.getName(), customer.getBalance());
        }
        try { locationManager.createLocation("Vienna Central"); }
        catch (IllegalArgumentException ex) { System.out.println("Duplicate safeguard: " + ex.getMessage()); }
        System.out.println("Pricing, Top-ups, Charging Sessions and Ledger follow in IA7.");
    }
}
