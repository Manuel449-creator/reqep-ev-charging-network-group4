package at.technikum.evcharging.model;
/** The three Operating Status values defined by the Group 4 Glossary. */
public enum OperatingStatus {
    AVAILABLE("Available"), OCCUPIED("Occupied"), OUT_OF_ORDER("Out of Order");
    private final String label;
    OperatingStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
}
