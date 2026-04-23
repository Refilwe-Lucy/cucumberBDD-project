Feature: Profile Management

  Background:
  Given User is on the login page
  When User enters "student" as UserName and "Password123" as Password
  And User clicked on Submit Button
  Then User should be landed on homepage
  
 Scenario: Update profile name successfully
  When User updates profile name to "Refilwe Mak"
  Then Profile should be updated successfully
  
 Scenario: Update profile name with special characters
   When User updates profile name to "@TestUser#1"
   Then Profile should be updated successfully