Feature: Login using Background
Background: user able to login to sauce demo app
Given user launch the browser
When User provided "standard_user" and "secret_sauce" to login
Then User navigated to homepage

Scenario: User able to click on all itema option
And Click on hamburger icon 
And select All Items option 


Scenario: user able to add product to cart
When click on add to cart button
Then product should be added to cart
And Close the browser

