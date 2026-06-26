Feature: User Registration 
Scenario: Register a new user successfully
Given User is on Demo Web Shop Register page
When User selects gender
And User enters first name "Shaik"
And User enters last name "Afrin"
And User enters email "random"
And User enters password "Test@123"
And User enters confirm password "Test@123"
And User clicks Register button
Then Registration should be successful
Scenario: Register with empty mandatory fields
Given User is on Demo Web Shop Register page
When User clicks Register button
Then Mandatory field errors should be displayed
Scenario: Register with invalid email
Given User is on Demo Web Shop Register page
When User selects gender
And User enters first name "Shaik"
And User enters last name "Afrin"
And User enters email "abc"
And User enters password "Test@123"
And User enters confirm password "Test@123"
And User clicks Register button
Then Invalid email error should be displayed
Scenario: Register with password mismatch
Given User is on Demo Web Shop Register page
When User selects gender
And User enters first name "Shaik"
And User enters last name "Afrin"
And User enters email "afrin123@gmail.com"
And User enters password "Test@123"
And User enters confirm password "Test@456"
And User clicks Register button
Then Password mismatch error should be displayed
Scenario: Register with existing email
Given User is on Demo Web Shop Register page
When User selects gender
And User enters first name "Shaik"
And User enters last name "Afrin"
And User enters email "existing@gmail.com"
And User enters password "Test@123"
And User enters confirm password "Test@123"
And User clicks Register button
Then Existing email error should be displayed