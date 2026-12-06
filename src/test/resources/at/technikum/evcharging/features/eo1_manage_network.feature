# Epic E-O1: Manage Network | IA6 static MVP
# Source: Group 4 User Story Map and FA3; glossary term "Location" = station.
@IA6 @E-O1
Feature: Manage Network
  As Owner, I want to manage Locations and their Charging Points,
  so that the EV Charging Network is correctly represented and can grow.

  @O-01
  Scenario: Create a Location
    When the Owner creates Location "Vienna Central"
    Then Location "Vienna Central" exists without Charging Points

  @O-01 @error
  Scenario: Reject a duplicate Location name
    Given Location "Vienna Central" exists
    When the Owner tries to create Location " vienna central "
    Then the operation is rejected with "Location already exists: vienna central"
    And the EV Charging Network contains 1 Locations

  @O-01 @error
  Scenario: Reject an empty Location name
    When the Owner tries to create Location "   "
    Then the operation is rejected with "Location name must not be blank"
    And the EV Charging Network contains 0 Locations

  @O-02
  Scenario: View all ten example Locations and their Charging Points
    Given the following Locations and Charging Points exist:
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
    When the Owner views all Locations
    Then the Location overview contains exactly the listed Locations in creation order
    And every listed Location has the specified number of Charging Points
    And every listed Location has both AC and DC Charging Points
    And all listed Charging Points are Available

  @O-02 @edge
  Scenario: View an empty EV Charging Network
    When the Owner views all Locations
    Then the Location overview is empty

  @O-02 @edge
  Scenario: Viewing Locations does not allow callers to change the managed collection
    Given Location "Vienna Central" exists
    When the Owner views all Locations
    Then the Location overview cannot be modified
    And the EV Charging Network contains 1 Locations

  @O-05
  Scenario Outline: Add an AC or DC Charging Point to a Location
    Given Location "Vienna Central" exists
    When the Owner adds Charging Point "CP-01" with Charging Mode "<mode>" to Location "Vienna Central"
    Then Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "<mode>"
    And Charging Point "CP-01" at Location "Vienna Central" has Operating Status "Available"
    Examples:
      | mode |
      | AC   |
      | DC   |

  @O-05 @error
  Scenario: Reject a duplicate Charging Point identifier in the same Location
    Given Location "Vienna Central" exists
    And Charging Point "CP-01" with Charging Mode "AC" exists at Location "Vienna Central"
    When the Owner tries to add Charging Point " cp-01 " with Charging Mode "DC" to Location "Vienna Central"
    Then the operation is rejected with "Charging Point already exists: cp-01"
    And Location "Vienna Central" contains 1 Charging Points
    And Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "AC"

  @O-05 @edge
  Scenario: Charging Point identifiers are scoped to a Location
    Given Location "Vienna Central" exists
    And Location "Vienna North" exists
    And Charging Point "CP-01" with Charging Mode "AC" exists at Location "Vienna Central"
    When the Owner adds Charging Point "CP-01" with Charging Mode "DC" to Location "Vienna North"
    Then Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "AC"
    And Charging Point "CP-01" at Location "Vienna North" has Charging Mode "DC"

  @O-05 @error
  Scenario: Reject adding a Charging Point to an unknown Location
    When the Owner tries to add Charging Point "CP-01" with Charging Mode "AC" to Location "Unknown"
    Then the operation is rejected with "Unknown Location: Unknown"
    And the EV Charging Network contains 0 Locations

  @O-06
  Scenario Outline: Update the Operating Status without changing the Charging Mode
    Given Location "Vienna Central" exists
    And Charging Point "CP-01" with Charging Mode "DC" exists at Location "Vienna Central"
    And Charging Point "CP-01" at Location "Vienna Central" has been set to "<before>"
    When the Owner sets Charging Point "CP-01" at Location "Vienna Central" to "<after>"
    Then Charging Point "CP-01" at Location "Vienna Central" has Operating Status "<after>"
    And Charging Point "CP-01" at Location "Vienna Central" has Charging Mode "DC"
    And Charging Point "CP-01" at Location "Vienna Central" reports availability "<available>"
    Examples:
      | before       | after        | available |
      | Available    | Occupied     | false     |
      | Occupied     | Available    | true      |
      | Available    | Out of Order | false     |
      | Out of Order | Available    | true      |
      | Occupied     | Out of Order | false     |
      | Out of Order | Occupied     | false     |

  @O-06 @error
  Scenario: Reject a status update for an unknown Charging Point
    Given Location "Vienna Central" exists
    When the Owner tries to set Charging Point "Unknown" at Location "Vienna Central" to "Occupied"
    Then the operation is rejected with "Unknown Charging Point: Unknown"
    And Location "Vienna Central" contains 0 Charging Points
