package testcases;

import org.testng.annotations.Test;

import base.ProjectSpecificMethod;
import pages.RecentlyViewCreate;

public class RunCreateIndividuals extends ProjectSpecificMethod{

	@Test
	public void runCreate() {
		
		RecentlyViewCreate rvC = new RecentlyViewCreate(driver);
		/*lp.enterUserName();
		lp.enterPassword();
		lp.clickLoginButton()
		.notification()
		.viewAll()
		.partyConsent()
		.indivuduals()*/
		rvC.newIndividual()
		.lastName()
		.save()
		.verify();	
	}	
		
}
