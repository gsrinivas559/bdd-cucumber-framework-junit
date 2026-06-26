Feature: Search and Place the order of Products 

@PlaceOrder
Scenario Outline: Search Experience for product search in both home and offers page 

Given User is on GreenKart landing Page
When user searched with shortname <Name> and extracted actual name of product
And Added "3" items of the selected product to cart
Then user proceeds to checkout and validate the <Name> items in Checkout page
And verify user has ability to enter promo code and place the order

Examples:
 |Name |
 |Tom  |
 |Beet |
