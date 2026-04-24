package pageObjects;

public class Naukiri_PageObjects {
	
	
	
	public String getLoginLinkXpath()
	{
		return "//a[contains(text(),'Login')]";
	}

	
	public String getUsernameXpath()
	{
		return "//label[contains(text(),'Email ID / Username')]//following::input[@placeholder='Enter your active Email ID / Username']";
	}
	
	
	public String getPasswordXpath()
	{
		return "//label[contains(text(),'Password')]//following::input[@placeholder='Enter your password']";
	}
	
	public String getLoginButttonXpath()
	{
		return "//button[text()='Login']";
	}
	
	
	public String getSettingbuttonXapth()
	{
		return "//div[@class='nI-gNb-drawer__bars']";
	}
	
	public String getViewProfileLinkXpath()
	{
		return "//a[text()='View & Update Profile']";
	}
	
	public String getFileUploadXpath()
	{
		return "//span[text()='Upload resume']";
	}
	
	public String getchatBoxCloseButtonXapth()
	{
		return "//div[@class='crossIcon chatBot chatBot-ic-cross']";
	}
	public String getUpdateResume()
	{
		return "//input[@value='Update resume']";
	}
	
	public String getProfileUpdatedStatusXpath()
	{
		return "//span[@class='typ-14Medium mod-date-val']";
	}
	
	
}
