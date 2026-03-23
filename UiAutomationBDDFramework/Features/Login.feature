Feature: To verify the Orange Hrms login

Background: Common steps for all the below scenarios
   Given User Launches the browser
   When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"

  Scenario: Successful Login with Valid Credentials
   And User enters user id as "Admin"
   And User enters password as "admin123"
   And Clicks on Login button
   Then Page Title should be "OrangeHRM"
   And close browser
  
  
  Scenario Outline: Login with valid and invalid Credentials
    And User enters user id as "<userid>"
    And User enters password as "<password>"
    And Clicks on Login button
    Then Page Title should be "OrangeHRM"
    And close browser   
    
    Examples:
  | url   		 | userid 			 |	password			|
  | enterurl   | enteruser	 |	enterpassword	|
