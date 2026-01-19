Feature: AROL Portal Hooks Demo
Test hooks execution and screenshot capture
  Scenario:s
    Given browser setup
    When User inside before step
    And User outside before step
    Then User inside tear down 
    