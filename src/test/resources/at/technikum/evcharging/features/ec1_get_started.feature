# Epic E-C1: Get Started | C-01 is the static part of this Epic.
# C-04/C-05 and all other dynamic/backlog stories belong to later iterations.
@IA6 @E-C1
Feature: Get Started
  As Customer, I want to register a Customer Account,
  so that I am allowed to use the EV Charging Network.

  @C-01
  Scenario: Register five Customers with new prepaid Customer Accounts
    When the following Customers register:
      | Customer      |
      | Alex Morgan   |
      | Sam Taylor    |
      | Jamie Lee     |
      | Robin Parker  |
      | Casey Jordan  |
    Then exactly those 5 Customers are registered
    And every new Customer Account has a Balance of "0.00"

  @C-01 @error
  Scenario: Reject a duplicate Customer name
    Given Customer "Alex Morgan" is registered
    When a Customer tries to register as " alex morgan "
    Then the operation is rejected with "Customer already exists: alex morgan"
    And 1 Customers are registered

  @C-01 @error
  Scenario: Reject an empty Customer name
    When a Customer tries to register as "   "
    Then the operation is rejected with "Customer name must not be blank"
    And 0 Customers are registered

  @C-01 @edge
  Scenario: Trim a Customer name when registering
    When the following Customers register:
      | Customer      |
      |  Alex Morgan  |
    Then Customer "alex morgan" has registered name "Alex Morgan"
