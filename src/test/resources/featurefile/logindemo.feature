Feature: cucumber demo tutorial
Feature: Login functionality
Background:
  Given in on the loginpage
When i enter valid username and password
And click on login button
Then navigate to the homepage
And profile icon display
  @smoke
    @login
  Scenario: Login with valid credentials

    @logout
    Scenario:logout validation
    When user click on profile
      And click on logout
      Then logout succful
      And login page display



