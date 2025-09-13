Feature: Login page Automation of sauce demo App

Scenario Outline: Verify Login with valid credentials
  Given User launch the browser
  When User provided valid "<username>" and "<password>"
  And User clicked on Login button
  Then User is navigated to Homepage
  And Close the browser
  
  Examples:
  | username | password |
  | standard_user | secret_sauce |
  | problem_user | secret_sauce |
  | performance_glitch_user | secret_sauce |