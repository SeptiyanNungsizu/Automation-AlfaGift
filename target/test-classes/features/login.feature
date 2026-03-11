Feature: Login Alfagift

Scenario: User logins with phone number

  Given user is on the login page
  When user clicks the login button
  And user inputs password "Sizu!2!2"
  And user clicks next
  Then user is successfully logged in and dashboard page is displayed