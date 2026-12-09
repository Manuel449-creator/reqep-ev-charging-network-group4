package at.technikum.evcharging.model;

import java.util.ArrayList;
import java.util.List;

/** Creates and holds all Locations of the EV Charging Network. */
public class LocationManager {
    private final List<Location> locations = new ArrayList<>();

    public Location createLocation(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A Location needs a name");
        }
        if (findLocation(name) != null) {
            throw new IllegalArgumentException("Location " + findLocation(name).getName() + " already exists");
        }
        Location location = new Location(name.strip());
        locations.add(location);
        return location;
    }

    public Location getLocation(String name) {
        Location location = findLocation(name);
        if (location == null) {
            throw new IllegalArgumentException("Unknown Location: " + name);
        }
        return location;
    }

    public List<Location> getLocations() {
        return List.copyOf(locations);
    }

    private Location findLocation(String name) {
        for (Location location : locations) {
            if (location.getName().equalsIgnoreCase(name.strip())) {
                return location;
            }
        }
        return null;
    }
}
