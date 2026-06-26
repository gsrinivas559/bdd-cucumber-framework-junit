Feature: Search and Place the order of Products 

@OffersPage
Scenario: Search Experience for product search in both home and offers page 

Given User is on GreenKart landing Page
When user searched with shortname Tom and extracted actual name of product
Then user searched with Tom shortname in offers page
And validate product name in offers page matches with landing page

@OffersPage
Scenario Outline: Search Experience for product search in both home and offers page 

Given User is on GreenKart landing Page
When user searched with shortname <Name> and extracted actual name of product
Then user searched with <Name> shortname in offers page
And validate product name in offers page matches with landing page

Examples:
 |Name |
 |Tom  |
 |Beet |
