package at.technikum.evcharging.management;
import at.technikum.evcharging.model.Location;
import at.technikum.evcharging.model.Names;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Manages the Locations of one EV Charging Network in creation order. */
public final class LocationManager {
    private final Map<String, Location> locations = new LinkedHashMap<>();
    public Location createLocation(String name) {
        String cleanName = Names.require(name, "Location name");
        String key = Names.key(cleanName);
        if (locations.containsKey(key)) {
            throw new IllegalArgumentException("Location already exists: " + cleanName);
        }
        Location location = new Location(cleanName);
        locations.put(key, location);
        return location;
    }
    public Location getLocation(String name) {
        String cleanName = Names.require(name, "Location name");
        Location location = locations.get(Names.key(cleanName));
        if (location == null) { throw new IllegalArgumentException("Unknown Location: " + cleanName); }
        return location;
    }
    public List<Location> getLocations() { return List.copyOf(locations.values()); }
}
