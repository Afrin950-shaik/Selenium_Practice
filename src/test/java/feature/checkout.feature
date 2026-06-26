Feature: Checkout
 
Scenario: Checkout Product
 
Given User has product in cart
When User accepts terms and conditions
And User clicks Checkout button
Then Checkout page should be displayed