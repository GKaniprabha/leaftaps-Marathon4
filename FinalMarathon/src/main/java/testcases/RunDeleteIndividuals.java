package testcases;

import org.testng.annotations.Test;

import base.ProjectSpecificMethod;
import pages.RecentlyViewDelete;


public class RunDeleteIndividuals extends ProjectSpecificMethod{

	@Test
	public void runDelete() throws InterruptedException {
		
		RecentlyViewDelete rvD = new RecentlyViewDelete(driver);
	    rvD.titleIndividual()
	    .input()
	    .button()
	    .delete()
	    .select()
	    .msg()
	    .inputName()
	    .verifyDelete();
	}
}
