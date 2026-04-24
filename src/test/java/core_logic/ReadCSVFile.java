package core_logic;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVWriter;

public class ReadCSVFile {

	private BufferedReader bufferedReader;

	public static void main(String[] args) throws Exception {
		ReadCSVFile readCSV = new ReadCSVFile();
		readCSV.ReadDataFromExcel("D:\\Automation\\CustomizedTaxo.csv");
		System.out.println("Completed");
	}

	public String ReadDataFromExcel(String csvFilePath) {
		String line = "";
		String result = "";
		String MainResult = "";
		try {
			bufferedReader = new BufferedReader((new FileReader(csvFilePath)));
			while ((line = bufferedReader.readLine()) != null) {
				result = line.replace(",", "\t");
				result = result.concat("\n");
				MainResult += result;
				System.out.println(MainResult);
			}
			return MainResult;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return MainResult;
	}

	public List<String> ReadDataFromCSVFile(String csvFilePath) {
		List<String> MainResult = new ArrayList<String>();
		String line = "";
		String result = "";		
		try {
			bufferedReader = new BufferedReader((new FileReader(csvFilePath)));
			while ((line = bufferedReader.readLine()) != null) {
				result = line;
				MainResult.add(result);
//				System.out.println(result);
			}
			return MainResult;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return MainResult;
	}

	public static List<String> getWriteFileData(List<String> fileData) {
		String actualData = "";
		List<String> result = new ArrayList<String>();
		for(String s:fileData) {
			s=s+actualData;
			result.add(s);
		}
		return result;
	}

	public static void WriteDataToCSVFile(String csvFilePath, List<String> data) {
		try 
		(PrintWriter pw = new PrintWriter(csvFilePath)){
			for(String d:data)
				//				 pw.write(d);
				//			pw.write("\n");
				pw.println(d);
			pw.flush();
			System.out.println("DATA"+data);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
