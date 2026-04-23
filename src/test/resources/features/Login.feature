Feature: Login Functionality for the application

  Background:
  Given User is on the login page
  
 Scenario Outline: Valid login attempt
  When user enters "<UserName>" as UserName and "<Password>" as Password
  And User clicked on Submit Button
  Then User is landed to the homepage
  
  Examples:
  | UserName  | Password |
  | student   | Password123 |