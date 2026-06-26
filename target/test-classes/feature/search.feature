Feature: Search Product
Scenario: Search a product successfully
 
Given User is on Demo Web Shop home page
When User enters "Laptop" in the search box
And User clicks the Search button
Then Search results should be displayed