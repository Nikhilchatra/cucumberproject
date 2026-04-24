package core_logic;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitLogic {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	
	public WaitLogic() {
		driver = Drivers.driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	public static void waitForSeconds(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static WebElement poolForElementClickable(String xPath,int everyNseconds, int tillSeconds) {
		int i=0;
		WebElement element=null;
		while(i<tillSeconds) {
			if(ComponentOperations.isXpathElementAvailable(xPath)) {				
				element = driver.findElement(By.xpath(xPath));
				break;
			}
			else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
		return element;
	}
	
	public static WebElement poolForElement(String xPath,int everyNseconds, int tillSeconds) {
		int i=0;
		WebElement element=null;
		while(i<tillSeconds) {
			if(ComponentOperations.isXpathElementAvailable(xPath)) {				
				element = driver.findElement(By.xpath(xPath));
				break;
			}
			else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
		return element;
	}
	
	public static boolean poolForElementBoolean(String xPath,int everyNseconds, int tillSeconds) {
		int i=0;
		boolean element=false;
		while(i<tillSeconds) {
			if(ComponentOperations.isXpathElementAvailable(xPath)) {				
				element = true;
				break;
			}
			else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
		return element;
	}
	
	public static void waitForComponentHide(String xPath,int everyNseconds, int tillSeconds) {
		int i=0;
		while(i<tillSeconds) {
			if(!ComponentOperations.isXpathElementAvailable(xPath)) {				
				break;
			}
			else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
	}
	
	public static String getAlertTextByPooling(String xPath) {	
		WebElement we = poolForElement(xPath,2,10);
		if(we != null)
		{
			return poolForElement(xPath,2,10).getAttribute("innerText");
		}
		else
			return "";
	}
	
	public static void waitUntilElementClickable(String xPath) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xPath)));
	}

	public static void waitUntilElementVisible(String xPath) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xPath)));
	}
	
	public static void waitUntilElementNotVisible(String xPath) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xPath)));
	}
	
	public static void waitWithPoolForElement(String xPath) {
		poolForElement(xPath, Constants.Wait.ALERT_POOL_TIME, Constants.Wait.ALERT_MAX_WAIT_TIME);
	}
	
	public static void waitTillLoaderClosed() {
		int i=0;
		int everyNseconds = Constants.Wait.ALERT_POOL_TIME;
		waitForSeconds(everyNseconds);
		while(i<Constants.Wait.PAGE_STATIC_NAVIGATE_VERY_HIGH) {
			if(!ComponentOperations.isXpathElementAvailable("//div[contains(@class,'loading-text')]")) {				
				break;
			}
			else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
	}

	public static boolean isFileExists(String filePath) {
		File tempFile = new File(filePath);
		System.out.println(filePath+" exists?: "+tempFile.exists());
		return tempFile.exists(); 
	}
}