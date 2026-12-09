package at.technikum.evcharging.support;

import java.util.Locale;
import at.technikum.evcharging.support.DomainException.Reason;

/** Input normalization; contains no business entity or registration state. */
public final class TextValues {
    private TextValues() { }

    public static String require(String value, Reason reason) {
        if (value == null || value.isBlank()) {
            throw new DomainException(reason, "A value is required: " + reason);
        }
        return value.strip();
    }

    public static String key(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
}
