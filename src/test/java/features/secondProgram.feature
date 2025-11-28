Feature: Application Login

Background:
When launch the browser from config variables
And hit the home page url of banking site

 
@SmokeTest @NetBanking 
Scenario: User page default login
Given User is on NetBanking landing page 
When User login into application with username "user1" and password "0987"
Then Home page is displayed
And Cards are displayed 

@SmokeTest @RegressionTest @Mortgage
Scenario Outline: Mortgage User page default login
Given User is on NetBanking landing page 
When User login into application with username "<Username>" and password "<Password>" combination
Then Home page is displayed
And Cards are displayed 

Examples:
| Username | Password |
| debitusr | 0123     |
| creditusr| 4567     |


