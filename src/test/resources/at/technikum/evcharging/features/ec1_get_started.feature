@IA6 @E-C1
Feature: Get Started
  As Customer, I want to register a Customer Account,
  so that I am allowed to use the EV Charging Network.

  The EV Charging Network assigns every new Customer a Customer ID and a prepaid
  Customer Account. Names do not identify a Customer.

  @C-01
  Scenario: Five Customers register and each receives a prepaid Customer Account
    When the following Customers register:
      | Name         |
      | Alex Morgan  |
      | Sam Taylor   |
      | Jamie Lee    |
      | Robin Parker |
      | Casey Jordan |
    Then the registered Customers and their Customer Accounts are:
      | Customer ID | Name         | Customer Account | Prepaid credit |
      | C001        | Alex Morgan  | ACC-C001         | 0.00           |
      | C002        | Sam Taylor   | ACC-C002         | 0.00           |
      | C003        | Jamie Lee    | ACC-C003         | 0.00           |
      | C004        | Robin Parker | ACC-C004         | 0.00           |
      | C005        | Casey Jordan | ACC-C005         | 0.00           |

  @C-01
  Scenario: Two different people with the same name can both register
    Given a Customer named "Alex Morgan" has registered
    When another Customer named "Alex Morgan" registers
    Then 2 Customers are registered
    And Customer "C001" named "Alex Morgan" has Customer Account "ACC-C001" with prepaid credit "0.00"
    And Customer "C002" named "Alex Morgan" has Customer Account "ACC-C002" with prepaid credit "0.00"

  @C-01 @edge
  Scenario: Surrounding spaces are not part of the registered name
    When a Customer named "  Jamie Lee  " registers
    Then Customer "C001" named "Jamie Lee" has Customer Account "ACC-C001" with prepaid credit "0.00"

  @C-01 @error
  Scenario: Registration needs a Customer name
    When a Customer named "   " tries to register
    Then the request is refused with "Registration needs a Customer name"
    And 0 Customers are registered
