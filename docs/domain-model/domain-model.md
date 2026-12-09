# EV Charging Network - Domain Model

The diagram describes the complete MVP target design. IA6 implements Locations, Charging Points, Customers, Customer Accounts and their management classes. Pricing, Network Status, Charging Sessions and Ledger operations follow in IA7.

```mermaid
---
config:
  look: classic
  theme: base
  class:
    look: classic
    hideEmptyMembersBox: true
  themeCSS: '.node[id*="classId-ChargingMode"] > .divider:last-child, .node[id*="classId-OperatingStatus"] > .divider:last-child {display:none;}'
---
classDiagram
direction TB
class Main {
  +main(String[] args) void
}
class LocationManager {
  +createLocation(name) Location
  +getLocation(name) Location
  +getLocations() Location[]
  +getNetworkStatus() NetworkStatus
}
class CustomerManager {
  +registerCustomer(id, name) Customer
  +getCustomer(id) Customer
  +getCustomers() Customer[]
}
class Location {
  -name : String
  +addChargingPoint(id, mode) ChargingPoint
  +getChargingPoint(id) ChargingPoint
  +setPriceList(prices) void
}
class ChargingPoint {
  -id : String
  -chargingMode : ChargingMode
  -operatingStatus : OperatingStatus
  +setOperatingStatus(status) void
  +isAvailable() boolean
  +getLocation() Location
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
class Customer {
  -id : String
  -name : String
  +getCustomerAccount() CustomerAccount
}
class CustomerAccount {
  -id : String
  -prepaidCredit : BigDecimal
  +topUp(amount, postedAt) TopUp
  +getPrepaidCredit() BigDecimal
  +startChargingSession(point, startedAt) ChargingSession
  +endChargingSession(session, endedAt, chargedEnergy) void
  +getLedger() Ledger
}
class PriceList {
  -energyPriceAc : BigDecimal
  -energyPriceDc : BigDecimal
  -parkingPriceAc : BigDecimal
  -parkingPriceDc : BigDecimal
  +getEnergyPrice(mode) BigDecimal
  +getParkingPrice(mode) BigDecimal
}
class NetworkStatus {
  -capturedAt : Instant
  +getLocations() Location[]
  +getCurrentPriceList(location) PriceList
  +getOperatingStatus(point) OperatingStatus
}
class Ledger {
  +getEntriesByPostedAt() LedgerEntry[]
  +getPrepaidCredit() BigDecimal
}
class LedgerEntry {
  <<abstract>>
  -postedAt : Instant
  +getAmount() BigDecimal
}
class TopUp {
  -amount : BigDecimal
  +getAmount() BigDecimal
}
class ChargingSession {
  -startedAt : Instant
  -endedAt : Instant
  -chargedEnergy : BigDecimal
  -energyPriceAtStart : BigDecimal
  -parkingPriceAtStart : BigDecimal
  +getChargingDuration() Duration
  +getChargingCost() BigDecimal
  +getAmount() BigDecimal
}
Main "1" *-- "1" LocationManager
Main "1" *-- "1" CustomerManager
LocationManager "1" o-- "0..*" Location : registers
CustomerManager "1" o-- "0..*" Customer : registers
Location "1" *-- "0..*" ChargingPoint : installs
Location "1" *-- "0..1" PriceList : current
LocationManager ..> NetworkStatus : produces
NetworkStatus --> "0..*" Location : reports
ChargingPoint ..> ChargingMode
ChargingPoint ..> OperatingStatus
Customer "1" *-- "1" CustomerAccount
CustomerAccount "1" *-- "1" Ledger
Ledger "1" *-- "0..*" LedgerEntry
LedgerEntry <|-- TopUp
LedgerEntry <|-- ChargingSession
ChargingSession "0..*" --> "1" ChargingPoint : uses
```

## Domain rules and relationships

- **Location** is the Glossary term for a charging station. A Location can temporarily have no Charging Points while it is being configured. Charging Point IDs are unique within a Location; each Charging Point knows exactly one owning Location.
- Both managers are registries (aggregation). Composition expresses exclusive ownership: Location owns Charging Points; Customer owns its Customer Account; Customer Account owns Ledger; Ledger owns its entries. A LedgerEntry cannot be shared between accounts. Main creates its two managers.
- Customer ID identifies a Customer; names may repeat. Registration creates one identified Customer Account. New prepaid credit is zero. Location and Customer constructors are package-scoped; the management classes handle creation and uniqueness. Management classes share the model package for this access boundary.
- A Charging Point has a fixed Charging Mode and starts Available. IA6 allows the Owner to record observed physical use or a fault. Out of Order must transition to Available before Occupied. These observations do not create or bill a Charging Session.
- **IA7 start preconditions:** Customer Account has positive prepaid credit; Charging Point is Available; its Location has a Price List. A Location without a Price List may be configured but cannot be used for a Charging Session. Starting captures the applicable energy/parking prices and changes Available to Occupied.
- **IA7 time semantics:** startedAt and endedAt are instants of the Charging Session. Charging Duration is derived from these instants, not supplied independently. postedAt is the accounting/posting time for sorting the Ledger. An ongoing Charging Session has no endedAt yet. The billing policy for fractions of a minute must be agreed before IA7 implementation.
- **IA7 settlement:** Charging Cost is Charged Energy times the captured energy price plus derived Charging Duration times the captured parking price. Settlement reduces prepaid credit and posts the Charging Session to the account's Ledger. Ending releases the point to Available unless a fault requires it to remain Out of Order.
- A ChargingSession references only its ChargingPoint. The Location is obtained through that point, avoiding contradictory Location/point arguments. The price snapshots remain unchanged when the current Price List changes.
- Network Status reports current Location-specific prices and every Charging Point's Operating Status at capturedAt. It is an informational snapshot, not another owner of those objects.
- Main and the test suite use the same explicit example-data files. Example quantities are test fixtures and do not belong to the domain model.

## Scope and traceability

| Scope | Story IDs | Model elements |
|---|---|---|
| IA6 | O-01, O-02 | LocationManager, Location, Main |
| IA6 | O-05, O-06 | ChargingPoint, ChargingMode, OperatingStatus |
| IA6 | C-01, O-14 | CustomerManager, Customer, CustomerAccount |
| IA7 | C-08, O-12 | NetworkStatus, LocationManager |
| IA7 | O-08 | PriceList, Location |
| IA7 | C-04, C-05, C-10, C-12, C-13, C-15, O-16 | CustomerAccount, Ledger, LedgerEntry, TopUp, ChargingSession |

The original Modelio export is retained in `history/` as design history. The current model is maintained in Mermaid.
