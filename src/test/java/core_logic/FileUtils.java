package core_logic;

import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.WildcardFileFilter;

public class FileUtils {
	
	public static boolean patternMatcher(String pattern, String text) {
		System.out.println(Pattern.matches(pattern, text));
		return Pattern.matches(pattern, text);
	}
	
	public static boolean fileNameMatch(List<String> tokens, String fileName) {
		String tokenText = "";
		for(int i=0; i<tokens.size(); i++) {
			tokenText = tokenText.concat(tokens.get(i));
			if(i<tokens.size()-1) {
				tokenText = tokenText.concat("_");
			}
		}
		System.out.println(tokenText);
		return tokenText.equalsIgnoreCase(fileName);		
	}
	
	public static File getTheNewestFile(String filePath, String ext) {
	    File theNewestFile = null;
	    File dir = new File(filePath);
	    FileFilter fileFilter = new WildcardFileFilter("*." + ext);
	    File[] files = dir.listFiles(fileFilter);

	    if (files.length > 0) {
	        /** The newest file comes first **/
	        Arrays.sort(files, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
	        theNewestFile = files[0];
	      
	    }
	    System.out.println(theNewestFile);
	    return theNewestFile;
	}
	
	public static String getTheNewestFileName(String filePath, String ext) {
		String result = "";
		File theNewestFile = getTheNewestFile(filePath, ext);
		if(theNewestFile!=null) {
			result = theNewestFile.getName();
		}
		System.out.println(result);
		return result;
	}
	

}