Feature: To Verify the Dashboard of Oranage HRMS

Background: Common steps for all the below scenarios
 	Given User Launches the browser
 	When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And User enters user id as "Admin"
    And User enters password as "admin123"
    And Clicks on Login button
    Then Page Title should be "OrangeHRM"

@regression
Scenario: Verify the dashboard Quick Launch links are working fine
    And User clicks on Assign Leave link
    And Validates the Assign Leave section
    And User navigates back to dashboard
    And User clicks on Leave list link
    And Validates the Leave List section
    And User navigates back to dashboard
    And User clicks on timesheet link
    And Validates the Select Employee section
    And User navigates back to dashboard
    And close browser
 
@regression 
 Scenario: Verify the presence of all the sections on dashboard
    And User verifies the presence of Time at work section 
    And User verifies the presence of My Actions section 
    And User verifies the presence of Quick Launch section 
    And close browser