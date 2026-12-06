# Epic E-O4: Manage Customers | O-14 is the static part of this Epic.
@IA6 @E-O4
Feature: Manage Customers
  As Owner, I want to view registered Customers,
  so that I know who uses my EV Charging Network.

  @O-14
  Scenario: View all five registered Customers
    Given the following Customers are registered:
      | Customer     |
      | Alex Morgan  |
      | Sam Taylor   |
      | Jamie Lee    |
      | Robin Parker |
      | Casey Jordan |
    When the Owner views registered Customers
    Then the Customer overview contains exactly the listed Customers in registration order

  @O-14 @edge
  Scenario: View Customers before anyone has registered
    When the Owner views registered Customers
    Then the Customer overview is empty

  @O-14 @edge
  Scenario: Viewing Customers does not allow callers to remove registrations
    Given Customer "Alex Morgan" is registered
    When the Owner views registered Customers
    Then the Customer overview cannot be modified
    And 1 Customers are registered
