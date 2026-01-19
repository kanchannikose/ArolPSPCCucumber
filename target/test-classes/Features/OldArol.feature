Feature: Login to Old Arol 

  Scenario: login to old Arol with valid credentials
    Given User is on the login page
    When User enters Username and Password
    And Clicks on the login button
    Then User should be redirected to the dashboard
    Then Click on other and select All PSPC status
    And Check Student list
    Then Logout successfully from old Arol
