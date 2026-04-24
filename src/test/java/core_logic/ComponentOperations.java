package core_logic;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ComponentOperations {

	public static WebDriver driver;
	public static WebDriverWait wait;

	public ComponentOperations() {
		driver = Drivers.driver;
	}
	
	public static void clickXpathElement(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		driver.findElement(By.xpath(xPath)).click();
	}

	public static void clickIdElement(String id) {
		try {
			driver.findElement(By.id(id));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void clickElement(String xPath) {
		WebElement element = driver.findElement(By.xpath(xPath));
		Actions action = new Actions(driver);
		action.moveToElement(element).click().build().perform();		
	}

	protected WebElement getVisibleElement(List<WebElement> elements) {
//		WebDriverWait wait = new WebDriverWait(driver, 30);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement rE = null;
		int elementsSize = elements.size();
		for (int i = 0; i < elementsSize; i++) {
			System.out.println("test" + i);
			try {
				wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOf(elements.get(i))));
				break;
			} catch (Exception e) {
				// handle exception however you like
			}
		}
		for (WebElement element : elements) {
			if (element.isDisplayed()) {
				System.out.println("found and assigning to rE");
				rE = element;
				break;
			}
		}
		return rE;
	}
	public static void waitForSeconds(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void refreshUntilElementClickable(String xPath) {
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath(xPath))));
	}
	public static void ClickXpath(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		Actions actions = new Actions(driver);
		actions.click(driver.findElement(By.xpath(xPath))).perform();
	}

	public static void waitForStaleElementToBeLocated(String xPath) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xPath)));
	}

	public static void waitUntilElementPresenceLocated(String xPath) {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xPath)));
	}

	public static void waitUntilElementVisible(String xPath) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xPath)));
	}

	public static void waitUntilElementInvisible(String xPath) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xPath)));
	}

	public static void clearXpathElement(String xPath) {
		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.BACK_SPACE);
	}

	public static void clearXpathElementText(String xPath) {
		driver.findElement(By.xpath(xPath)).clear();
	}
	
	public static void doubleClickXpathElement(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		Actions actions = new Actions(driver);
		actions.doubleClick(driver.findElement(By.xpath(xPath))).perform();
	}

	public static void rightClick(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		Actions actions = new Actions(driver);
		actions.contextClick(driver.findElement(By.xpath(xPath))).perform();
	}
	
	public static Boolean isXpathElementAvailable(String xPath) {
		return !(driver.findElements(By.xpath(xPath)).isEmpty());
	}
	
	public static void waitForElementLoad(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
	}
	
	public static void waitUntilElementClickable(String xPath) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xPath)));
		}

	public static void insertXpathElementText(String xPath, String inputText) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
	}

	public static void selectAndInsertXpathElementText(String xPath, String inputText) {
		String select = Keys.chord(Keys.CONTROL, "a");
		driver.findElement(By.xpath(xPath)).sendKeys(select);
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
	}

	public static void insertXpathElementTextValue(String xPath, String inputText) {
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
	}

	public static void insertKeysXpathElementText(String xPath, Keys inputText) {
		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
	}
	
	public static void findSearchTextXpathElement(String xPath, String inputText) {
		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.ENTER);

		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.BACK_SPACE);
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.ENTER);
	}

	public static void findValueFromXpathElement(String xPath, String inputText) {

		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys(inputText);
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.ENTER);
	}

	public static Boolean isXpathElementDisplayed(String xPath) throws Exception {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		try {
			return driver.findElement(By.xpath(xPath)).isDisplayed();
		} catch (Exception e) {
			throw e;
		}
	}

	public static Boolean isXpathElementVisible(String xPath) throws Exception {
		try {
			return driver.findElement(By.xpath(xPath)).isDisplayed();
		} catch (Exception e) {
			throw e;
		}
	}

	public static Boolean isXpathElementVisiblity(String xPath) {
		return driver.findElement(By.xpath(xPath)).isDisplayed();
	}

	public static Boolean isXpathElementClickable(String xpath) {
		return driver.findElement(By.xpath(xpath)).isEnabled();
	}

	public static Boolean isXpathElementEnabled(String xpath) {
		return driver.findElement(By.xpath(xpath)).isEnabled();
	}

	public static boolean isElementSelected(String xpath) {
		return driver.findElement(By.xpath(xpath)).isSelected();
	}
	
	public static String getElementText(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		return driver.findElement(By.xpath(xPath)).getText();
	}

	public static String getInputValue(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		return driver.findElement(By.xpath(xPath)).getAttribute("value");
	}

	public static String getMaxValue(String xPath) {
		return driver.findElement(By.xpath(xPath)).getAttribute("max");
	}

	public static String getDisabled(String xPath) {
		return driver.findElement(By.xpath(xPath)).getAttribute("ng-reflect-is-disabled");
	}

	public static String getMaxLengthValue(String xPath) {
		return driver.findElement(By.xpath(xPath)).getAttribute("maxlength");
	}

	public static String getSelectedComponentClass(String xPath) {
		return driver.findElement(By.xpath(xPath)).getAttribute("class");
	}

	public static String getSelectedComponentCompId(String xPath) {
		return driver.findElement(By.xpath(xPath)).getAttribute("comp-id");
	}

	public static String getTextFromElement(String xPath) {
		return driver.findElement(By.xpath(xPath)).getText();
	}
	
	public static List<String> getMultipleElementText(String xPath) {
		List<String> elementText = new ArrayList<String>();
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		for (WebElement element : elements) {
			elementText.add(element.getText());
		}
		return elementText;
	}

	public static List<String> getSelectOptions(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<String> result = new ArrayList<String>();
		Select select = new Select(driver.findElement(By.xpath(xPath)));
		for (WebElement option : select.getOptions()) {
			result.add(option.getText());
		}
		return result;
	}

	public static List<String> getElementsText(String xPath) {
		List<String> elementTexts = new ArrayList<String>();
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		for (WebElement ele : elements) {
			elementTexts.add(ele.getText());
		}
		return elementTexts;
	}

	public static List<WebElement> getTextFromMultipleValues(String xPath) {
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		return elements;
	}

	public static List<WebElement> getListOfWebElements(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> listOfElements = driver.findElements(By.xpath(xPath));
		return listOfElements;
	}
	
	public static int getListOfWebElementsCount(String elementXpath) {
		List<WebElement> listOfElements = driver.findElements(By.xpath(elementXpath));
		return listOfElements.size();
	}

	public static void clickNthElement(String xPath, int position) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		elements.get(position).click();
	}

	public static void optionSelectByText(String xPath, String visibleText) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		Select select = new Select(driver.findElement(By.xpath(xPath)));
		select.selectByVisibleText(visibleText);
	}

	public static void optionSelectByIndex(String xPath, int index) {
		Select select = new Select(driver.findElement(By.xpath(xPath)));
		select.selectByIndex(index);
	}

	public static String optionSelectText(String xPath) {
		Select select = new Select(driver.findElement(By.xpath(xPath)));
		// Select select = new
		// Select(driver.findElement(By.xpath("//path_to_drop_down")));
		WebElement option = select.getFirstSelectedOption();
		return option.getText();
	}
	
	public static void enterMultipleElementText(String xPath, String commaSeperatedValues) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		List<String> values = Arrays.asList(commaSeperatedValues.split("\\s*,\\s*"));
		for (int i = 0; i < values.size(); i++) {
			elements.get(i).sendKeys(values.get(i));
		}
	}

	public static void scrollToViewElement(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		WebElement myelement = driver.findElement(By.xpath(xPath));
		JavascriptExecutor jse2 = (JavascriptExecutor) driver;
		jse2.executeScript("arguments[0].scrollIntoView()", myelement);
	}

	public static void scrollToPageTop() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,0)");
	}

	public static void scrollToPageBottom() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,4000)");
	}

	public static void scrollAndClickVisibleElement(String xPath) {
		WebElement myelement = driver.findElement(By.xpath(xPath));
		JavascriptExecutor jse2 = (JavascriptExecutor) driver;
		jse2.executeScript("arguments[0].click()", myelement);
	}

	public static void scrollUp() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-8000)");
	}

	public static void scrollDown() {
		driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL, Keys.END);
	}

	public static void scrollRight() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(8000,0)");
	}
	public static void hideElement(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
	  	WebElement element = driver.findElement(By.xpath(xPath));
		((JavascriptExecutor) driver).executeScript("arguments[0].style.visibility='hidden'", element);
	}

	public static void shiftFocusTo(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		WebElement element = driver.findElement(By.xpath(xPath));
		new Actions(driver).moveToElement(element).perform();
	}

	public static void moveSlider(String xPath) {
		Actions act = new Actions(driver);
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		WebElement pricebar = driver.findElement(By.xpath(xPath));
		act.dragAndDropBy(pricebar, 100, 0).build().perform();
	}

	public static void changeToTab(int tabNumber) {
		ArrayList<String> tabs2 = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(tabs2.get(tabNumber));
	}

	public static int numberOfTabs() {
		ArrayList<String> tabs2 = new ArrayList<String>(driver.getWindowHandles());
		return tabs2.size();
	}

	public static void closeTab() {
		driver.close();
	}

	public static void waitForComponentHide(String xPath) {
		WaitLogic.waitForComponentHide(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
	}
	
	public static boolean isComponentEnabled(String xPath) {
		WebElement component = driver.findElement(By.xpath(xPath));
		return component.isEnabled();
	}

	public static void insertTextNthElement(String xPath, int position, String inputText) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		elements.get(position).clear();
		elements.get(position).sendKeys(inputText);;
	}
	
	public static void closePopUP() {
		Actions action = new Actions(driver);
		action.sendKeys(Keys.ESCAPE).build().perform();
	}

	public static String getCurrentURL() {
		return driver.getCurrentUrl();
	}

	public static String alertText() {
		return driver.switchTo().alert().getText();
	}

	public static void alertAccept() {
		driver.switchTo().alert().accept();
	}

	public static void waitWithPoolForElement(String xPath) {
		poolForElement(xPath, Constants.Wait.ALERT_POOL_TIME, Constants.Wait.ALERT_MAX_WAIT_TIME);
	}

	public static WebElement poolForElement(String xPath, int everyNseconds, int tillSeconds) {
		int i = 0;
		WebElement element = null;
		waitForSeconds(everyNseconds);
		while (i < tillSeconds) {
			if (isXpathElementAvailable(xPath)) {
				element = driver.findElement(By.xpath(xPath));
				break;
			} else {
				i += everyNseconds;
				waitForSeconds(everyNseconds);
			}
		}
		return element;
	}

	public static void getDragElement(String FromElementXPath, String ToElementXPath) {

		WebElement fromElement = driver.findElement(By.xpath(FromElementXPath));
		WebElement toElement = driver.findElement(By.xpath(FromElementXPath));
		Actions builder = new Actions(driver);
		Action dragAndDrop = builder.clickAndHold(fromElement).moveToElement(toElement).release(toElement).build();
		dragAndDrop.perform();
	}

	public static void waitProgressBarLoading(String xPath) {
		Boolean status = ComponentOperations.isXpathElementVisiblity(xPath);
		while (status == true) {
			System.out.println("progress bar displaying...");
			ComponentOperations.waitForSeconds(3);
			status = ComponentOperations.isXpathElementVisiblity(xPath);
		}
	}
	
//	public static String getDownloadFilePath() {
//		return null;
//	}

    public static void refreshPage() {
	driver.navigate().refresh();
	}
    
    public static boolean waitUntilExcelFileToDownload(String folderLocation) {
        File directory = new File(folderLocation);
        boolean downloadinFilePresence = false;
        File[] filesList =null;
        LOOP:   
            while(true) {
                filesList =  directory.listFiles();
                for (File file : filesList) {
                    downloadinFilePresence = file.getName().contains(".xlsx");
                }
                if(downloadinFilePresence) {
                    for(;downloadinFilePresence;) {
                    continue LOOP;
                    }
                }else {
                    break;
                }
            }
		return downloadinFilePresence;	
	}
    
	public static boolean waitUntilPPTFileToDownload(String folderLocation)  {
        File directory = new File(folderLocation);
        boolean downloadinFilePresence = false;
        File[] filesList =null;
        LOOP:   
            while(true) {
                filesList =  directory.listFiles();
                for (File file : filesList) {
                    downloadinFilePresence = file.getName().contains(".pptx");
                }
                if(downloadinFilePresence) {
                    for(;downloadinFilePresence;) {
                    continue LOOP;
                    }
                }else {
                    break;
                }
            }
		return downloadinFilePresence;
	}
	
	public static void xssScripting(String xPath) {
		WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
		driver.findElement(By.xpath(xPath)).clear();
		driver.findElement(By.xpath(xPath)).sendKeys("<script>alert(‘XSS’)</script>");
	}
	public static void clickElementUsingJsexecutor(String Xpath) {
		WebElement element = driver.findElement(By.xpath(Xpath));
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].scrollIntoView(true);", element);    
		element.click();
	}
	public static void dragAnddrop(String Xpath1, String Xpath2) {
		WebElement SourceXpath = driver.findElement(By.xpath(Xpath1));
		WebElement DestinationXpath = driver.findElement(By.xpath(Xpath2));
		Actions action = new Actions(driver);
		action.clickAndHold(SourceXpath).build().perform();
		WaitLogic.waitForSeconds(3);
		action.clickAndHold().moveToElement(DestinationXpath).release(DestinationXpath).build().perform();

	}
	public static void pressTab() {
		Actions action = new Actions(driver);
		action.sendKeys(Keys.TAB).build().perform();
	}
	public static String uploadfile(String location) throws AWTException {
		StringSelection SS = new StringSelection(location);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		return "";

	}
	public static void pressEnter() {
		Actions action = new Actions(driver);
		action.sendKeys(Keys.ENTER).build().perform();
	}
	

	
public static String autosuggestfield(String xPath,String value) {
		
		List<WebElement> autoSuggestResults = driver.findElements(By.xpath(xPath));
		for (WebElement result : autoSuggestResults) {
		    System.out.println(result.getText());
		}
		

	    for(int i = 1 ;i< autoSuggestResults.size();i++)
	    {
	        System.out.println(autoSuggestResults.get(i).getText());

	        if(autoSuggestResults.get(i).getText().equals(value))
	        {
	        	autoSuggestResults.get(i).click();
	            break;


	        }
	}
		return value;
	
	}
  
    public static WebElement getWebElement(String xPath) {
    WaitLogic.poolForElementBoolean(xPath, 2, Constants.Wait.POOL_WAIT_TIME_MAX);
    WebElement element = driver.findElement(By.xpath(xPath));
    return element;                                                                                             
    }
	public static void sendKeysWithJScript(String xPath, String inputText) {
	    WebElement element = driver.findElement(By.xpath(xPath));
		((JavascriptExecutor)driver).executeScript("arguments[0].type='file'", element);
		element.sendKeys(inputText);
	}
	
	public static void uploadfile1(String xpath,String location) throws AWTException {
    	ComponentOperations.clickXpathElement(xpath);
    	WaitLogic.waitForSeconds(4);
        StringSelection SS = new StringSelection(location);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
 
        Robot rb = new Robot();
        rb.keyPress(KeyEvent.VK_CONTROL);
        rb.keyPress(KeyEvent.VK_V);
        rb.keyRelease(KeyEvent.VK_CONTROL);
        rb.keyRelease(KeyEvent.VK_V);
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
	}
//	 public static void EnterKey() throws AWTException, InterruptedException {
//		 Robot rb = new Robot();
//	        rb.keyPress(KeyEvent.VK_CONTROL);
//	        rb.keyPress(KeyEvent.VK_ENTER);
//	        rb.keyRelease(KeyEvent.VK_ENTER);
//		    Thread.sleep(2000);
//	 }
	public static void enterFileLocation(String location) throws AWTException, InterruptedException {
	WaitLogic.waitForSeconds(4);
    StringSelection SS = new StringSelection(location);
    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
    Robot rb = new Robot();
    rb.keyPress(KeyEvent.VK_CONTROL);
    rb.keyPress(KeyEvent.VK_ENTER);
    rb.keyRelease(KeyEvent.VK_ENTER);
    Thread.sleep(2000);
	}
	public static void MouseHover(String xPath) {
		WebElement  ele = driver.findElement(By.xpath(xPath));
		Actions actions = new Actions(driver);
		actions.moveToElement(ele).perform();
	}
	public static void MouseHoverNthElement(String xPath,int position) {
		List<WebElement> elements = driver.findElements(By.xpath(xPath));
		Actions actions = new Actions(driver);
		WebElement element=elements.get(position);
		actions.moveToElement(element).perform();
	}
	

	
	public static CharSequence[] copyPasteCharacter(String location) {
	   
	    StringSelection ss = new StringSelection(location);
	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
	 
	    CharSequence[] result = new CharSequence[]{location};
	    return result;
	}
	public static void DoubleCLick(String xPath) {
	Actions actions = new Actions(driver);
	WebElement elementLocator = driver.findElement(By.xpath(xPath));
	actions.doubleClick(elementLocator).perform();}

	public static void uploadfile2(String fileUploadButtonXpath, String fileName) throws AWTException {
		ComponentOperations.clickXpathElement(fileUploadButtonXpath);
    	WaitLogic.waitForSeconds(4);
        StringSelection SS = new StringSelection(fileName);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
 
        Robot rb = new Robot();
        rb.keyPress(KeyEvent.VK_CONTROL);
        rb.keyPress(KeyEvent.VK_V);
        rb.keyRelease(KeyEvent.VK_CONTROL);
        rb.keyRelease(KeyEvent.VK_V);
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
	}

	
	public void insertXpathElementTextValue1(String placeholderXpath, String value) {
	    WebElement element = driver.findElement(By.xpath(placeholderXpath));
	    
	    element.sendKeys(value);
	}

	
	 public void insertValuesIntoElements(String inputField, List<String> value2) {
	      
	        List<WebElement> elements = driver.findElements(By.xpath(inputField));
	 
	    
	        if (elements.size() != value2.size()) {
	            throw new IllegalStateException("The number of values does not match the number of elements.");
	        }
	 
	     
	        for (int i = 0; i < elements.size(); i++) {
	            WebElement element = elements.get(i);
	            String value = value2.get(i);
	            element.clear(); 
	            element.sendKeys(value); 
	        }
	    }
}

