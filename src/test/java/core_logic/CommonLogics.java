package core_logic;

import java.io.File;
import java.util.Random; 
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Random;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;

import static  io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
public class CommonLogics {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"; 

	static WebDriver driver;

	public CommonLogics() {
		driver = Drivers.driver;
	}

	public static String generateCodedStringFromDateTime(boolean time, boolean sec) {
		String result = "";
		Date date = new Date();
		LocalDateTime localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		result += breakNumberToDigits(localDate.getDayOfMonth());
		result += breakNumberToDigits(localDate.getMonthValue());
		result += breakNumberToDigits(localDate.getYear() % 100);
		if (time) {
			result += breakNumberToDigits(localDate.getHour());
			result += breakNumberToDigits(localDate.getMinute());
		}
		if (sec) {
			result += breakNumberToDigits(localDate.getSecond());
		}
		System.out.println(result);
		return result;
	}

	private static String breakNumberToDigits(int number) {
		String result = "";
		result += generateCodeFromNumber(number / 10);
		result += generateCodeFromNumber(number % 10);
		return result;
	}

	public static String generateCodeFromNumber(int number) {
		String result = "";
		switch (number) {
		case (0): {
			result = "ZE";
			break;
		}
		case (1): {
			result = "ON";
			break;
		}
		case (2): {
			result = "TW";
			break;
		}
		case (3): {
			result = "TH";
			break;
		}
		case (4): {
			result = "FO";
			break;
		}
		case (5): {
			result = "FI";
			break;
		}
		case (6): {
			result = "SI";
			break;
		}
		case (7): {
			result = "SE";
			break;
		}
		case (8): {
			result = "EI";
			break;
		}
		case (9): {
			result = "NI";
			break;
		}
		default:
			result = "";
		}
		return result;
	}
	
	public static String generateDateTimeStamp1() {
		Date date = new Date();  
		Timestamp ts=new Timestamp(date.getTime());  
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH-mm"); 
//		System.out.println(formatter.format(ts));
		String dateTimeStamp = formatter.format(ts);
		return dateTimeStamp;
	}

	public static String generateDateTimeStamp2() {
		Date date = new Date();  
		Timestamp ts=new Timestamp(date.getTime());  
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm"); 
		System.out.println(formatter.format(ts));
		String dateTimeStamp = formatter.format(ts);
		return dateTimeStamp;
	}

	public static String generateDateStamp1() {
		Date date = new Date();  
		Timestamp ts=new Timestamp(date.getTime());  
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy"); 
		System.out.println(formatter.format(ts));
		String dateTimeStamp = formatter.format(ts);
		return dateTimeStamp;
	}

	public static String generateDateStamp2() {
		Date date = new Date();  
		Timestamp ts=new Timestamp(date.getTime());  
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); 
		System.out.println(formatter.format(ts));
		String dateTimeStamp = formatter.format(ts);
		return dateTimeStamp;
	}


	public static boolean isListDescending(List<String> actualList) {
		List<String> list=new ArrayList<String>(actualList);
		actualList.removeIf(Objects::isNull);
		Collections.sort(actualList, Collections.reverseOrder());
		System.out.println(areListsSame(list,actualList));
		System.out.println(list);
		return areListsSame(list,actualList);
	}

	public static boolean isListAscending(List<String> actualList) {
		actualList.removeIf(Objects::isNull);
		List<String> list=new ArrayList<String>(actualList);
		Collections.sort(actualList);
		System.out.println(areListsSame(list,actualList));
		System.out.println(list);
		return areListsSame(list,actualList);
	}

	public static boolean areListsSame(List<String> actual, List<String> expected) {
		boolean result = true;
		if(actual.size()!=expected.size()) {
			return false;
		}
		for(int i=0;i<actual.size()-1;i++) {
			if(!actual.get(i).equals(expected.get(i)))
			{
				result=false;
				break;
			}
		}
		System.out.println(result);
		return result;
	}

	public static boolean StringFilterValidtionOnlist(List<String> firstNames, String filter, String value) {
		boolean result = true;
		value = value.toLowerCase();
		String v = value;
		if(filter.equals("Equals")) {
			result = firstNames.stream().anyMatch((a) -> a.toLowerCase().equals(v));
			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(!fn.equals(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		if(filter.equals("Not equals")) {
			result =! firstNames.stream().anyMatch((a) -> a.toLowerCase().equals(v));
			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(fn.equals(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		if(filter.equals("Starts with")) {
			result = firstNames.stream().anyMatch((a) -> a.toLowerCase().startsWith(v));
			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(!fn.startsWith(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		if(filter.equals("Ends with")) {
			result = firstNames.stream().anyMatch((a) -> a.toLowerCase().endsWith(v));
			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(!fn.endsWith(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		if(filter.equals("Contains")) {
			result = firstNames.stream().anyMatch((a) -> a.toLowerCase().contains(v));

			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(!fn.contains(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		if(filter.equals("Not contains")) {
			result =! firstNames.stream().anyMatch((a) -> a.toLowerCase().contains(v));

			//			for(String fn:firstNames) {
			//				fn=fn.toLowerCase();
			//				if(fn.contains(value)) {
			//					result=false;
			//					break;
			//				}
			//			}
		}
		System.out.println(result);
		return result;
	}

	public static boolean isDataInList(List<String> subList, List<String> baseList) {
		boolean result = true;
		for(String s:subList) {
			if(!baseList.contains(s)) {
				result = false;
				break;
			}
		}
		System.out.println(result);
		return result;
	}

	public static boolean validateJsonResponseEntries(Response response,Map<String, String> lookup) {
		JsonPath jsonPathEvaluator = response.jsonPath();
		Iterator<Map.Entry<String, String>> itr = lookup.entrySet().iterator();
		Boolean result = true;
		while(itr.hasNext())
		{
			Map.Entry<String, String> entry = itr.next();
			System.out.println(entry.getKey());
			System.out.println(entry.getValue());
			System.out.println(jsonPathEvaluator.get(entry.getKey()).toString());
			if(! jsonPathEvaluator.get(entry.getKey()).toString().equals(entry.getValue())) {
				result=false;
				break;
			};
		}
		return result;		
	}
	
	

	public static String getJSONValue(Response response,String field) {
		JsonPath jsonPathEvaluator = response.jsonPath();
		return jsonPathEvaluator.get(field).toString();
	}

	public static String getJSONValue(String data, String value) {
		JSONObject jObj;
		String id="";
		try {
			jObj = (JSONObject) new JSONParser().parse(data);
			id = (String)jObj.get(value);						

		} catch (ParseException e) {
			e.printStackTrace();
			return id;
		}
		return id;
	}

	public static boolean isFileExists(String filePath) {
		File tempFile = new File(filePath);
		System.out.println(filePath + " exists?: " + tempFile.exists());
		return tempFile.exists();
	}

	public boolean isFileExistsAsPPT(String partialFileName, String folderName) {
		File[] listFiles = new File(folderName).listFiles();
		for (int i = 0; i < listFiles.length; i++) {
			if (listFiles[i].isFile()) {
				String fileName = listFiles[i].getName();
				if (fileName.startsWith(partialFileName) && fileName.endsWith(".PPTX")) {
					System.out.println("found file" + " " + fileName);
					return true;
				}
			}
		}
		return false;
	}

	public boolean isFileExistsAsExcel(String partialFileName, String folderName) {
		File[] listFiles = new File(folderName).listFiles();
		for (int i = 0; i < listFiles.length; i++) {
			if (listFiles[i].isFile()) {
				String fileName = listFiles[i].getName();
				if (fileName.startsWith(partialFileName) && fileName.endsWith(".xlsx")) {
					System.out.println("found file" + " " + fileName);
					return true;
				}
			}
		}
		return false;
	}

	public static RequestSpecification instantiateRestAssuredUser() {
		RequestSpecification httpRequest = given();
		httpRequest.header("Content-Type", "application/json");
		
		try {
			httpRequest.header("Authorization", "Bearer "+ApiLogic.getTokenUser());
		} catch (ParseException | java.text.ParseException e) {
			e.printStackTrace();
		}
		return httpRequest;
	}
	public static RequestSpecification instantiateRestAssured() {
		
		
        RequestSpecification httpRequest = given();
        httpRequest.header("Content-Type", "application/json");

//        try {
//            httpRequest.header("Authorization", "Bearer "+ApiLogic.getToken());
//        } catch (ParseException | java.text.ParseException e) {
//            e.printStackTrace();
//        }
        return httpRequest;
    }
	
	
	
	

	public static boolean validateJsonResponseEntries(Response response,List<String> lookup) {
        //JsonPath jsonPathEvaluator = response.jsonPath();
        Boolean result = false;
        System.out.println(""+response.asString());
      if(response.time()<4000) {

            String responses =response.asString();
            if(lookup.size()<=1 && !lookup.contains("")) {
                for(int i =0;i<lookup.size();i++) {

                    if(responses.equals(lookup.get(i))) {
                        result = true;
                    }
                    else {
                        result  = false;
                        break;

                    }
                }
            }

       }

        return result;        
    }


	public static String generateRandomName(String prefix, String suffix) {
		String charecters = "abcdefghijklmnopqrstuvwxyz";
		String randomName= "";
		int length =5;
		Random random = new Random();
		StringBuilder sb = new StringBuilder(length);
		for (int i=0; i<length;i++) {
			sb.append(charecters.charAt(random.nextInt(charecters.length())));
		}
		randomName = prefix +sb+ suffix;
		return randomName;
	}
	  public static String generateRandomString(int length) { 
	        StringBuilder sb = new StringBuilder(length); 
	        for (int i = 0; i < length; i++) { 
	        	Random random = new Random();
				sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length()))); 
	        } 
	        return sb.toString(); 
	    }

	  
	  public static boolean validateJsonResponseEntrie(Response response, List<Map.Entry<String, String>> lookup) { 
		    JsonPath jsonPathEvaluator = response.jsonPath(); 
		    for (Map.Entry<String, String> entry : lookup) { 
		        System.out.println(entry.getKey()); 
		        System.out.println(entry.getValue()); 
		 
		        System.out.println(jsonPathEvaluator.get(entry.getKey()).toString()); 
		        if (!jsonPathEvaluator.get(entry.getKey()).toString().equals(entry.getValue())) { 
		            return false; 
		        } 
		    } 
		    return true; 
		} 

}



