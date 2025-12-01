package Utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class DriverManager {

	
	
	    private static WebDriver driver;

	    // Method to initialize the driver
	    public static WebDriver getDriver() {

	        if (driver == null) {     // only initialize once
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();
	        }

	        return driver;
	    }

	    // Method to close the browser
	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null; // reset for next test run
	        }
	    }
	}


	
	
}
