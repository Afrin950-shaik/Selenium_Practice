Feature: Login Functionality
Scenario: Login with valid credentials
Given User is on Demo Web Shop Login page
When User enters login email "sa0542717@gmail.com"
And User enters login password "Afrin*123"
And User clicks Login button
Then User should login successfully
Scenario: Login with invalid password
Given User is on Demo Web Shop Login page
When User enters login email "valid@gmail.com"
And User enters login password "Wrong123"
And User clicks Login button
Then Invalid login message should be displayed
Scenario: Login with invalid email
Given User is on Demo Web Shop Login page
When User enters login email "wrong@gmail.com"
And User enters login password "Test@123"
And User clicks Login button
Then Invalid login message should be displayed 
Scenario: Login with empty credentials
Given User is on Demo Web Shop Login page
When User enters login email ""
And User enters login password ""
And User clicks Login button
Then Invalid login message should be displayed