@Smoke @Functional @Regression
Feature: OrangeHRM Login function test 

Background:
Given Open any browser
And Go to application with link


@Positive @OR-6
Scenario: Login should pass with valid credentials

When put valid user
And put valid password
And click login button
Then login should pass & logout button should there

@Negative @OR-7
Scenario: Login should fail with invalid  credentials

When put invalid user
And put invalid password
And click login button
Then login should failed & no logout button

@Negative @OR-10
Scenario: Login should fail with invalid user & valid pass

When put invalid user
And put valid password
And click login button
Then login should failed & no logout button

@Negative @OR-9
Scenario: Login should fail with valid user & invalid pass

When put valid user
And put invalid password
And click login button
Then login should failed & no logout button

@Negative @OR-8
Scenario: Login should fail with empty credientials 

When put empty user
And put empty password
And click login button
Then login should failed & no logout button

@Negative @OR-11
Scenario: Login should fail with empty user & valid password

When put empty user
And put valid password
And click login button
Then login should failed & no logout button

@Negative @OR-12
Scenario: Login should fail with valid user & empty password

When put valid user
And put empty password
And click login button
Then login should failed & no logout button