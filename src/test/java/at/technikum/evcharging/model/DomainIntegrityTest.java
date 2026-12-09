package at.technikum.evcharging.model;

import at.technikum.evcharging.support.DomainException;
import org.junit.jupiter.api.Test;
import static at.technikum.evcharging.support.DomainException.Reason.*;
import static org.junit.jupiter.api.Assertions.*;

class DomainIntegrityTest {
    @Test
    void locationOverviewIsAnImmutableMembershipSnapshot() {
        var manager = new LocationManager();
        manager.createLocation("Central");
        var snapshot = manager.getLocations();
        manager.createLocation("North");
        assertEquals(1, snapshot.size());
        assertEquals(2, manager.getLocations().size());
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
    }

    @Test
    void customerOverviewDoesNotAllowRegistrationsToBeRemoved() {
        var manager = new CustomerManager();
        manager.registerCustomer("C001", "Alex Morgan");
        var snapshot = manager.getCustomers();
        manager.registerCustomer("C002", "Sam Taylor");
        assertEquals(1, snapshot.size());
        assertEquals(2, manager.getCustomers().size());
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
    }

    @Test
    void chargingPointMembershipCannotBeModifiedOutsideItsLocation() {
        var location = new LocationManager().createLocation("Central");
        location.addChargingPoint("P1", ChargingMode.AC);
        var snapshot = location.getChargingPoints();
        location.addChargingPoint("P2", ChargingMode.DC);
        assertEquals(1, snapshot.size());
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
        assertSame(location, location.getChargingPoint("P1").getLocation());
    }

    @Test
    void invalidChargingPointInputDoesNotInstallAPartialPoint() {
        var location = new LocationManager().createLocation("Central");
        assertEquals(MODE_REQUIRED, assertThrows(DomainException.class,
                () -> location.addChargingPoint("P1", null)).getReason());
        assertEquals(POINT_ID_REQUIRED, assertThrows(DomainException.class,
                () -> location.addChargingPoint(" ", ChargingMode.AC)).getReason());
        assertTrue(location.getChargingPoints().isEmpty());
    }

    @Test
    void invalidStatusDoesNotChangeTheExistingStatus() {
        var location = new LocationManager().createLocation("Central");
        var point = location.addChargingPoint("P1", ChargingMode.AC);
        assertEquals(STATUS_REQUIRED, assertThrows(DomainException.class,
                () -> point.setOperatingStatus(null)).getReason());
        assertEquals(OperatingStatus.AVAILABLE, point.getOperatingStatus());
    }

    @Test
    void normalizingIdentifiersCannotCreateTwoAccountsForTheSameCustomer() {
        var manager = new CustomerManager();
        var customer = manager.registerCustomer(" c001 ", " Alex Morgan ");
        assertEquals("C001", customer.getId());
        assertEquals("Alex Morgan", customer.getName());
        assertEquals(CUSTOMER_EXISTS, assertThrows(DomainException.class,
                () -> manager.registerCustomer("C001", "Other person")).getReason());
        assertSame(customer, manager.getCustomer("c001"));
        assertEquals("ACC-C001", customer.getCustomerAccount().getId());
        assertEquals(1, manager.getCustomers().size());
    }
}
