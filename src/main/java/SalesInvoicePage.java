import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SalesInvoicePage {
    WebDriver driver;
    WebDriverWait wait;

    public SalesInvoicePage(WebDriver d){
        driver=d;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
}
