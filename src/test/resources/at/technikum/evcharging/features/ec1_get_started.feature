@IA6 @E-C1
Feature: Get Started
  As Customer, I want to register an identified Customer Account,
  so that I am allowed to use the EV Charging Network.

  @C-01
  Scenario: Register five Customers with individual prepaid Customer Accounts
    When the following Customers register:
      | Customer ID | Name |
      | C001 | Alex Morgan |
      | C002 | Sam Taylor |
      | C003 | Jamie Lee |
      | C004 | Robin Parker |
      | C005 | Casey Jordan |
    Then the registered Customers and their Customer Accounts are:
      | Customer ID | Name | Customer Account | Prepaid credit |
      | C001 | Alex Morgan | ACC-C001 | 0.00 |
      | C002 | Sam Taylor | ACC-C002 | 0.00 |
      | C003 | Jamie Lee | ACC-C003 | 0.00 |
      | C004 | Robin Parker | ACC-C004 | 0.00 |
      | C005 | Casey Jordan | ACC-C005 | 0.00 |

  @C-01
  Scenario: Different people can have the same name
    Given Customer "C001" named "Alex Morgan" is registered
    When Customer "C006" named "Alex Morgan" registers
    Then 2 Customers are registered
    And Customer "C001" has Customer Account "ACC-C001" with prepaid credit "0.00"
    And Customer "C006" has Customer Account "ACC-C006" with prepaid credit "0.00"

  @C-01 @error
  Scenario: An existing Customer identifier cannot be registered again
    Given Customer "C001" named "Alex Morgan" is registered
    When Customer "C001" named "Sam Taylor" tries to register
    Then the request is refused because the Customer identifier is already registered
    And 1 Customers are registered
    And Customer "C001" is named "Alex Morgan"

  @C-01 @error
  Scenario: Registration needs a Customer name
    When Customer "C001" named "" tries to register
    Then the request is refused because a Customer name is required
    And 0 Customers are registered

  @C-01 @error
  Scenario: Registration needs a Customer identifier
    When Customer "" named "Alex Morgan" tries to register
    Then the request is refused because a Customer identifier is required
    And 0 Customers are registered
