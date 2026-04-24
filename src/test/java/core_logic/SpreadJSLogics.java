package core_logic;

	import java.awt.AWTException;
	import java.awt.Robot;
	import java.awt.Toolkit;
	import java.awt.datatransfer.Clipboard;
	import java.awt.datatransfer.DataFlavor;
	import java.awt.datatransfer.StringSelection;
	import java.awt.datatransfer.Transferable;
	import java.awt.datatransfer.UnsupportedFlavorException;
	import java.awt.event.InputEvent;
	import java.awt.event.MouseAdapter;
	import java.io.IOException;
	import java.io.Reader;
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Action;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;



	public class SpreadJSLogics extends MouseAdapter {
		public static String SpreadJSXpath;
		private int rowOffset = 0;
		private int columnOffset = 1;
		private String delimiter = ":";
		private String[] sheets = new String[] { "JPM", "Scope Version", "Defaulted Obligors", "Quarterly Working",
				"Rating Matrix", "All TimePeriod Data" };
		static WebDriver driver;
		
		public SpreadJSLogics() {
			driver = Drivers.driver;
		}
		
		public void navigateToSheet(String sheetToModify, WebDriver driver) {
			Actions action = new Actions(driver);
			int i = 0;
			System.out.println("sheets" + sheets.length);
			while (i < sheets.length) {
				// System.out.println("sheets --> " + sheets[i]);
				if (!sheetToModify.equals(sheets[i])) {
					action.keyDown(Keys.CONTROL).sendKeys(Keys.PAGE_DOWN).build().perform();
					action.keyUp(Keys.CONTROL).build().perform();
				} else {
					break;
				}
				i++;
			}
		}

		public void spreadJSX(String SpreadJSXpath1) {
			SpreadJSXpath = SpreadJSXpath1;
			System.out.println("SpreadJSXpath" + SpreadJSXpath);
		}

		public void navigateAndEnterValueInCell(String rowColumnValue, WebDriver driver, String text) {
			navigateToCell(driver, rowColumnValue);
			enterTextInCell(text, driver);
		}

		public void navigateAndEnterValueInCell(String rowColumnValue, WebDriver driver) {
			navigateToCell(driver, rowColumnValue);
			pasteTextFromClipboardInCell(driver);
		}

		public void pasteTextFromClipboardInCell(WebDriver driver) {
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).build().perform();
			action.sendKeys("v").build().perform();
			action.keyUp(Keys.CONTROL).build().perform();
		}

		public void pasteTextFromClipboardInAllCells(WebDriver driver) {
			copyCellTextToClipBoard(driver);
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).build().perform();
			action.keyDown(Keys.SHIFT).build().perform();
			action.sendKeys("v").build().perform();
			action.keyUp(Keys.CONTROL).build().perform();
			action.keyUp(Keys.SHIFT).build().perform();
		}

		public String navigateAndGetCellValue(String rowColumnValue, WebDriver driver) {
			navigateToCell(driver, rowColumnValue);
			copyCellTextToClipBoard(driver);
			return getValueFromClipboard();

		}

		public void navigateAndGetCellValueFindDelta(String colName, WebDriver driver) {
			Actions action = new Actions(driver);
			navigateToCellFindDelta(driver);
			copyCellTextToClipBoard(driver);
			String colValue = getValueFromClipboard();

			while (!colValue.trim().equals((colName).trim())) {
				// AutomationLogger.logInfo("column name not matched");
				action.sendKeys(Keys.TAB).build().perform();
				copyCellTextToClipBoard(driver);
				colValue = getValueFromClipboard();
			}
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			copyCellTextToClipBoard(driver);
			String value1 = getValueFromClipboard();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			copyCellTextToClipBoard(driver);
			String value2 = getValueFromClipboard();
			AutomationLogger.logInfo(value2);
			AutomationLogger.logInfo(value2);
			if (value1.trim().equals("0") && value2.trim().equals("0")) {
				AutomationLogger.logInfo("verified NA and blank");
			} else if (value1.trim().contains("-") && value2.trim().contains("-")) {
				AutomationLogger.logInfo("negative value verified");
			}

			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			action.sendKeys(Keys.EQUALS).build().perform();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();

		}

		public void navigateToCellFindDelta(WebDriver driver) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			WebElement canvasSheet = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//canvas[@id='spreadSheetvp_vp']")));
			canvasSheet.click(); // id="spreadSheet1vp_vp"
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
			action.keyUp(Keys.CONTROL).build().perform();
			action.sendKeys(Keys.ARROW_UP).build().perform();
		}

		public void navigateAndSelectCellValueFindDelta(String colName, WebDriver driver) {
			Actions action = new Actions(driver);
			navigateToCellFindDelta(driver);
			copyCellTextToClipBoard(driver);
			String colValue = getValueFromClipboard();

			while (!colValue.trim().equals((colName).trim())) {
				// AutomationLogger.logInfo("column name not matched");
				action.sendKeys(Keys.TAB).build().perform();
				copyCellTextToClipBoard(driver);
				colValue = getValueFromClipboard();
			}
			action.sendKeys(Keys.ENTER).build().perform();
			action.sendKeys(Keys.EQUALS).build().perform();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			// action.sendKeys(Keys.ARROW_DOWN).build().perform();
//			action.sendKeys(Keys.ARROW_DOWN).build().perform();
//			copyCellTextToClipBoard(driver);
//			String value1 = getValueFromClipboard();	
//			AutomationLogger.logInfo(value1);
		}

		public void copyCellTextToClipBoard(WebDriver driver) {
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).build().perform();
			action.sendKeys("c").build().perform();
			action.keyUp(Keys.CONTROL).build().perform();
		}

		public String getValueFromClipboard() {
			String result = "";
			Toolkit toolkit = Toolkit.getDefaultToolkit();
			Clipboard clipboard = toolkit.getSystemClipboard();
			// Transferable t = clipboard.getContents(null);
			Transferable t2 = clipboard.getContents(result);
			try {
				result = (String) t2.getTransferData(DataFlavor.stringFlavor);
			} catch (UnsupportedFlavorException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return result;
		}

		public void navigateToCell(WebDriver driver, String rowColumnValue) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			// WebElement canvasSheet =
			// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//canvas[@id='viewFileDatavp_vp']")));
			WebElement canvasSheet = wait

					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//canvas[@id='spreadSheetvp_vp']")));
			//// canvas[@id='spreadSheetvp_vp']"))); id="spreadSheet1vp_vp"

			canvasSheet.click();
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
			action.keyUp(Keys.CONTROL).build().perform();

			int row = getRow(rowColumnValue);
			int column = getColumn(rowColumnValue);

			row -= rowOffset;
			column -= columnOffset;

			for (int i = 1; i < row; i++) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ENTER).build().perform();
			}

			if (column == 0) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ARROW_LEFT).build().perform();
			}

			for (int j = 1; j < column; j++) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.TAB).build().perform();
			}
		}

		public void navigateToCellPMReconcilation(WebDriver driver, String rowColumnValue) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebElement canvasSheet = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(SpreadJSXpath)));// "//canvas[@id='spreadSheet1vp_vp']")));
			//// canvas[@id='spreadSheetvp_vp']"))); id="spreadSheet1vp_vp"
			canvasSheet.click();
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
			action.keyUp(Keys.CONTROL).build().perform();

			int row = getRow(rowColumnValue);
			int column = getColumn(rowColumnValue);

			row -= rowOffset;
			column -= columnOffset;

			for (int i = 1; i < row; i++) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ENTER).build().perform();
			}

			if (column == 0) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ARROW_LEFT).build().perform();
			}

			for (int j = 1; j < column; j++) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.TAB).build().perform();
			}
		}

		/*
		 * public void navigateToCellPMReconcilation(WebDriver driver, String
		 * rowColumnValue) {
		 * 
		 * WebDriverWait wait = new WebDriverWait(driver, 10); WebElement canvasSheet =
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * SpreadJSXpath)));// "//canvas[@id='spreadSheet1vp_vp']"))); ////
		 * canvas[@id='spreadSheetvp_vp']"))); id="spreadSheet1vp_vp"
		 * canvasSheet.click(); Actions action = new Actions(driver);
		 * action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
		 * action.keyUp(Keys.CONTROL).build().perform();
		 * 
		 * int row = getRow(rowColumnValue); int column = getColumn(rowColumnValue);
		 * 
		 * row -= rowOffset; column -= columnOffset;
		 * 
		 * for (int i = 1; i < row; i++) { // RunTest.waitForSeconds(1);
		 * action.sendKeys(Keys.ENTER).build().perform(); }
		 * 
		 * if (column == 0) { // RunTest.waitForSeconds(1);
		 * action.sendKeys(Keys.ARROW_LEFT).build().perform(); }
		 * 
		 * for (int j = 1; j < column; j++) { // RunTest.waitForSeconds(1);
		 * action.sendKeys(Keys.TAB).build().perform(); }
		 * 
		 * }
		 */

		public void navigateToColumnCellAGP(WebDriver driver, String rowColumnValue) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			// WebElement canvasSheet =
			// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//canvas[@id='viewFileDatavp_vp']")));
			WebElement canvasSheet = wait

					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(SpreadJSXpath)));
			canvasSheet.click();
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
			action.keyUp(Keys.CONTROL).build().perform();

			int row = getRow(rowColumnValue);
			int column = getColumn(rowColumnValue);
			System.out.println("row = " + row + " column = " + column);

			// row -= rowOffset;
			// column -= columnOffset ;
			// System.out.println("row = "+row+" column = " +column);

			for (int i = 1; i < row; i++) {
				// RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ENTER).build().perform();
			}

			if (column == 0) {
				// RunTest.waitForSeconds(1);
				action.sendKeys(Keys.ARROW_LEFT).build().perform();
			}

			for (int j = 1; j < column; j++) {
				// RunTest.waitForSeconds(1);
				action.sendKeys(Keys.TAB).build().perform();
			}
		}

		public void NavigateToColumnCellClientDataModel(WebDriver driver, String rowColumnValue) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebElement canvasSheet = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//canvas[@id='spreadSheetvp_vp']")));
			canvasSheet.click();
			Actions action = new Actions(driver);
			action.keyDown(Keys.CONTROL).sendKeys(Keys.HOME).build().perform();
			action.keyUp(Keys.CONTROL).build().perform();

			int row = getRow(rowColumnValue);
			int column = getColumn(rowColumnValue);
			System.out.println("row = " + row + " column = " + column);

			for (int i = 1; i < row; i++) {
				action.sendKeys(Keys.ENTER).build().perform();
			}

			if (column == 0) {
				action.sendKeys(Keys.ARROW_LEFT).build().perform();
			}

			for (int j = 1; j < column; j++) {
//				RunTest.waitForSeconds(1);
				action.sendKeys(Keys.TAB).build().perform();
			}
		}

		public void enterTextInCell(String text, WebDriver driver) {
			Actions action = new Actions(driver);
			action.doubleClick();
			action.doubleClick().sendKeys(text).build().perform();
			System.out.println(" text = " + text);
			action.sendKeys(Keys.ENTER).build().perform();
		}

		public void enterClickCell(WebDriver driver) {
			Actions action = new Actions(driver);
			action.sendKeys(Keys.ENTER).build().perform();
			action.sendKeys(Keys.NUMPAD2).build().perform();
			action.doubleClick().click().build().perform();
		}

		public void enterTabCell(WebDriver driver) {
			Actions action = new Actions(driver);
			action.sendKeys(Keys.TAB).build().perform();
		}

		public void enterTextInCellAGP(WebDriver driver, String text) {

			Actions action = new Actions(driver);
			action.doubleClick();// extra
			action.doubleClick().sendKeys(text).build().perform();
			System.out.println(" text = " + text);
			action.sendKeys(Keys.ENTER).build().perform();
		}

		public void rightClickOnCell(WebDriver driver) {
			Actions action = new Actions(driver);
			WebElement canvas = driver.findElement(By.id("viewFileDatavp_vp"));
			Action clickOnCanvas = action.click(canvas).build();
			clickOnCanvas.perform();

			// action.contextClick().perform();
			ComponentOperations.waitForSeconds(2);

		}

		public void rightClick(WebDriver driver) {
			Actions action = new Actions(driver);
			action.contextClick().perform();
			ComponentOperations.waitForSeconds(2);
			Robot robot;
			try {
				robot = new Robot();
				/*
				 * robot.mousePress(InputEvent.BUTTON1_MASK); RunTest.waitForSeconds(2);
				 * robot.mouseRelease(InputEvent.BUTTON1_MASK);
				 */
				ComponentOperations.waitForSeconds(2);
				/*
				 * RightClick rightclick=new RightClick(); rightclick.mouseClicked(MouseEvent
				 * evt);
				 */
				robot.mousePress(InputEvent.BUTTON3_DOWN_MASK);
				ComponentOperations.waitForSeconds(2);
				robot.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
				ComponentOperations.waitForSeconds(2);

			} catch (AWTException e) {
				e.printStackTrace();
			}
			ComponentOperations.waitForSeconds(2);
		}

		public void rightClick(WebDriver driver, String rowColumnNum) {
//			Actions action = new Actions(driver);
			navigateToCell(driver, rowColumnNum);
			ComponentOperations.waitForSeconds(2);
			Robot robot;
			try {
				robot = new Robot();
				/*
				 * robot.mousePress(InputEvent.BUTTON1_MASK); RunTest.waitForSeconds(2);
				 * robot.mouseRelease(InputEvent.BUTTON1_MASK);
				 */
				ComponentOperations.waitForSeconds(2);
				robot.mousePress(InputEvent.BUTTON3_DOWN_MASK);
				ComponentOperations.waitForSeconds(2);
				robot.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
				ComponentOperations.waitForSeconds(2);

			} catch (AWTException e) {
				e.printStackTrace();
			}
			ComponentOperations.waitForSeconds(10);
		}

		public int titleToNumber(String s) {
			int result = 0;
			for (int i = 0; i < s.length(); i++) {
				result *= 26;
				result += s.charAt(i) - 'A' + 1;
			}
			return result;
		}

		public int getColumn(String rowColumn) {
			String[] strings = rowColumn.split(delimiter);
			return titleToNumber(strings[0]);
		}

		public int getRow(String rowColumn) {
			String[] strings = rowColumn.split(delimiter);
			// return Integer.parseInt(strings[1]);
			return Integer.parseInt(strings[0]);
		}

		public void pasteTextToClipboard(String text) {
			String myString = text;
			StringSelection stringSelection = new StringSelection(myString);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(stringSelection, null);
		}

		public String extractText(Transferable t, DataFlavor flavor) throws IOException, UnsupportedFlavorException {
			Reader reader = flavor.getReaderForText(t);
			if (null == reader)
				return null;
			StringBuffer res = new StringBuffer();
			char[] buffer = new char[4 * 1024];
			int len;
			while ((len = reader.read(buffer)) > 0) {
				res.append(buffer, 0, len);
			}

			return res.toString();
		}

		public String navigateAndGetAllCellsValue(WebDriver driver) throws InterruptedException {
			copyAllCellsTextToClipBoard(driver);
			return getValueFromClipboard();
		}

		public void copyAllCellsTextToClipBoard(WebDriver driver) throws InterruptedException {
			Thread.sleep(10000);
			Actions action = new Actions(driver);
			WebElement canvasSheetTest = driver.findElement(By.xpath("//canvas[@id='spreadSheet1vp_vp']"));
			action.moveToElement(canvasSheetTest).click().build().perform();
			action.keyDown(Keys.CONTROL).build().perform();
			action.sendKeys("a").build().perform();
			action.keyDown(Keys.CONTROL).build().perform();
			action.sendKeys("c").build().perform();
			action.keyUp(Keys.CONTROL).build().perform();
		}

		public String ExcelColumnTitle(int columnNumber) {
			// To store result (Excel column name)
			StringBuilder columnName = new StringBuilder();

			while (columnNumber > 0) {
				// Find remainder
				int rem = columnNumber % 26;

				// If remainder is 0, then a
				// 'Z' must be there in output
				if (rem == 0) {
					columnName.append("Z");
					columnNumber = (columnNumber / 26) - 1;
				} else // If remainder is non-zero
				{
					columnName.append((char) ((rem - 1) + 'A'));
					columnNumber = columnNumber / 26;
				}
			}
			// Reverse the string and print result
			String columnTitle = columnName.reverse().toString();
			return columnTitle;
		}

		public String getColumnTitle(String rowNumber, int colStrtVal, int colEndVal, String actualTimePeriod,
				WebDriver driver)

		{
			String rowColumnVal = null;
			for (int i = colStrtVal; i <= colEndVal; i++) {
				String colTitle = ExcelColumnTitle(i);
				String timeperiod = navigateAndGetCellValue(rowNumber + ":" + colTitle, driver);

				// String actTimeperiod = null;
				/*
				 * if (timeperiod.equals(actTimeperiod)) { rowColumnVal = rowNumber + ":" +
				 * colTitle;
				 * 
				 * break; }
				 */
				if (actualTimePeriod.isEmpty()) {
					rowColumnVal = rowNumber + ":" + colTitle;
				} else {
					if (timeperiod.equals(actualTimePeriod)) {
						rowColumnVal = rowNumber + ":" + colTitle;

						break;
					}
				}
			}

			return rowColumnVal;
		}

		public String getRowNumber(String rowNumber, int rowStrtVal, int rowEndVal, String colTitle, String actualRegion,
				String actualProduct, WebDriver driver) {
			String rowColumnVal = null;
			for (int i = rowStrtVal; i <= rowEndVal; i++) {
				String timeperiod = navigateAndGetCellValue(rowNumber + ":" + colTitle, driver);
				String actTimeperiod = null;
				if (timeperiod.equals(actTimeperiod)) {
					rowColumnVal = rowNumber + ":" + colTitle;

					break;
				}
			}

			return rowColumnVal;
		}

		/*
		 * public void rightClickOnObligor() { try{
		 * //s.rightClick("C:/SeleniumAutomation/Imagessikuli/Rightclick.png");
		 * scr.rightClick("C:/sikuli/Rightclick.PNG"); } catch(Exception e) {
		 * e.printStackTrace(); } }
		 */
}
