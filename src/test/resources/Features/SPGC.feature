Feature: Login to SPGC
  As a SPGC user
  I want to login to AROL dashboard and access PSPC reports
  So that I can review latest and recommended PSPC reports
  
Scenario: SPGC successful login and PSPC reports access 
 Given the SPGC user is on the login page
 When the user enters a valid email and password
 And Click on Sign me in button
 Then the SPGC user should be redirected to the dashboard
 Then Click on PSPC and check PSPC status
 Then Logout successfully
 

 