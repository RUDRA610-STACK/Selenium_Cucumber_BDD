Feature: validate login function

@alphabet
Scenario: validate with alphabet 
	Given user navigate to alphabet
	When user enter alphabet 
	Then user fine with alphabet
@numeric	
Scenario: validate with numeric 
	Given user navigate to numeric
	When user enter numeric 
	Then user fine with numeric
@special
Scenario: validate with special 
	Given user navigate to special
	When user enter special 
	Then user fine with special
@alphabet @numeric
Scenario: validate with alphanumeric 
	Given user navigate to alphanumeric
	When user enter alphanumeric 
	Then user fine with alphanumeric
@image
Scenario: validate with image 
	Given user navigate to image
	When user enter image 
	Then user fine with image			
		
