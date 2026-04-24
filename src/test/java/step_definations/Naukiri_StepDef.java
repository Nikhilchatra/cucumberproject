package step_definations;

import io.cucumber.java.en.Then;
import pageOperation.NaukriResumeUpdater;

public class Naukiri_StepDef {
	NaukriResumeUpdater naukriResumeUpdater;
	
	public Naukiri_StepDef() {
		
		
		naukriResumeUpdater = new  NaukriResumeUpdater();
		
	}
	
	
	
	@Then("Update the resume in Naukiri Portal")
	public void update_the_resume_in_naukiri_portal() {
//		naukriResumeUpdater.verifyNaukiriResumeUpdate();
	}

}
