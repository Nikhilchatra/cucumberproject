package runners;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import core_logic.Drivers;
import data_Providers.ConfigReader;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features = { "src/test/java/Features" }, glue = {
		"step_definations" }, dryRun = false, monochrome = true, 
//				plugin = {"pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter" }, 
				tags = "@Naukiri")

public class TestRunner extends AbstractTestNGCucumberTests {
	public static String tagName = null;
	
	Drivers drivers = new Drivers();
	
	
	@BeforeClass
	
	public void setUp()
	{
		ConfigReader configReader = new ConfigReader();
		
		String browser = configReader.getBrowser();
		drivers.instantiateDrivers(browser);
	}
	
	
	@AfterClass
	
	public void teardown()
	{
//		drivers.quitBrowser();
	}
	
	
	
	

}
