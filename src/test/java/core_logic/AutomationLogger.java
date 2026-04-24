package core_logic;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class AutomationLogger {
	private static Logger logger ;
	
	public static void configureLogger() {
		try {
			LogManager logMngr= LogManager.getLogManager();
			logMngr.readConfiguration(new FileInputStream("config//AutomationLogging.properties"));
//			Date date = Calendar.getInstance().getTime();  
//            DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd");  
//            String strDate = dateFormat.format(date); 
//			FileHandler fh = new FileHandler("d:/log"+strDate+".log");  
//		    logger.addHandler(fh);
			logger = logMngr.getLogger(Logger.GLOBAL_LOGGER_NAME);			
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void logError(String message) {
		logger.log(Level.SEVERE,message);
	}
	
	public static void logInfo(String message) {
	//	logger.log(Level.INFO,message);
	}
	
	public static void logWarning(String message) {
		logger.log(Level.WARNING,message);
	}
	
	public static void logFine(String message) {
		logger.log(Level.FINE,message);
	}
}