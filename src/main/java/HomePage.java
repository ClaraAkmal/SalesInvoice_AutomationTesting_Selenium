import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    final By english=By.xpath("//a[@id='lang-switcher']/..");
    final By AccountrecievableBtn= By.xpath("//a[contains(.,'Account Recievable')]");
    final By SaleInvoice=By.xpath("//div[@class='container']//div[@class='col-md-3 o_finance_apps'][2]//ul//a[contains(.,'Create New Invoice')]");

    public HomePage(WebDriver d){
        driver=d;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void EnglishBtn(){
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("divOverlay")));
        WebElement englishBtn = wait.until(ExpectedConditions.elementToBeClickable(english));
        englishBtn.click();
    }
    public void GoToSaleinvoice(){
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("divOverlay")));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(AccountrecievableBtn));
        element.click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("divOverlay")));
        WebElement createInvoiceBtn = wait.until(ExpectedConditions.elementToBeClickable(SaleInvoice));
        createInvoiceBtn.click();
    }
}
