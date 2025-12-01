package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
//import utilities.DriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Hooks {

	

		    public static WebDriver driver;

		    @Before
		    public void setup() throws InterruptedException {
		        WebDriverManager.chromedriver().setup();
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://parabank.parasoft.com/parabank/index.htm");

		        driver.findElement(By.name("username")).sendKeys("alenready");
		        driver.findElement(By.name("password")).sendKeys("alen123456");
		        driver.findElement(By.cssSelector("input[value='Log In']")).click();
		    

		Thread.sleep(10);
		    }

		    @After
		    public void teardown() {
		        if(driver != null) {
		            driver.quit();
		        }
		    }
		}






