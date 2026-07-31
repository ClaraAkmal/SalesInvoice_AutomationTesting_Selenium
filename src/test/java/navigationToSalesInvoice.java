import org.testng.annotations.Test;

public class navigationToSalesInvoice extends BaseTest {
    HomePage home;
    @Test(priority = 0 ,groups = {"navigationToSalesInvoiceGroup"})
    public void openBrowser(){
        home = new HomePage(driver);
        home.EnglishBtn();

    }
    @Test(dependsOnMethods = {"openBrowser"} , groups={"navigationToSalesInvoiceGroup"})
    public void navigateToSalesInvoice(){
        home.GoToSaleinvoice();
    }
}
