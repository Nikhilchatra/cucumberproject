package data_Providers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private final String propertiesFilepath = "config//configurations.properties";
	
	private Properties properties;
	
	
	
	public ConfigReader() {
		BufferedReader bufferedReader;
		
		try {
			bufferedReader = new BufferedReader(new FileReader(propertiesFilepath));
			
			properties =new Properties();
			
			try {
				properties.load(bufferedReader);
				bufferedReader.close();
			}catch(IOException e)
			{
				e.printStackTrace();
			}
		}catch(FileNotFoundException exception)
		{
			exception.printStackTrace();
			throw new RuntimeException("Configuration.Properties not found at"+propertiesFilepath);
		}
	}
	
	public String getNaukiriURL()
	{
		String url = properties.getProperty("URL");
		if(url != null)
		{
			return url;
		}else
		{
			throw new RuntimeException("URL not found at"+propertiesFilepath); 
		}
	}
	
	
	
	public String getBrowser()
	{
		String browser = properties.getProperty("browser");
		if(browser != null)
		{
			return browser;
		}else
		{
			throw new RuntimeException("browser not found at"+propertiesFilepath); 
		}
	}
	
	
	
	
	public String getUserName()
	{
		String url = properties.getProperty("userName");
		if(url != null)
		{
			return url;
		}else
		{
			throw new RuntimeException("userName not found at"+propertiesFilepath); 
		}
	}
	
	
	
	public String getPassword()
	{
		String url = properties.getProperty("Password");
		if(url != null)
		{
			return url;
		}else
		{
			throw new RuntimeException("Password not found at"+propertiesFilepath); 
		}
	}
	
	
	public String getFilepath()
	{
		String url = properties.getProperty("ResumePath");
		if(url != null)
		{
			return url;
		}else
		{
			throw new RuntimeException("ResumePath not found at"+propertiesFilepath); 
		}
	}
	
	public String getAdoIntegrationApiEndPoint() {
		String getAdoIntegrationApiEndPoint = properties.getProperty("AdoIntegrationAPIEndPoint");
		if(getAdoIntegrationApiEndPoint != null) return getAdoIntegrationApiEndPoint;
		else throw new RuntimeException("getAdoIntegrationApiEndPoint not specified in the Configuration.properties file.");
	}
	
	
	public String getBaseUrl() {
		String getBaseUrl = properties.getProperty("BaseUrl");
		if(getBaseUrl != null) return getBaseUrl;
		else throw new RuntimeException("getBaseUrl not specified in the Configuration.properties file.");
	}
	

}
