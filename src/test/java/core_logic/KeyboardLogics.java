package core_logic;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardLogics {

	static WebDriver driver;

	public KeyboardLogics() {
		driver = Drivers.driver;
	}
	
	public static void selectInFocusedText() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys("a").build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}
	
	public static void copyTextFromClipboard() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys("c").build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}
	
	public static void pasteTextFromClipboard() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys("v").build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}

	public static void pasteTextToClipboard(String text) {
		String myString = text;
		StringSelection stringSelection = new StringSelection(myString);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(stringSelection, null);
	}
	
	public static void undoTextFromClipboard() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys("z").build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}
	
	public static void redoTextFromClipboard() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys("y").build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}
	
	public static void enterKeys(String key) {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		action.sendKeys(key).build().perform();
		action.keyUp(Keys.CONTROL).build().perform();
	}
	
	public static void hitBackSpace() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.BACK_SPACE).build();
	}
	
	public static void escape() {
		Actions action = new Actions(driver);
		action.sendKeys(Keys.ESCAPE).build().perform();
	}
}
