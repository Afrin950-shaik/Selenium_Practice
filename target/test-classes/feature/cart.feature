Feature: Add Product to Cart
 
Scenario: Add Laptop to Cart
 
Given User is logged in
When User searches for "Laptop"
And User opens the Laptop product
And User clicks Add to Cart
Then Product should be added to Shopping Cart
 