package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import at.technikum.evcharging.support.TextValues;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static at.technikum.evcharging.support.DomainException.Reason.*;

/** Creates and holds the Locations of the EV Charging Network in creation order. */
public final class LocationManager {
    private final Map<String, Location> locations = new LinkedHashMap<>();

    public Location createLocation(String name) {
        String locationName = TextValues.require(name, LOCATION_NAME_REQUIRED, "A Location needs a name");
        String key = TextValues.key(locationName);
        if (locations.containsKey(key)) {
            throw new DomainException(LOCATION_EXISTS, "Location already exists: " + locations.get(key).getName());
        }
        Location location = new Location(locationName);
        locations.put(key, location);
        return location;
    }

    public Location getLocation(String name) {
        String locationName = TextValues.require(name, LOCATION_NAME_REQUIRED, "A Location needs a name");
        Location location = locations.get(TextValues.key(locationName));
        if (location == null) {
            throw new DomainException(LOCATION_NOT_FOUND, "Unknown Location: " + locationName);
        }
        return location;
    }

    public List<Location> getLocations() {
        return List.copyOf(locations.values());
    }
}
