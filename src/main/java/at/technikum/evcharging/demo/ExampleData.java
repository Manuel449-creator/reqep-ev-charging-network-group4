package at.technikum.evcharging.demo;

import at.technikum.evcharging.model.ChargingMode;
import at.technikum.evcharging.model.CustomerManager;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.LocationManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Loads the explicit shared fixtures for Main and the acceptance scenarios. */
public final class ExampleData {
    private ExampleData() { }

    public static void configureNetwork(LocationManager manager) {
        for (String[] row : read("/examples/network.csv", 4)) {
            Location location = manager.getLocations().stream()
                    .filter(existing -> existing.getName().equals(row[0]))
                    .findFirst().orElseGet(() -> manager.createLocation(row[0]));
            if (!row[3].equals("Available")) {
                throw new IllegalStateException("The installation fixture must use Available Charging Points");
            }
            location.addChargingPoint(row[1], ChargingMode.valueOf(row[2]));
        }
    }

    public static void registerCustomers(CustomerManager manager) {
        for (String[] row : read("/examples/customers.csv", 2)) {
            manager.registerCustomer(row[0], row[1]);
        }
    }

    /** Internal fixtures contain unquoted fields with no embedded commas. */
    private static List<String[]> read(String resource, int columns) {
        var stream = ExampleData.class.getResourceAsStream(resource);
        if (stream == null) {
            throw new IllegalStateException("Missing example resource: " + resource);
        }
        try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().skip(1).filter(line -> !line.isBlank()).map(line -> {
                String[] fields = line.split(",", -1);
                if (fields.length != columns) {
                    throw new IllegalStateException("Invalid example row in " + resource);
                }
                return fields;
            }).toList();
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read example data: " + resource, ex);
        }
    }
}
