Feature:data table demo feature
  Scenario Outline: login with valid invalid data
  Given go to the loginpage
  When enter credentails <username> and <password>
  And press the enter
  Then user navigate to the homepage for validation


    Examples:
      | username | password |
      | user1    | pass1    |
      | user2    | pass2    |
