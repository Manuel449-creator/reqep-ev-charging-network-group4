# Domain Model - Group 4

## Implemented IA6 model

```mermaid
classDiagram
direction TB
class Main {
  -LocationManager locationManager
  -CustomerManager customerManager
  +main(String[] args)$ void
  -runDemo() void
}
class LocationManager {
  -Map~String,Location~ locations
  +createLocation(String name) Location
  +getLocation(String name) Location
  +getLocations() List~Location~
}
class CustomerManager {
  -Map~String,Customer~ customers
  +registerCustomer(String name) Customer
  +getCustomer(String name) Customer
  +getCustomers() List~Customer~
}
class Location {
  -String name
  -Map~String,ChargingPoint~ chargingPoints
  +Location(String name)
  +getName() String
  +addChargingPoint(String id, ChargingMode mode) ChargingPoint
  +getChargingPoint(String id) ChargingPoint
  +getChargingPoints() List~ChargingPoint~
}
class Customer {
  -String name
  -BigDecimal balance
  +Customer(String name)
  +getName() String
  +getBalance() BigDecimal
}
class ChargingPoint {
  -String id
  -ChargingMode chargingMode
  -OperatingStatus operatingStatus
  +getId() String
  +getChargingMode() ChargingMode
  +getOperatingStatus() OperatingStatus
  +setOperatingStatus(OperatingStatus status) void
  +isAvailable() boolean
}
class ChargingMode {
  <<enumeration>>
  AC
  DC
}
class OperatingStatus {
  <<enumeration>>
  AVAILABLE
  OCCUPIED
  OUT_OF_ORDER
}
Main "1" *-- "1" LocationManager
Main "1" *-- "1" CustomerManager
LocationManager "1" *-- "0..*" Location : locations
CustomerManager "1" o-- "0..*" Customer : customers
Location "1" *-- "0..*" ChargingPoint : chargingPoints
ChargingPoint ..> ChargingMode : fixed type
ChargingPoint ..> OperatingStatus : current state
```

## Planned IA7 extensions

These classes and operations are a design proposal for the next iteration, not implemented IA6 functionality. The Location and Customer boxes show only the additional members.

```mermaid
classDiagram
direction TB
class Location {
  <<IA7 extension>>
  -PriceList priceList
  +setPriceList(PriceList priceList) void
  +getPriceList() PriceList
}
class PriceList {
  <<planned IA7>>
  -BigDecimal energyPriceAc
  -BigDecimal energyPriceDc
  -BigDecimal parkingPriceAc
  -BigDecimal parkingPriceDc
  +getEnergyPrice(ChargingMode mode) BigDecimal
  +getParkingPrice(ChargingMode mode) BigDecimal
}
class Customer {
  <<IA7 extension>>
  -List~LedgerEntry~ ledger
  +topUp(BigDecimal amount) void
  +startChargingSession(Location location, ChargingPoint point) ChargingSession
  +endChargingSession(ChargingSession session, BigDecimal energy, int minutes) void
  +getLedger() List~LedgerEntry~
}
class LedgerEntry {
  <<abstract, planned IA7>>
  -LocalDateTime timestamp
  +getTimestamp() LocalDateTime
  +getAmount() BigDecimal
}
class TopUp {
  <<planned IA7>>
  -BigDecimal amount
  +getAmount() BigDecimal
}
class ChargingSession {
  <<planned IA7>>
  -Location location
  -ChargingPoint chargingPoint
  -BigDecimal energyPrice
  -BigDecimal parkingPrice
  -BigDecimal chargedEnergy
  -int chargingDuration
  +getChargingCost() BigDecimal
  +getAmount() BigDecimal
}
class ChargingPoint {
  <<existing IA6>>
}
Location "1" *-- "0..1" PriceList : current prices
Customer "1" o-- "0..*" LedgerEntry : Ledger
LedgerEntry <|-- TopUp
LedgerEntry <|-- ChargingSession
ChargingSession "0..*" --> "1" Location
ChargingSession "0..*" --> "1" ChargingPoint
```

## Design decisions

- `Location` is the canonical Glossary term for a charging station.
- A newly created Location may have zero Charging Points during configuration. The supplied network has 10 Locations with 2 to 5 Charging Points each (33 in total). These example counts are not a permanent growth limit.
- Charging Point identifiers are unique within their Location. A Charging Point is created by its Location and cannot be moved between Locations.
- Location and Customer names are unique in their respective managers, ignoring leading/trailing whitespace and case. This follows the original name-based model; production Customer identities would need separate identifiers.
- Every new Charging Point is Available. Its Charging Mode is fixed. IA6 permits the Owner to set any of the three defined Operating Status values; automatic session-driven transitions follow in IA7.
- The Customer Account is represented by Customer fields. A new account starts with a Balance of EUR 0.00; financial operations and Ledger entries follow in IA7.
- Managers return read-only snapshots of collection membership in insertion order. Domain object status remains mutable through its dedicated method.
- Composition: Main owns its managers, LocationManager owns Locations, and Location owns Charging Points. Aggregation: CustomerManager manages Customers. The IA7 plan adds LedgerEntry generalization and ChargingSession associations.
- The IA7 design will snapshot the applicable energy and parking prices at the start of a Charging Session. Charged Energy uses BigDecimal to avoid binary rounding in money calculations. Charging Cost = energy x energy price + minutes x parking price.
- The original Modelio export is retained as `Domain-Model_Group4-original-modelio.pdf` for the final presentation's design reflection.
- `Names` is a validation utility, not a business domain object, and is omitted from the domain diagram.

## Traceability

| Story | Implemented classes |
|---|---|
| O-01, O-02 | Main, LocationManager, Location |
| O-05, O-06 | Location, ChargingPoint, ChargingMode, OperatingStatus |
| C-01, O-14 | Main, CustomerManager, Customer |
