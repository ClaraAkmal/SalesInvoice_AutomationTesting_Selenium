import org.testng.Assert;
import org.testng.annotations.Test;

public class SalesInvoiceInsuranceScenarioTest extends BaseTest {
    SalesInvoicePage sales;

    @Test(priority = 0, groups = {"InsuranceScenario"})
    public void openBrowser(){
        sales = new SalesInvoicePage(driver);
        sales.EnglishBtn();
    }



    @Test(dependsOnMethods = {"openBrowser"}, groups = {"InsuranceScenario"})
    public void Customer(){
        sales.SelectCustomer("test11");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"InsuranceScenario"})
    public void InsuranceCompany(){
        sales.selectInsuranceCompany("AXA");
    }

    @Test(dependsOnMethods = {"InsuranceCompany"}, groups = {"InsuranceScenario"})
    public void Segment(){
        sales.selectSegment("30%");
    }

    @Test(dependsOnMethods = {"Segment"}, groups = {"InsuranceScenario"})
    public void ApprovalNumber(){
        sales.enterApprovalNumber("12345");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"InsuranceScenario"})
    public void HomeDelivery(){
        sales.toggleHomeDelivery();
    }

    @Test(dependsOnMethods = {"HomeDelivery"}, groups = {"InsuranceScenario"})
    public void DeliveryAgent(){
        sales.selectDeliveryAgent("Hackathon Delivery Man pharmacy");
    }

    @Test(dependsOnMethods = {"DeliveryAgent"}, groups = {"InsuranceScenario"})
    public void DeliveryAddress(){
        sales.selectDeliveryAddress("Bulaq Dakrour");
    }

    @Test(dependsOnMethods = {"HomeDelivery"}, groups = {"InsuranceScenario"})
    public void ShippingFees(){
        sales.enterShippingFees("50");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"InsuranceScenario"})
    public void PaymentMethod(){
        sales.selectPaymentMethod("Cash");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"InsuranceScenario"})
    public void AdditionalInfo(){
        sales.enterAdditionalInfo("Test note from automation");
    }

    @Test(dependsOnMethods = {"Customer"}, groups = {"InsuranceScenario"})
    public void Referral(){
        sales.enterReferral("TestReferral");
    }

    // AddItem no longer depends on delivery fields — item selection is independent of them
    @Test(dependsOnMethods = {"ApprovalNumber", "PaymentMethod", "AdditionalInfo", "Referral"},
            groups = {"InsuranceScenario"})
    public void AddItem(){
        sales.addItem("CITAPRONEX");
    }

    @Test(dependsOnMethods = {"AddItem"}, groups = {"InsuranceScenario"})
    public void EditItemQuantity(){
        sales.setQuantity("CITAPRONEX", "2");
        // Note: this scenario has no General Discount set, so item-level discount stays editable here.
        // If you set GeneralDiscount elsewhere in this scenario, drop any setDiscountPercentage call —
        // per-item discount is disabled whenever General Discount is non-zero.
    }

    @Test(dependsOnMethods = {"EditItemQuantity"}, groups = {"InsuranceScenario"})
    public void VerifyRowCalculations(){
        double qty = sales.getQuantity("CITAPRONEX");
        double unitPrice = sales.getUnitPrice("CITAPRONEX");
        double discountValue = sales.getDiscountValue("CITAPRONEX");
        double actualFinalPrice = sales.getFinalPrice("CITAPRONEX");

        double expectedFinalPrice = (qty * unitPrice) - discountValue;

        Assert.assertEquals(actualFinalPrice, expectedFinalPrice, 0.01,
                "Row final price mismatch: qty=" + qty + " unitPrice=" + unitPrice
                        + " discountValue=" + discountValue
                        + " expected=" + expectedFinalPrice + " actual=" + actualFinalPrice);
    }

    @Test(dependsOnMethods = {"VerifyRowCalculations"}, groups = {"InsuranceScenario"})
    public void VerifyFooterTotals(){
        double footerQty = sales.getFooterTotalQuantity();
        double footerFinalPrice = sales.getFooterTotalFinalPrice();
        double formTotal = sales.getTotalPriceAfterDiscountField();
        double shippingFees = 50.0; // matches the value entered in ShippingFees() for this scenario

        Assert.assertEquals(footerQty, sales.getQuantity("CITAPRONEX"), 0.01,
                "Footer total quantity does not match row quantity (only one item in this test)");

        Assert.assertEquals(formTotal, footerFinalPrice + shippingFees, 0.01,
                "Form 'Total Price After Discount' (" + formTotal
                        + ") should equal table footer total (" + footerFinalPrice
                        + ") plus shipping fees (" + shippingFees + ")");
    }

    @Test(dependsOnMethods = {"VerifyFooterTotals", "DeliveryAddress", "ShippingFees"}, groups = {"InsuranceScenario"})
    public void SaveInvoice(){
        sales.clickSaveOnly();
        sales.confirmPayModal();
    }

    @Test(dependsOnMethods = {"SaveInvoice"}, groups = {"InsuranceScenario"})
    public void VerifySaveSuccess(){
        boolean toastShown = sales.waitForSuccessToast();
        Assert.assertTrue(toastShown, "Expected success toast after saving invoice, but it did not appear.");
    }

}