package core_logic;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;


public class ExcelFileLogic {
	
	
	public ExcelFileLogic() {
		// TODO Auto-generated constructor stub
	}
	
	public static List<String> getsheetRow(String readFile,int sheetIndex,int rowNum) {
		List<String> result = new ArrayList<String>();
		try {
			InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheetAt(sheetIndex);
			int rowCount = xSSFSheet.getLastRowNum() + 1;
			if(rowNum<rowCount) {
				result = getRowData(xSSFSheet,rowNum);
			}
			xSSFWorkbook.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println(result);
		return result;
	}

	public static int getsheetRowCount(String readFile,int sheetIndex) {
		int result = 0;
		try {
			InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheetAt(sheetIndex);
			result = xSSFSheet.getLastRowNum();	
			xSSFWorkbook.close();
		} catch(Exception e) {
			e.printStackTrace();
		}	
		System.out.println(result);
		return result;
	}

	public static List<String> getRowData(HSSFSheet xSSFSheet,int rowNum){
		List<String> result = new ArrayList<String>();
		HSSFRow xSSFRow=xSSFSheet.getRow(rowNum);
		for(int i=0;i<=xSSFRow.getLastCellNum();i++) {
			if(xSSFRow.getCell(i)==null) {
				result.add("");
				continue;
			}
			if (xSSFRow.getCell(i).getCellType() == CellType.STRING)
			{
				result.add(xSSFRow.getCell(i).getStringCellValue()+"");
			}
			else if(xSSFRow.getCell(i).getCellType() == CellType.NUMERIC)
			{
				result.add(xSSFRow.getCell(i).getNumericCellValue()+"");
			}
			else if(xSSFRow.getCell(i).getCellType() == CellType.BOOLEAN)
			{
				result.add(xSSFRow.getCell(i).getBooleanCellValue()+"");
			}
			else {
				result.add("");
			}
		}
		System.out.println(result);
		return result;
	}

	public static String getStringCellData(String readFile, int sheetIndex,int rowNum, int colNum){
		String result="";
		try {
			InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheetAt(sheetIndex);
			HSSFRow xSSFRow=xSSFSheet.getRow(rowNum);
			if(xSSFRow.getCell(colNum)==null) {
				result = "";
			}
			if (xSSFRow.getCell(colNum).getCellType() == CellType.STRING)
			{
				result = xSSFRow.getCell(colNum).getStringCellValue();
			}
			xSSFWorkbook.close();			
		} catch(Exception e) {
			e.printStackTrace();
		}	
		return result;
	}

	public static Boolean getBooleanCellData(String readFile, int sheetIndex,int rowNum, int colNum){
		boolean result = true;
		try {
			InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheetAt(sheetIndex);
			HSSFRow xSSFRow=xSSFSheet.getRow(rowNum);
			if(xSSFRow.getCell(colNum).getCellType() == CellType.BOOLEAN)
			{
				result = xSSFRow.getCell(colNum).getBooleanCellValue();
			}	
			xSSFWorkbook.close();			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return result;	
	}

	public static double getDoubleCellData(String readFile, int sheetIndex,int rowNum, int colNum){
		double result=0;
		try {
			InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheetAt(sheetIndex);
			HSSFRow xSSFRow=xSSFSheet.getRow(rowNum);
			if(xSSFRow.getCell(colNum).getCellType() == CellType.NUMERIC)
			{
				result = xSSFRow.getCell(colNum).getNumericCellValue();
			}
			xSSFWorkbook.close();			
		} catch(Exception e) {
			e.printStackTrace();
		}	
		return result;

	}
	
	public boolean setCellData(String readFile, String sheetName, int rowNum, int colNum, String value)
    {
	 HSSFRow xSSFRow=null;
	 HSSFCell cell =null;
        try
        {
        	InputStream inputStream = new FileInputStream(readFile);
			HSSFWorkbook xSSFWorkbook = new HSSFWorkbook(inputStream);
			HSSFSheet xSSFSheet = xSSFWorkbook.getSheet(sheetName);
			if(xSSFRow==null)
				xSSFRow = xSSFSheet.createRow(rowNum);

			cell = xSSFRow.getCell(colNum);
			if(cell == null)
				cell = xSSFRow.createCell(colNum);
            cell.setCellValue(value);
            FileOutputStream fileOutputStream = new FileOutputStream(readFile);
            xSSFWorkbook.write(fileOutputStream);
            fileOutputStream.close();
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return  false;
        }
        return true;
    }

	//	public boolean verifyHeadersInGeneratedFile(String readFile) throws IOException {
	//
	//		InputStream LDP_CEM_DataFile_ip = new FileInputStream(readFile);
	//		XSSFWorkbook defaulted_obligor_wb_ip = new XSSFWorkbook(LDP_CEM_DataFile_ip);
	//		String x1 = defaulted_obligor_wb_ip.getSheet("All Obligors").getRow(0).getCell(23).getStringCellValue();
	//		String y1 = defaulted_obligor_wb_ip.getSheet("All Obligors").getRow(0).getCell(24).getStringCellValue();
	//		String x2 = defaulted_obligor_wb_ip.getSheet("Defaulted Obligors").getRow(0).getCell(34).getStringCellValue();
	//		String y2 = defaulted_obligor_wb_ip.getSheet("Defaulted Obligors").getRow(0).getCell(35).getStringCellValue();
	//
	//		if (!(x1.equals("LDP Id") && x2.equals("LDP Id") && y1.equals("Created Date") && y2.equals("Created Date"))) {
	//			System.out.println("Invalid headers found in the downloaded report: ");
	//			System.out.println(x1 + "\n" + y1 + "\n" + x2 + "\n" + y2);
	//			return false;
	//		} else {
	//			return true;
	//		}
	//
	//	}
	//
	//	public boolean checkForUniqueAndNonEmptyValuesInColumn(String readFile, String sheetName, String columnNumber)
	//			throws IOException {
	//
	//		InputStream inputStream = new FileInputStream(readFile);
	//		XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(inputStream);
	//		XSSFSheet xSSFSheet = xSSFWorkbook.getSheet(sheetName);
	//		rowCount = xSSFSheet.getLastRowNum() + 1;
	//		arrayCellValues = new String[rowCount];
	//		intColumnNumber = Integer.parseInt(columnNumber);
	//
	//		for (int i = 0; i < rowCount; i++) {
	//			arrayCellValues[i] = xSSFSheet.getRow(i).getCell(intColumnNumber).getStringCellValue();
	//		}
	//
	//		for (int i = 0; i < arrayCellValues.length; i++) {
	//			if (arrayCellValues[i].equals("")) {
	//				return false;
	//			}
	//		}
	//
	//		if (areDistinct(arrayCellValues)) {
	//			if (LdpIdLength(readFile, sheetName, columnNumber)) {
	//				return true;
	//			}
	//			return false;
	//		} else
	//			return false;
	//
	//	}
	//
	//	public boolean checkForNonEmptyValuesInColumn(String readFile, String sheetName, String columnNumber)
	//			throws IOException {
	//
	//		InputStream RMU_LDP_DataFile_ip = new FileInputStream(readFile);
	//		XSSFWorkbook defaulted_obligor_wb_ip = new XSSFWorkbook(RMU_LDP_DataFile_ip);
	//		XSSFSheet defaulted_obligor_sheet_ip = defaulted_obligor_wb_ip.getSheet(sheetName);
	//		rowCount = defaulted_obligor_sheet_ip.getLastRowNum() + 1;
	//		arrayCellValues = new String[rowCount];
	//		intColumnNumber = Integer.parseInt(columnNumber);
	//
	//		for (int i = 0; i < rowCount; i++) {
	//			arrayCellValues[i] = defaulted_obligor_sheet_ip.getRow(i).getCell(intColumnNumber).getStringCellValue();
	//		}
	//
	//		for (int i = 0; i < arrayCellValues.length; i++) {
	//			if (arrayCellValues[i].equals("")) {
	//				return false;
	//			}
	//		}
	//
	//		return true;
	//	}
	//
	//	public boolean checkLdpIdLength(String[] arrayCellValues) {
	//		System.out.println(arrayCellValues.length);
	//		for (int i = 0; i < arrayCellValues.length; i++) {
	//			System.out.println(arrayCellValues[i] + ": " + "  --> ID Length" + arrayCellValues[i].length());
	//			if (arrayCellValues[i].length() != 36) {
	//				return false;
	//			}
	//		}
	//
	//		return true;
	//	}
	//
	//	public boolean LdpIdLength(String readFile, String sheetName, String ldpIdColumnNumber) throws IOException {
	//
	//		InputStream RMU_LDP_DataFile_ip = new FileInputStream(readFile);
	//		XSSFWorkbook defaulted_obligor_wb_ip = new XSSFWorkbook(RMU_LDP_DataFile_ip);
	//		XSSFSheet defaulted_obligor_sheet_ip = defaulted_obligor_wb_ip.getSheet(sheetName);
	//		rowCount = defaulted_obligor_sheet_ip.getLastRowNum() + 1;
	//		arrayCellValues = new String[rowCount];
	//		int ldpIdColNumber = Integer.parseInt(ldpIdColumnNumber);
	//		int idLength;
	//		for (int i = 1; i < rowCount; i++) {
	//			if (defaulted_obligor_sheet_ip.getRow(i).getCell(ldpIdColNumber) == null)
	//				return false;
	//			arrayCellValues[i] = defaulted_obligor_sheet_ip.getRow(i).getCell(ldpIdColNumber).getStringCellValue();
	//		}
	//
	//		for (int j = 1; j < rowCount; j++) {
	//			arrayCellValues[j] = defaulted_obligor_sheet_ip.getRow(j).getCell(ldpIdColNumber).getStringCellValue();
	//			idLength = defaulted_obligor_sheet_ip.getRow(j).getCell(ldpIdColNumber).getStringCellValue().trim()
	//					.length();
	//			System.out.println("id length: " + idLength);
	//			if (idLength == 36) {
	//				return true;
	//			} else
	//				return false;
	//		}
	//		return false;
	//
	//	}
	//
	//	public boolean isCreatedDateGenerated(String readFile, String sheetName) throws IOException {
	//
	//		InputStream RMU_LDP_DataFile_ip = new FileInputStream(readFile);
	//		XSSFWorkbook defaulted_obligor_wb_ip = new XSSFWorkbook(RMU_LDP_DataFile_ip);
	//		XSSFSheet defaulted_obligor_sheet_ip = defaulted_obligor_wb_ip.getSheet(sheetName);
	//		rowCount = defaulted_obligor_sheet_ip.getLastRowNum() + 1;
	//		arrayCellValues = new String[rowCount];
	//
	//		for (int i = 0; i < rowCount; i++) {
	//			if (defaulted_obligor_sheet_ip.getRow(i).getCell(35) == null)
	//				return false;
	//			arrayCellValues[i] = defaulted_obligor_sheet_ip.getRow(i).getCell(35).getStringCellValue();
	//		}
	//		return true;
	//
	//	}
	//
	//	private boolean areDistinct(String[] stringArray1) {
	//		Set<String> s = new HashSet<String>(Arrays.asList(stringArray1));
	//		return (s.size() == stringArray1.length);
	//	}
	//
	//	public boolean isFileDownloaded(String downloadPath, String fileName) {
	//		File dir = new File(downloadPath);
	//		File[] dirContents = dir.listFiles();
	//
	//		for (int i = 0; i < dirContents.length; i++) {
	//			if (dirContents[i].getName().equals(fileName)) {
	//				return true;
	//			}
	//		}
	//		return false;
	//	}


	public static int sheetCount(String readFile) throws IOException
	{

		InputStream cliendDataUploadFile = new FileInputStream(readFile);
		HSSFWorkbook clientWprkbook = new HSSFWorkbook(cliendDataUploadFile);
		System.out.println(clientWprkbook.getNumberOfSheets());
		return clientWprkbook.getNumberOfSheets();

	}

	public static String SheetName(String readFile, int sheetcount)  throws IOException
	{
		InputStream cliendDataUploadFile = new FileInputStream(readFile);
		HSSFWorkbook clientWprkbook= new HSSFWorkbook(cliendDataUploadFile);
		System.out.println(clientWprkbook.getSheetName(sheetcount));
		return clientWprkbook.getSheetName(sheetcount);
	}

	public static String ReadCustomDataFromExcel(String csvFilePath) {
		String line = "";
		String result = "";
		String MainResult = "";
		String SecondResult = "";
		try {
			BufferedReader br = new BufferedReader((new FileReader(csvFilePath)));

			String firstRow = "";
			firstRow = br.readLine();
			String[] ar = firstRow.split(",");
			String firstRootCellValue = ar[0];
			// System.out.println(firstRootCellValue);

			while ((line = br.readLine()) != null) {

				// result = line.replace(",", "\t");
				// result = line.concat("\n");
				result = line;
				MainResult += result;
				if (!result.contains(firstRootCellValue)) {
					SecondResult += result;
					SecondResult = SecondResult.concat(";");
					// System.out.println("result "+result);
				}
			}
			// System.out.println(SecondResult);

			return SecondResult;
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(SecondResult);
		return SecondResult;
	}
}




