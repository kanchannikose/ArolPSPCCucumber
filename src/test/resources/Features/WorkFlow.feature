@PSPCWorkflow @AROL
Feature: Complete End-to-End PSPC workflow
  # Scenario 1: Student checks PSPC status (View only)
  Scenario: Student verifies PSPC status without modification
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When Student logs in with credentials "phd2501151001@iiti.ac.in" and "iiti@1234"
    And Student navigates to "PSPC" section
    And Student logs out successfully

  # Scenario 2: Supervisor recommends PSPC faculty panel
  Scenario: Supervisor accepts pending PSPC report and recommends faculty
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When Supervisor logs in with credentials "krushna@iiti.ac.in" and "iiti@1234"
    And Supervisor navigates to "PSPC as Supervisor" then "Pending PSPC Report"
    And Supervisor selects faculty panel:
      | PSPC_1 | Dr. Devendra Deshmukh     |
      | PSPC_2 | Dr. Sanjram Premjit Khanganba |
      | PSPC_3 | Dr. Shaikh M Mobin        |
      | PSPC_4 | Dr. Neeraj Mishra         |
      | PSPC_5 | Dr. Raghunath Sahoo       |
      | PSPC_6 | Dr. Ankhi Roy             |
    And Supervisor clicks "Recommend" button
    And Supervisor searches student in "Recommended PSPC Report" using browser search
    And Supervisor logs out successfully


  # Scenario 3: DPGC reviews and recommends supervisor's PSPC panel
  Scenario: DPGC approves supervisor recommended PSPC faculty panel
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When DPGC logs in with credentials "dpgcphy@iiti.ac.in" and "iiti@1234"
    And DPGC navigates to "PSPC" then "Pending PSPC Report"
    And DPGC selects faculty panel:
      | PSPC_1 | Dr. Ankhi Roy            |
      | PSPC_2 | Dr. Devendra Deshmukh    |
    And DPGC clicks "Recommend" button
    And DPGC searches student in "Recommended PSPC Report" using browser search
    And DPGC logs out successfully

  # Scenario 4: HOD approves recommended PSPC panel
  Scenario: HOD approves recommended PSPC faculty panel
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When HOD logs in with credentials "hodphysics@iiti.ac.in" and "iiti@1234"
    And HOD navigates to "PSPC" then "Pending PSPC Report"
    And HOD selects faculty panel:
      | PSPC_1 | Dr. Devendra Deshmukh |
      | PSPC_2 | Dr. Ankhi Roy         |
      | PSPC_3 | Dr. Neeraj Mishra     |
    And HOD clicks "Recommended" button
    And HOD searches student in "Recommended PSPC Report" using browser search
    And HOD logs out successfully



# Scenario 5: Academic Office verifies approved PSPC reports 
  Scenario: Academic Office reviews and verifies HOD approved reports
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When Academic Office logs in with credentials "doaa-office@iiti.ac.in" and "iiti@1234"
    And Academic Office navigates to "PSPC" then "Pending PSPC Report"
    And Academic Office selects faculty panel:
      | PSPC_1 | Dr. Raghunath Sahoo          |
      | PSPC_2 | Dr. Sanjram Premjit Khanganba |
      | PSPC_3 | Select Faculty               |
    And Academic Office clicks "Recommended" radio button
    And Academic Office searches student in PSPC reports using browser find
    And Academic Office navigates to "PSPC Report" section
    Then Academic Office navigates to "Verified Report" section
    And Academic Office logs out successfully
   
   
  # Scenario 6: SPGC performs final approval
  Scenario: SPGC approves Academic Office verified PSPC reports
    Given User is on AROL academic login page "http://devacademic.iiti.ac.in/login"
    When SPGC logs in with credentials "adoaa-pg@iiti.ac.in" and "iiti@1234"
    And SPGC navigates to "Approve PSPC" then "Pending Report"
    And SPGC selects faculty panel:
      | PSPC_1 | Dr. Raghunath Sahoo         |
      | PSPC_2 | Dr. Sanjram Premjit Khanganba |
      | PSPC_3 | Select Faculty               |
    And SPGC clicks "Recommended" radio button
    And SPGC navigates to "PSPC Report"
    And SPGC navigates to "Approved Report"
    And SPGC logs out successfully


#@StudentList @PSPCWorkflow @smoke @ignore  # ← Added @ignore tag 
  Scenario: Verify student exists in old AROL system
    Given User is on old AROL page "http://devacademic.iiti.ac.in:8084/academic/index.jsp"
    When  user login with credentials "amb" and "ROL@js#4371"
    And User navigates to "Other" menu second item
    And User searches student in student list using browser search
    And User logs out 

  
