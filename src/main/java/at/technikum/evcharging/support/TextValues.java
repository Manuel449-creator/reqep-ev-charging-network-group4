package at.technikum.evcharging.support;

import at.technikum.evcharging.support.DomainException.Reason;
import java.util.Locale;

/** Input normalization; contains no business entity or registration state. */
public final class TextValues {
    private TextValues() { }

    /** Returns the stripped value or refuses the request with the given reason and readable message. */
    public static String require(String value, Reason reason, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainException(reason, message);
        }
        return value.strip();
    }

    /** Case-insensitive lookup key, so "Vienna Central" and "VIENNA CENTRAL" are the same Location. */
    public static String key(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
}
