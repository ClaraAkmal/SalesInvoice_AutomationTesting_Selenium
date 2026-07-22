
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    final By userName= By.xpath("//input[@id='userName']");
    final By password= By.id("password");
    final By btn= By.xpath("//button[@type='submit']");
    final By logo=By.xpath("//div[@class='o_main_header_main']//a[@class='dropdown-toggle o-no-caret nav-link']//span[@class='oe_topbar_name']");


    public LoginPage(WebDriver d){
        driver=d;
    }
    public void setUserName(String name){
        driver.findElement(userName).sendKeys(name);
    }
    public void setPassword(String pass){
        driver.findElement(password).sendKeys(pass);

    }
    public void clickLogin(){
        driver.findElement(btn).click();
    }
    public String getAppLogo(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
        return driver.findElement(logo).getText();
    }

}
