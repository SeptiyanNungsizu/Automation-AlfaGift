Feature: Logout Alfagift

Scenario: User logs out from application

  Given user is logged in and on the dashboard page
  When user clicks profile icon
  And user clicks logout button
  And user confirms logout
  Then user successfully logs out and returns to login page
