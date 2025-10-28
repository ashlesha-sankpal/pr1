Feature: Verify amazon home page options


Scenario: To verify open positions for students in carrear

  Given User logged in to application
  And User click on Careers option
  When User click on View open jobs under Opportunities for students
  And User select country of region as "China"
  And User select city as "Biging"
  Then Verify that all the results should have county code "CHI" and city name "Biging"
  

Scenario: To verify open positions for students in carrear

  Given User logged in to allipcation using userName 'Test@gmail.com' and password '12345'
  And User click on Careers option
  And User click on View open jobs under Opportunities for students
  When User select country of region as "China"
  And User select city as "Biging"
  Then Verify that all the results should have county code "CHI" and city name "Biging"
  
  
  Scenario: To verify open positions for students in carrear
  
  Given User on home page
  And User click on Careers option
  And User click on View open jobs under Opportunities for students
  When User select country of region as "China"
  And User select city as "Biging"
  Then Verify that all the results should have county code "CHI" and city name "Biging"
  
Scenario: User attempts to sign up with provided details
Given User fill the sign up from with:

| Field              | Value     |
| Name               | Velocity  |
| Last Name          | Testing   |
| Mobile             | 2165626   |
| Address            | Pune      |
  