@IA6 @E-O1
Feature: Manage Network
  As Owner, I want to manage Locations and their Charging Points,
  so that the EV Charging Network is correctly represented and can grow.

  @O-01
  Scenario: Create a Location before installing its Charging Points
    When the Owner creates Location "Vienna Central"
    Then Location "Vienna Central" has 0 Charging Points

  @O-01 @error
  Scenario: Do not create the same Location twice
    Given Location "Vienna Central" exists
    When the Owner tries to create Location "VIENNA CENTRAL"
    Then the request is refused with "Location Vienna Central already exists"
    And the EV Charging Network has 1 Locations

  @O-01 @error
  Scenario: A Location needs a name
    When the Owner tries to create Location ""
    Then the request is refused with "A Location needs a name"
    And the EV Charging Network has 0 Locations

  @O-02
  Scenario: View the example network of 10 Locations with 2 to 5 Charging Points each
    Given the Owner has installed the following Charging Points:
      | Location           | Charging Point | Charging Mode |
      | Vienna Central     | CP-01          | AC            |
      | Vienna Central     | CP-02          | DC            |
      | Vienna North       | CP-01          | AC            |
      | Vienna North       | CP-02          | AC            |
      | Vienna North       | CP-03          | DC            |
      | Vienna South       | CP-01          | AC            |
      | Vienna South       | CP-02          | DC            |
      | Vienna South       | CP-03          | DC            |
      | Vienna South       | CP-04          | AC            |
      | Vienna West        | CP-01          | DC            |
      | Vienna West        | CP-02          | AC            |
      | Vienna West        | CP-03          | DC            |
      | Vienna West        | CP-04          | AC            |
      | Vienna West        | CP-05          | DC            |
      | Graz Central       | CP-01          | DC            |
      | Graz Central       | CP-02          | AC            |
      | Linz Central       | CP-01          | AC            |
      | Linz Central       | CP-02          | DC            |
      | Linz Central       | CP-03          | AC            |
      | Salzburg Central   | CP-01          | DC            |
      | Salzburg Central   | CP-02          | DC            |
      | Salzburg Central   | CP-03          | AC            |
      | Salzburg Central   | CP-04          | AC            |
      | Innsbruck Central  | CP-01          | AC            |
      | Innsbruck Central  | CP-02          | DC            |
      | Innsbruck Central  | CP-03          | AC            |
      | Innsbruck Central  | CP-04          | DC            |
      | Innsbruck Central  | CP-05          | AC            |
      | Klagenfurt Central | CP-01          | AC            |
      | Klagenfurt Central | CP-02          | DC            |
      | St Poelten Central | CP-01          | DC            |
      | St Poelten Central | CP-02          | AC            |
      | St Poelten Central | CP-03          | DC            |
    When the Owner views all Locations
    Then the overview lists the Locations in this order with these numbers of Charging Points:
      | Location           | Charging Points |
      | Vienna Central     | 2               |
      | Vienna North       | 3               |
      | Vienna South       | 4               |
      | Vienna West        | 5               |
      | Graz Central       | 2               |
      | Linz Central       | 3               |
      | Salzburg Central   | 4               |
      | Innsbruck Central  | 5               |
      | Klagenfurt Central | 2               |
      | St Poelten Central | 3               |
    And the overview shows every installed Charging Point with its Charging Mode and Operating Status "Available"

  @O-02 @edge
  Scenario: View the EV Charging Network before the first Location is created
    When the Owner views all Locations
    Then the Location overview has no Locations

  @O-02
  Scenario: A newly opened Location appears in the next overview
    Given Location "Vienna Central" exists
    When the Owner creates Location "Vienna North"
    And the Owner views all Locations
    Then the Location names in the overview are:
      | Location |
      | Vienna Central |
      | Vienna North |

  @O-05
  Scenario Outline: Install a Charging Point with a fixed Charging Mode
    Given Location "Vienna Central" exists
    When the Owner adds Charging Point "CP-01" with Charging Mode "<mode>" to Location "Vienna Central"
    Then Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "<mode>"
    And Charging Point "CP-01" at Location "Vienna Central" has Operating Status "Available"
    Examples:
      | mode |
      | AC |
      | DC |

  @O-05 @error
  Scenario: Do not replace an installed Charging Point with a duplicate identifier
    Given Location "Vienna Central" exists
    And Charging Point "CP-01" with Charging Mode "AC" exists at Location "Vienna Central"
    When the Owner tries to add Charging Point "CP-01" with Charging Mode "DC" to Location "Vienna Central"
    Then the request is refused with "Charging Point CP-01 already exists at Vienna Central"
    And Location "Vienna Central" has 1 Charging Points
    And Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "AC"

  @O-05
  Scenario: Two Locations can use the same local Charging Point identifier
    Given Location "Vienna Central" exists
    And Location "Vienna North" exists
    And Charging Point "CP-01" with Charging Mode "AC" exists at Location "Vienna Central"
    When the Owner adds Charging Point "CP-01" with Charging Mode "DC" to Location "Vienna North"
    Then Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "AC"
    And Charging Point "CP-01" at Location "Vienna North" has Charging Mode "DC"

  @O-05 @error
  Scenario: Charging Points cannot be installed at an unknown Location
    When the Owner tries to add Charging Point "CP-01" with Charging Mode "AC" to Location "Unknown"
    Then the request is refused with "Unknown Location: Unknown"
    And the EV Charging Network has 0 Locations

  # In IA6 the Owner records the observed physical status of a Charging Point.
  # These updates do not start or bill Charging Sessions (IA7).
  # Team assumption, not stated in the Customer Needs: a Charging Point that is
  # Out of Order must be repaired (Available) before it can be Occupied.
  @O-06
  Scenario Outline: Record observed use, release, repair or a fault
    Given Location "Vienna Central" exists
    And Charging Point "CP-01" with Charging Mode "DC" exists at Location "Vienna Central"
    And Charging Point "CP-01" at Location "Vienna Central" has been set to "<before>"
    When the Owner sets Charging Point "CP-01" at Location "Vienna Central" to "<after>"
    Then Charging Point "CP-01" at Location "Vienna Central" has Operating Status "<after>"
    And Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "DC"
    Examples:
      | before | after |
      | Available | Occupied |
      | Occupied | Available |
      | Available | Out of Order |
      | Out of Order | Available |
      | Occupied | Out of Order |

  @O-06 @error
  Scenario: A faulty Charging Point must return to service before being occupied
    Given Location "Vienna Central" exists
    And Charging Point "CP-01" with Charging Mode "AC" exists at Location "Vienna Central"
    And Charging Point "CP-01" at Location "Vienna Central" has been set to "Out of Order"
    When the Owner tries to set Charging Point "CP-01" at Location "Vienna Central" to "Occupied"
    Then the request is refused with "Charging Point CP-01 is Out of Order and must be Available before it can be Occupied"
    And Charging Point "CP-01" at Location "Vienna Central" has Operating Status "Out of Order"

  @O-06 @error
  Scenario: An unknown Charging Point cannot have its Operating Status changed
    Given Location "Vienna Central" exists
    When the Owner tries to set Charging Point "Unknown" at Location "Vienna Central" to "Occupied"
    Then the request is refused with "Unknown Charging Point: Unknown"
    And Location "Vienna Central" has 0 Charging Points
