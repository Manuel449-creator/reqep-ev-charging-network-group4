package at.technikum.evcharging.model;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Owns its Charging Points, indexed by a Location-local identifier. */
public final class Location {
    private final String name;
    private final Map<String, ChargingPoint> chargingPoints = new LinkedHashMap<>();
    public Location(String name) { this.name = Names.require(name, "Location name"); }
    public String getName() { return name; }
    public ChargingPoint addChargingPoint(String id, ChargingMode mode) {
        String cleanId = Names.require(id, "Charging Point identifier");
        String key = Names.key(cleanId);
        if (chargingPoints.containsKey(key)) {
            throw new IllegalArgumentException("Charging Point already exists: " + cleanId);
        }
        ChargingPoint point = new ChargingPoint(cleanId, mode);
        chargingPoints.put(key, point);
        return point;
    }
    public ChargingPoint getChargingPoint(String id) {
        String cleanId = Names.require(id, "Charging Point identifier");
        ChargingPoint point = chargingPoints.get(Names.key(cleanId));
        if (point == null) {
            throw new IllegalArgumentException("Unknown Charging Point: " + cleanId);
        }
        return point;
    }
    /** Read-only snapshot of membership; status updates use the domain object. */
    public List<ChargingPoint> getChargingPoints() { return List.copyOf(chargingPoints.values()); }
}
