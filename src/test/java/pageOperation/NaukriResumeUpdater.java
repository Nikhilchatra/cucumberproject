package pageOperation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import core_logic.Drivers;
import data_Providers.ConfigReader;
import pageObjects.Naukiri_PageObjects;

import java.time.Duration;


public class NaukriResumeUpdater {
	
	ConfigReader configReader;
	
	Naukiri_PageObjects naukiri_PageObjects;
	 WebDriverWait wait;
	 Drivers drivers;
	public WebDriver driver;
	public NaukriResumeUpdater() {
		
		configReader = new ConfigReader();
		drivers = new Drivers();
		
		naukiri_PageObjects = new Naukiri_PageObjects();
		 wait = new WebDriverWait(Drivers.driver, Duration.ofSeconds(20));
		
	}
	
	

	

//	public boolean verifyNaukiriResumeUpdate() {
//	    Drivers.driver.manage().window().maximize();
//
//	    try {
//	        Drivers.driver.get(configReader.getNaukiriURL());
//	        DesiredCapabilities
//
//	        // Login steps
//	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getLoginLinkXpath()))).click();
//
//	        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath(naukiri_PageObjects.getUsernameXpath())
//	        ));
//	        username.sendKeys(configReader.getUserName());
//
//	        WebElement password = Drivers.driver.findElement(By.xpath(naukiri_PageObjects.getPasswordXpath()));
//	        password.sendKeys(configReader.getPassword());
//
//	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getLoginButttonXpath()))).click();
//
//	        Thread.sleep(3000); // post login pause
//
//	        // Close chatbox if visible
//	        if (isxpathAvaliable(naukiri_PageObjects.getchatBoxCloseButtonXapth())) {
//	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getchatBoxCloseButtonXapth()))).click();
//	        }
//
//	        // Navigate to profile
////	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getSettingbuttonXapth()))).click();
////	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getViewProfileLinkXpath()))).click();
//
//	        // Click upload resume button to trigger file chooser dialog
//	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(naukiri_PageObjects.getFileUploadXpath()))).click();
//
//	        Thread.sleep(2000); // wait for file chooser to appear
//
//	        // Path to your resume
//	        String filePath = System.getProperty("user.dir") + configReader.getFilepath();
//
//	        // Use Robot class to paste and press Enter
//	        uploadFileUsingRobot(filePath);
//
//	        // Wait for the upload status confirmation
//	        WebElement updateStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath(naukiri_PageObjects.getProfileUpdatedStatusXpath())
//	        ));
//
//	        String statusText = updateStatus.getText().trim();
//	        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
//
//	        if (statusText.contains("Today") || statusText.contains(today)) {
//	            System.out.println("✅ Resume successfully updated.");
//	            return true;
//	        } else {
//	            System.out.println("❌ Resume update failed or date mismatch. Found: " + statusText);
//	            return false;
//	        }
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        return false;
//	    }
//	}
//
//	private void uploadFileUsingRobot(String filePath) throws AWTException, InterruptedException {
//	    // Copy file path to clipboard
//	    StringSelection stringSelection = new StringSelection(filePath);
//	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
//
//	    Robot robot = new Robot();
//	    robot.setAutoDelay(1000);
//
//	    // Press Ctrl + V to paste
//	    robot.keyPress(KeyEvent.VK_CONTROL);
//	    robot.keyPress(KeyEvent.VK_V);
//	    robot.keyRelease(KeyEvent.VK_V);
//	    robot.keyRelease(KeyEvent.VK_CONTROL);
//
//	    Thread.sleep(1000); // Short pause
//
//	    // Press Enter to confirm upload
//	    robot.keyPress(KeyEvent.VK_ENTER);
//	    robot.keyRelease(KeyEvent.VK_ENTER);
//	}
//
//	
//	public static Boolean isxpathAvaliable(String xpath) {
//		return !(Drivers.driver.findElements(By.xpath(xpath)).isEmpty());
//	}

}
