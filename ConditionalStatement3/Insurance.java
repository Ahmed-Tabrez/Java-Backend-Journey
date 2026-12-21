package com.kodewala.ConditionalStatement3;
/**
 * Conditions:
- Age must be between 18 and 60.
- Income must be at least ₹3,00,000.
- If the person smokes or has a serious disease, they require additional verification.
- Otherwise, approve the application.
 */

public class Insurance 
{
	int age;
	boolean smoker;
	boolean hasSeriousDisease;
	double annualIncome;
	
	
	public String ClaimInsurance(int age , boolean smoker , boolean hasSeriousDisease , double annualIncome ) {
	
	if(age <= 18 && age > 60 ) {
		return "Rejected , your age must be between 18 and 60";
	}
	else if(annualIncome < 300000)
	{
		return "Rejected : Your annual Income less than 300000";
	}
	else if(smoker || hasSeriousDisease)
	{
		return "we need to Check for further verification";
	}
	else
	{
		return "Yes your application has been approved";
	}
	
	}
	
}


