Feature: Academic Office Login to Arol and PSPC Report Navigation
I want to login to AROL dashboard and access PSPC reports
So that I can review latest and recommended PSPC reports

Scenario: Academic Office successful login and PSPC reports access
Given the Academic Office user is on the login page
When the user enters a valid emailid and password
And click on Sign me in button
Then the Academic Office user should be redirected to the dashboard
And click on PSPC and check PSPC status
And logout successfully