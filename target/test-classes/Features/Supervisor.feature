Feature: Supervisor Login and PSPC Report Navigation
As a Supervisor, I want to login to AROL dashboard and access PSPC reports 
so that I can review latest and recommended PSPC reports.

  Scenario Outline: Supervisor successful login and PSPC report access
    Given User is on AROL login page
    When Supervisor enters credentials "<email>" and "<password>"
    And Supervisor clicks Sign me in button
    And Supervisor navigates to PSPC section
    And Supervisor check Latest PSPC Report
    Then Supervisor can access Recommended PSPC Report
    Then Supervisor logs out of the application successfully

    Examples:
      | email                | password  | name                       |
    #  | ritunesh@iiti.ac.in  | iiti@1234 | Dr. Ritunesh Kumar         |
   #    | amiglani@iiti.ac.in  | iiti@1234 | Dr. Ankur Miglani          |
   #    | gourinath@iiti.ac.in | iiti@1234 | Dr. Gourinath Banda        |
      | neminath@iiti.ac.in  | iiti@1234 | Dr. Neminath Hubballi      |
      | kvivek@iiti.ac.in    | iiti@1234 | Dr. Vivek Kanhangad        |
      | mkgoyal@iiti.ac.in   | iiti@1234 | Dr. Manish Kumar Goyal     |
     | kcpradhan@iiti.ac.in | iiti@1234 | Dr. Kalandi Charan Pradhan |
      | thapasya@iiti.ac.in  | iiti@1234 | Dr. Thapasya J.            |
