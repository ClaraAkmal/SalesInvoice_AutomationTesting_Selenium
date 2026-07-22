import org.testng.annotations.Test;

public class SalesInvoiceTest extends BaseTest {
    SalesInvoicePage sales;
    @Test(priority = 0 ,groups = {"SalesInvoiceTestGroup"})
    public void openBrowser(){
        sales = new SalesInvoicePage(driver);
    }
}
