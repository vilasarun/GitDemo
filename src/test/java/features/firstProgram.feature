Feature: Application Login

Background:
Given set up the entries in database
When launch the browser from config variables
And hit the home page url of banking site



@RegressionTest 
Scenario: Admin page default login
Given User is on NetBanking landing page 
When User login into application with username "admin" and password "1234"
Then Home page is displayed
And Cards are displayed 
 
@SmokeTest
Scenario: User page default login
Given User is on NetBanking landing page 
When User login into application with username "user1" and password "0987"
Then Home page is displayed
And Cards are displayed 

@SmokeTest @RegressionTest
Scenario Outline: User page default login
Given User is on NetBanking landing page 
When User login into application with username "<Username>" and password "<Password>" combination
Then Home page is displayed
And Cards are displayed 

Examples:
| Username | Password |
| debitusr | 0123     |
| creditusr| 4567     |
| credbeduser | 8778 |     
| credbeduser2 | 8758 |

@RegressionTest
Scenario: RSA register page sign up
Given when user is on default register page
When user sign up into application
| vilas |
|8884882141|
|vilasp631@gmail.com|
Then Home page is displayed
And Cards are displayed
