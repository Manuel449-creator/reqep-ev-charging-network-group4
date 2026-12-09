@IA6 @E-O4
Feature: Manage Customers
  As Owner, I want to view registered Customers and their Customer Accounts,
  so that I know who uses the EV Charging Network.

  @O-14
  Scenario: View all five registered Customers
    Given the following Customers have registered:
      | Name         |
      | Alex Morgan  |
      | Sam Taylor   |
      | Jamie Lee    |
      | Robin Parker |
      | Casey Jordan |
    When the Owner views registered Customers
    Then the Customer overview is:
      | Customer ID | Name         | Customer Account | Prepaid credit |
      | C001        | Alex Morgan  | ACC-C001         | 0.00           |
      | C002        | Sam Taylor   | ACC-C002         | 0.00           |
      | C003        | Jamie Lee    | ACC-C003         | 0.00           |
      | C004        | Robin Parker | ACC-C004         | 0.00           |
      | C005        | Casey Jordan | ACC-C005         | 0.00           |

  @O-14 @edge
  Scenario: View Customers before the first Registration
    When the Owner views registered Customers
    Then the Customer overview has no Customers

  @O-14
  Scenario: A newly registered Customer appears in the next overview
    Given a Customer named "Alex Morgan" has registered
    When a Customer named "Sam Taylor" registers
    And the Owner views registered Customers
    Then the Customer overview is:
      | Customer ID | Name        | Customer Account | Prepaid credit |
      | C001        | Alex Morgan | ACC-C001         | 0.00           |
      | C002        | Sam Taylor  | ACC-C002         | 0.00           |
