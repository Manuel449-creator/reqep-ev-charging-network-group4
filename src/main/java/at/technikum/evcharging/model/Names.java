package at.technikum.evcharging.model;
import java.util.Locale;
/** Name validation and case-insensitive lookup for the in-memory MVP. */
public final class Names {
    private Names() { }
    public static String require(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " must not be blank");
        }
        return value.strip();
    }
    public static String key(String value) { return value.toLowerCase(Locale.ROOT); }
}
