import org.testng.Assert;
import org.testng.annotations.Test;

public class SalesInvoiceOtherInsuranceScenarioTest extends BaseTest {
    SalesInvoicePage sales;

    @Test(priority = 0, groups = {"OtherInsuranceScenario"})
    public void openBrowser(){
        sales = new SalesInvoicePage(driver);
        sales.EnglishBtn();
    }



    @Test(dependsOnMethods = {"openBrowser"}, groups = {"OtherInsuranceScenario"})
    public void Customer(){
        sales.SelectCustomer("test11");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"OtherInsuranceScenario"})
    public void OtherInsuranceCompany(){
        sales.toggleOtherInsuranceCompany();
    }

    @Test(dependsOnMethods = {"OtherInsuranceCompany"}, groups = {"OtherInsuranceScenario"})
    public void InsuranceCompanyName(){
        sales.enterInsuranceCompanyName("Custom Insurance Name");
    }

    @Test(dependsOnMethods = {"OtherInsuranceCompany"}, groups = {"OtherInsuranceScenario"})
    public void DiscountType(){
        sales.selectDiscountTypeValue();
    }

    @Test(dependsOnMethods = {"DiscountType"}, groups = {"OtherInsuranceScenario"})
    public void GeneralDiscount(){
        sales.enterGeneralDiscount("15");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"OtherInsuranceScenario"})
    public void HomeDelivery(){
        sales.toggleHomeDelivery();
    }

    @Test(dependsOnMethods = {"HomeDelivery"}, groups = {"OtherInsuranceScenario"})
    public void DeliveryAgent(){
        sales.selectDeliveryAgent("Hackathon Delivery Man pharmacy");
    }

    @Test(dependsOnMethods = {"DeliveryAgent"}, groups = {"OtherInsuranceScenario"})
    public void DeliveryAddress(){
        sales.selectDeliveryAddress("Bulaq Dakrour");
    }

    @Test(dependsOnMethods = {"HomeDelivery"}, groups = {"OtherInsuranceScenario"})
    public void ShippingFees(){
        sales.enterShippingFees("50");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"OtherInsuranceScenario"})
    public void PaymentMethod(){
        sales.selectPaymentMethod("Cash");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"OtherInsuranceScenario"})
    public void AdditionalInfo(){
        sales.enterAdditionalInfo("Test note from automation");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"OtherInsuranceScenario"})
    public void Referral(){
        sales.enterReferral("TestReferral");
    }

    // AddItem depends only on the fields that must exist first, not on delivery — same decoupling as InsuranceScenario
    @Test(dependsOnMethods = {"GeneralDiscount", "PaymentMethod", "AdditionalInfo", "Referral"},
            groups = {"OtherInsuranceScenario"})
    public void AddItem(){
        sales.addItem("CITAPRONEX");
    }

    @Test(dependsOnMethods = {"AddItem"}, groups = {"OtherInsuranceScenario"})
    public void VerifyItemDiscountDisabled(){
        // Confirms the business rule: item-level discount is disabled once General Discount is non-zero
        boolean editable = sales.isItemDiscountEditable("CITAPRONEX");
        Assert.assertFalse(editable,
                "Item discount should be disabled since General Discount is set to 15");
    }

    @Test(dependsOnMethods = {"VerifyItemDiscountDisabled"}, groups = {"OtherInsuranceScenario"})
    public void EditItemQuantity(){
        sales.setQuantity("CITAPRONEX", "3");
    }

    @Test(dependsOnMethods = {"EditItemQuantity", "DeliveryAddress", "ShippingFees"}, groups = {"OtherInsuranceScenario"})
    public void SaveAsDraft(){
        sales.clickSaveAsDraft();
    }

    @Test(dependsOnMethods = {"SaveAsDraft"}, groups = {"OtherInsuranceScenario"})
    public void VerifySaveAsDraftSuccess(){
        boolean toastShown = sales.waitForSuccessToast();
        Assert.assertTrue(toastShown, "Expected success toast after Save As Draft, but it did not appear.");
    }
}