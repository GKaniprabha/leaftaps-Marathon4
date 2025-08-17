package testcases;

import org.testng.annotations.Test;

import base.ProjectSpecificMethod;
import pages.RecentlyViewEdit;
import pages.RecentlyViewCreate;

public class RunEditIndividual extends ProjectSpecificMethod{
	
	@Test
	public void runEdit() throws InterruptedException {
		
		RecentlyViewEdit rvE = new RecentlyViewEdit(driver);
		rvE.titleIndividual()
		.input()
		.button()
		.edit()
		.select()
		.mr()
		.fName()
		.save()
		.verifyEdit();
			
	}	

}
