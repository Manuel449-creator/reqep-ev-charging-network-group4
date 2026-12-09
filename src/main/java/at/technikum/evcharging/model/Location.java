package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import at.technikum.evcharging.support.TextValues;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static at.technikum.evcharging.support.DomainException.Reason.*;

/** A Location owns its Charging Points, with identifiers unique within the Location. */
public final class Location {
    private final String name;
    private final Map<String, ChargingPoint> chargingPoints = new LinkedHashMap<>();

    Location(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ChargingPoint addChargingPoint(String id, ChargingMode mode) {
        String pointId = TextValues.require(id, POINT_ID_REQUIRED, "A Charging Point needs an identifier");
        String key = TextValues.key(pointId);
        if (chargingPoints.containsKey(key)) {
            throw new DomainException(POINT_EXISTS, "Charging Point already exists: " + chargingPoints.get(key).getId());
        }
        if (mode == null) {
            throw new DomainException(MODE_REQUIRED, "A Charging Mode is required");
        }
        ChargingPoint point = new ChargingPoint(pointId, mode, this);
        chargingPoints.put(key, point);
        return point;
    }

    public ChargingPoint getChargingPoint(String id) {
        String pointId = TextValues.require(id, POINT_ID_REQUIRED, "A Charging Point needs an identifier");
        ChargingPoint point = chargingPoints.get(TextValues.key(pointId));
        if (point == null) {
            throw new DomainException(POINT_NOT_FOUND, "Unknown Charging Point: " + pointId);
        }
        return point;
    }

    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(chargingPoints.values());
    }
}
