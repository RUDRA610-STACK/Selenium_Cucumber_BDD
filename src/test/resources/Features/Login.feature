Feature: validate login page
Scenario Outline: validate with valid credential
	Given user navigate to login page
	When user enter <username> and <password>
	And click login
	Then logged in successful
Examples:
	| username | password |
	| standard_user | secret_sauce |
	| problem_user | secret_sauce |
	
	 