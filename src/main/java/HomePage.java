import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    final By english=By.id("lang-switcher");
    final By AccountrecievableBtn= By.xpath("//a[contains(.,'Account Recievable')]");
    final By SaleInvoice=By.xpath("//div[@class='container']//div[@class='col-md-3 o_finance_apps'][2]//ul//a[contains(.,'Create New Invoice')]");

    public HomePage(WebDriver d){
        driver=d;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js= (JavascriptExecutor) driver;
    }
    public void EnglishBtn(){
        if (!driver.findElements(english).isEmpty()) {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(english));
            try {
                btn.click();
            } catch (Exception e) {
                js.executeScript("arguments[0].click();", btn);
            }

            // Confirm the switch by waiting for known English text to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(text(),'Account Recievable')]")));
        }
    }
    public void GoToSaleinvoice(){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(AccountrecievableBtn));
        js.executeScript("arguments[0].click();", element);
        WebElement createInvoiceBtn = wait.until(ExpectedConditions.elementToBeClickable(SaleInvoice));
        js.executeScript("arguments[0].click();", createInvoiceBtn);
    }
}
