import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SalesInvoicePage {
    WebDriver driver;
    WebDriverWait wait;
    final By create=By.xpath("//span[contains(.,'Create')]");
    final By CustomerCode=By.xpath("//input[@placeholder='Searching on customer ...']");
    final By InsuranceCompany =By.xpath("//select[@formcontrolname='insuranceCompany']");
    final By segment =By.xpath("//select[@formcontrolname='insuranceCompanyCategory']");
    final By ApprovalNumber=By.xpath("//input[@formcontrolname='approvalNumber']");
    final By HomeDelivery=By.xpath("//input[@formcontrolname='homeDelivery']");
    final By DeliverAgent=By.xpath("//select[@formcontrolname='deliveryAgent']");
    final By DeliveryAddress=By.xpath("//select[@formcontrolname='deliveryAddress']");
    final By ShippingFees=By.xpath("//input[@formcontrolname='shippingFees']");
    final By DiscountTypeValue=By.id("discountTypeValue");
    final By DiscountTypePercentage=By.id("discountTypePercentage");
    final By Payementmethod=By.xpath("//select[@formcontrolname='paymentMethod']");
    final By GeneralDiscount=By.xpath("//input[@formcontrolname='generalDiscount']");
    final By TotalDiscount=By.xpath("//input[@formcontrolname='totalPriceAfterDiscount']");
    final By otherInsuranceCompany=By.xpath("//input[@formcontrolname='otherInsuranceCompany']");
    final By InsuranceCompanyname=By.xpath("//input[@formcontrolname='insuranceCompanyName']");
    final By addInfo=By.xpath("//textarea[@formcontrolname='additionalInformation']");
    final By Referral =By.xpath("//input[@formcontrolname='referral']");
    final By SelectFile=By.xpath("//label[contains(.,'Select File')]/../..//p[@class='form-control text-end']");
    final By saveBtn=By.id("saveBtn");
    final By saveDraftBtn=By.id("saveDraftBtn");
    final By quickPayBtn=By.id("quickPayBtn");
    final By AddItemBtn =By.xpath("//span[contains(. ,'Add Item')]");
    final By ResetTableBtn=By.xpath("//span[contains(. ,'Reset Table')]");
    final By DataEntry=By.xpath("//span[contains(.,'Data Entry ')]/..//span[2]");

    public SalesInvoicePage(WebDriver d){
        driver=d;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
}
