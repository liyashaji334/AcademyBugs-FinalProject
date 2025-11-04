package academybugs.com;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class ParentClass {
 WebDriver driver;
 @Parameters("browser")
 
 @BeforeClass
 public void setUpBrowser(String browser)
 {
	 if (browser.equalsIgnoreCase("chrome")) {
         driver = new ChromeDriver();
     } else if (browser.equalsIgnoreCase("edge")) {
    	 System.setProperty("webdriver.edge.driver","C:\\Users\\hp\\Downloads\\edgedriver_win64\\msedgedriver.exe");
         driver = new EdgeDriver();
     }  else {
         throw new IllegalArgumentException("Browser not supported");
     }
	 driver.manage().window().maximize();
	 driver.get("https://academybugs.com/find-bugs/");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 System.out.println("Browser launched successfully");
	 String title=driver.getTitle();
	 System.out.println("Welcome to "+title);
 }
 
 @AfterClass
 public void quitBrowser()
 {
	 driver.quit();
	 System.out.println("Browser closed successfully");
 }
 
}
