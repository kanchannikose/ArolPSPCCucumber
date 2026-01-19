Feature: Students Login to Arol

  Scenario Outline: <department> Student successful login and dashboard access
    Given Student  is on the login page
    When Student enters a valid "<email>" and "<password>"
    And Student clicks on Sign me in button
    Then It should be redirected to dashboard
    And Verifies PSPC reports section is accessible
    Then Student performs successful logout

    Examples:
      | email                    | password  | department |   #Check dept
      | phd2401102004@iiti.ac.in | iiti@1234 | EE         |
       | phd2401202015@iiti.ac.in | iiti@1234 | EE         |
      | phd2401202014@iiti.ac.in | iiti@1234 |  EE        |
  # failed   | mt2002103022@iiti.ac.in | iiti@1234 |  ME     |
 #     | mt2502193014@iiti.ac.in  | iiti@1234 |   NA       |
# failed | phd2501194003@iiti.ac.in      | iiti@1234 |  EE        |
