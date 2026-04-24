package core_logic;


import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebDriver.Options;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;



import org.openqa.selenium.remote.DesiredCapabilities;
 

import io.github.bonigarcia.wdm.WebDriverManager;

public class Drivers {
 
 
    public static WebDriver driver;
    public static Options options;
//    String downloadFilepath = System.getProperty("user.dir")+ConfigReader.getDownloadPath();
	public static String filepath;
    
    public void instantiateDrivers(String browser) {
        AutomationLogger.configureLogger();
        if(browser.equalsIgnoreCase("chrome")) {
            initiateChromeDriver();
        }else if(browser.equalsIgnoreCase("firefox")) {
            initiateFirefoxDriver();
        }else if(browser.equalsIgnoreCase("edge")) {
            initiateEdgeDriver();
        }
        driver.manage().timeouts().pageLoadTimeout(300, TimeUnit.SECONDS);
        driver.manage().window().maximize();        
    }
 
    
    private void initiateChromeDriver() {
//   	 WebDriverManager.chromedriver().setup();


 
        ChromeOptions options = new ChromeOptions();
    //  options.addArguments("--headless");
 
        System.out.println(System.getProperty("os.name"));
 
        if (System.getProperty("os.name").toString().equals("Linux")) {
 
        	options.addArguments("--headless=new");
 
            options.addArguments("--disable-dev-shm-usage");
 
            options.addArguments("--no-sandbox");
         //   options.addArguments("--start-maximized"); 
            options.addArguments("--window-size=1920,1080");
            System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
 
        } else
        
 
//            System.setProperty("webdriver.chrome.driver",
//                    System.getProperty("user.dir") + "//Drivers/chromedriver.exe");
// 
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//      
// 
//        capabilities.setBrowserName("chrome");
// 
//        capabilities.getBrowserVersion();
// 
//      capabilities.setAcceptInsecureCerts(true);
 
        options.addArguments("--start-maximized", "--incognito");
      
//      options.addArguments("disable-infobars");
 
        options.addArguments("--remote-allow-origins=*");
 
    //    options.merge(capabilities);
 
        driver = new ChromeDriver(options);
      
        
        AutomationLogger.logError("Chrome Initiated.");
 
    }
    
    
    
    
    private void initiateFirefoxDriver() {      
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();   
        AutomationLogger.logError("FireFox Initiated.");
    }
    
    private void initiateEdgeDriver() {     
        WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();  
        AutomationLogger.logInfo("Edge exited.");
    }
    
    public void quitDriver() {
        AutomationLogger.logFine("Driver exited.");
        driver.quit();
    }
    
}