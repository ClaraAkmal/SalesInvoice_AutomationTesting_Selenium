import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected static WebDriver driver;
    @BeforeSuite
    public void setup(){

        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://pharma-copilot-old-staging.azurewebsites.net/auth/login");
    }
//    @AfterSuite
//    public void teardown(){
//        if(driver!= null){
//            driver.quit();
//        }
//    }
}
