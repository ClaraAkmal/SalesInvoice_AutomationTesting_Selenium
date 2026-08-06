import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SalesInvoicePage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;
    JavascriptExecutor js;

    final By english = By.xpath("//div[contains(@class,'nav-i') and contains(.,'English')]");    final By create=By.xpath("//span[contains(.,'Create')]");
    final By CustomerCode=By.xpath("//input[@placeholder='Searching on customer ...']");
    final By CusomerdropDownRow = By.xpath("//div[@class='dropdown-content']//table//tbody//tr[contains(.,'Walk In')]");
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
    final By spinnerOverlay = By.className("ngx-spinner-overlay");
    final By saveModal = By.id("saveModal");
    final By saveDialogSaveBtn = By.id("saveDialogSaveBtn");
    final By saveDialogSaveAndPrintBtn = By.id("saveDialogSaveAndPrintBtn");
    final By payModalPaidInput = By.xpath("//div[@id='saveModal']//label[contains(.,'Paid')]/following::input[1]");
    final By payModalTotalPrice = By.xpath("//div[@id='saveModal']//*[contains(text(),'Total Price')]/following::*[1]");
    final By successToast = By.xpath("//*[contains(normalize-space(.),'operation has been done successfully')]");


    public SalesInvoicePage(WebDriver d){
        driver = d;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
        js = (JavascriptExecutor) driver;
    }

    // ---------- Shared helpers ----------
    public void waitForSpinnerToDisappear(){
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinnerOverlay));
        } catch (TimeoutException ignored) {
            // spinner never appeared, that's fine
        }
    }

    /** Selects a dropdown option by partial, trimmed text match instead of exact text. */
    private void selectDropdownByPartialText(By locator, String partialText){
        WebElement dropdownEl = wait.until(ExpectedConditions.elementToBeClickable(locator));
        Select select = new Select(dropdownEl);
        for (WebElement option : select.getOptions()) {
            if (option.getText().trim().contains(partialText.trim())) {
                select.selectByVisibleText(option.getText());
                return;
            }
        }
        throw new NoSuchElementException("No option found containing: " + partialText);
    }

    /** Clicks a locator, retrying if the element goes stale mid-click (Tabulator re-renders rows). */
    private void clickWithStaleRetry(By locator, int maxAttempts){
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
                el.click();
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == maxAttempts) throw e;
            }
        }
    }

    // ---------- Language ----------
    public void EnglishBtn(){
        waitForSpinnerToDisappear();
        WebElement englishBtn = wait.until(ExpectedConditions.elementToBeClickable(english));
        String currentLabel = englishBtn.getText().trim();
        if (!currentLabel.contains("English")) {
            return; // already switched, do nothing
        }
        try {
            englishBtn.click();
        } catch (Exception e) {
            js.executeScript(
                    "arguments[0].dispatchEvent(new MouseEvent('click', {bubbles: true, cancelable: true}));",
                    englishBtn
            );
        }
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    // ---------- Customer ----------
    public void SelectCustomer(String customerName){
        waitForSpinnerToDisappear();
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(CustomerCode));
        actions.doubleClick(inputField).perform();
        inputField.sendKeys(Keys.CONTROL + "a");
        inputField.sendKeys(Keys.BACK_SPACE);
        inputField.sendKeys(customerName.trim());

        By dynamicRow = By.xpath(
                "//div[@class='dropdown-content']//table//tbody//tr[contains(normalize-space(.),'"
                        + customerName.trim() + "')]"
        );
        WebElement dropdownOption = wait.until(ExpectedConditions.visibilityOfElementLocated(dynamicRow));
        dropdownOption.click();

        waitForSpinnerToDisappear();
    }

    // ---------- Insurance ----------
    public void selectInsuranceCompany(String company){
        waitForSpinnerToDisappear();
        selectDropdownByPartialText(InsuranceCompany, company);
    }

    public void selectSegment(String segmentValue){
        selectDropdownByPartialText(segment, segmentValue);
    }

    public void enterApprovalNumber(String number){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(ApprovalNumber));
        field.clear();
        field.sendKeys(number);
    }

    public void toggleOtherInsuranceCompany(){
        wait.until(ExpectedConditions.elementToBeClickable(otherInsuranceCompany)).click();
    }

    public void enterInsuranceCompanyName(String name){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(InsuranceCompanyname));
        field.clear();
        field.sendKeys(name);
    }

    // ---------- Delivery ----------
    public void toggleHomeDelivery(){
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(HomeDelivery));
        checkbox.click();
    }

    public void selectDeliveryAgent(String agent){
        selectDropdownByPartialText(DeliverAgent, agent);
    }

    public void selectDeliveryAddress(String address){
        wait.until(driver -> {
            WebElement dropdownEl = driver.findElement(DeliveryAddress);
            return new Select(dropdownEl).getOptions().size() > 1;
        });

        WebElement dropdownEl = driver.findElement(DeliveryAddress);
        Select select = new Select(dropdownEl);
        List<String> available = new ArrayList<>();
        for (WebElement option : select.getOptions()) {
            available.add(option.getText().trim());
        }
        boolean found = available.stream().anyMatch(o -> o.contains(address.trim()));
        if (!found) {
            throw new NoSuchElementException(
                    "No option found containing: " + address + " | Available options were: " + available
            );
        }
        selectDropdownByPartialText(DeliveryAddress, address);
    }

    public void enterShippingFees(String fees){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(ShippingFees));
        field.clear();
        field.sendKeys(fees);
    }

    // ---------- Discount / Payment ----------
    public void selectDiscountTypeValue(){
        wait.until(ExpectedConditions.elementToBeClickable(DiscountTypeValue)).click();
    }

    public void selectDiscountTypePercentage(){
        wait.until(ExpectedConditions.elementToBeClickable(DiscountTypePercentage)).click();
    }

    public void enterGeneralDiscount(String discount){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(GeneralDiscount));
        field.clear();
        field.sendKeys(discount);
    }

    public void selectPaymentMethod(String method){
        selectDropdownByPartialText(Payementmethod, method);
    }

    // ---------- Misc fields ----------
    public void enterAdditionalInfo(String text){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(addInfo));
        field.clear();
        field.sendKeys(text);
    }

    public void enterReferral(String referral){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(Referral));
        field.clear();
        field.sendKeys(referral);
    }



    public void addItem(String itemSearchText){
        waitForSpinnerToDisappear();
        WebElement addItemBtn = wait.until(ExpectedConditions.elementToBeClickable(AddItemBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", addItemBtn);
        try {
            addItemBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", addItemBtn);
        }

        By itemNameCell = By.xpath("//div[contains(@class,'tabulator-row')][1]//div[@tabulator-field='itemName']");
        clickWithStaleRetry(itemNameCell, 5);

        WebElement input = wait.until(driver -> {
            try {
                WebElement freshCell = driver.findElement(itemNameCell);
                List<WebElement> inputs = freshCell.findElements(By.tagName("input"));
                return inputs.isEmpty() ? null : inputs.get(0);
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
        input.sendKeys(itemSearchText);
        waitForSpinnerToDisappear();

        By matchingOption = By.xpath(
                "//div[contains(@style,'cursor: pointer')]" +
                        "[contains(translate(normalize-space(.), " +
                        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), " +
                        "'" + itemSearchText.toLowerCase() + "')]"
        );

        // Check row 1 for the item name BEFORE waiting on a dropdown that may have already
        // auto-closed (happens when the search term is specific enough to auto-select a single match).
        By rowContainingItem = By.xpath(
                "//div[contains(@class,'tabulator-row')][.//div[@tabulator-field='itemName']" +
                        "[contains(translate(normalize-space(.), " +
                        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), " +
                        "'" + itemSearchText.toLowerCase() + "')]]"
        );

        try {
            WebElement option = new WebDriverWait(driver, Duration.ofSeconds(5)).until(driver -> {
                List<WebElement> matches = driver.findElements(matchingOption);
                for (WebElement el : matches) {
                    if (el.isDisplayed()) return el;
                }
                return null;
            });
            option.click();
        } catch (TimeoutException e) {
            // Dropdown never appeared or already auto-closed — confirm the item landed some other way
            boolean alreadyAdded = !driver.findElements(rowContainingItem).isEmpty();
            if (!alreadyAdded) {
                throw new NoSuchElementException(
                        "No dropdown option appeared and item was not auto-added for: " + itemSearchText);
            }
            // else: auto-select already completed the add — nothing more to do
        }
    }

    /** Locates a table row by matching visible item name text (Tabulator field 'itemName'). */
    public WebElement getRowByItemName(String itemName){
        By row = By.xpath(
                "//div[contains(@class,'tabulator-row')][.//div[@tabulator-field='itemName' and contains(normalize-space(.),'"
                        + itemName + "')]]"
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(row));
    }

    public void setQuantity(String itemName, String quantity){
        WebElement row = getRowByItemName(itemName);
        WebElement qtyCell = row.findElement(By.xpath(".//div[@tabulator-field='qty']"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", qtyCell);
        try {
            qtyCell.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", qtyCell);
        }

        WebElement qtyInput = wait.until(driver -> {
            try {
                List<WebElement> inputs = qtyCell.findElements(By.tagName("input"));
                return inputs.isEmpty() ? null : inputs.get(0);
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
        qtyInput.sendKeys(Keys.CONTROL + "a");
        qtyInput.sendKeys(Keys.BACK_SPACE);
        qtyInput.sendKeys(quantity);
        qtyInput.sendKeys(Keys.TAB);
    }

    public void setDiscountPercentage(String itemName, String percentage){
        WebElement row = getRowByItemName(itemName);
        WebElement cell = row.findElement(By.xpath(".//div[@tabulator-field='roundedDiscountPercentage']"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", cell);
        try {
            cell.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", cell);
        }

        WebElement input = wait.until(driver -> {
            try {
                List<WebElement> inputs = cell.findElements(By.tagName("input"));
                return inputs.isEmpty() ? null : inputs.get(0);
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.BACK_SPACE);
        input.sendKeys(percentage);
        input.sendKeys(Keys.TAB);
    }
    public void setDiscountValue(String itemName, String value){
        WebElement row = getRowByItemName(itemName);
        WebElement cell = row.findElement(By.xpath(".//div[@tabulator-field='discountValue']"));
        cell.click();
        WebElement input = cell.findElement(By.tagName("input"));
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.BACK_SPACE);
        input.sendKeys(value);
        input.sendKeys(Keys.TAB);
    }

    /** True if the given field's cell for this row currently allows editing (has tabulator-editable class). */
    public boolean isCellEditable(String itemName, String tabulatorField){
        WebElement row = getRowByItemName(itemName);
        WebElement cell = row.findElement(By.xpath(".//div[@tabulator-field='" + tabulatorField + "']"));
        String classAttr = cell.getAttribute("class");
        return classAttr != null && classAttr.contains("tabulator-editable");
    }

    public boolean isItemDiscountEditable(String itemName){
        return isCellEditable(itemName, "roundedDiscountPercentage");
    }

    public String getCellValue(String itemName, String targetField){
        WebElement row = getRowByItemName(itemName);
        WebElement cell = row.findElement(By.xpath(".//div[@tabulator-field='" + targetField + "']"));
        return cell.getText().trim();
    }

    public double getQuantity(String itemName){
        return Double.parseDouble(getCellValue(itemName, "qty"));
    }

    public double getUnitPrice(String itemName){
        return Double.parseDouble(getCellValue(itemName, "unitPrice"));
    }

    public double getDiscountValue(String itemName){
        String val = getCellValue(itemName, "discountValue");
        return val.isEmpty() ? 0.0 : Double.parseDouble(val);
    }

    public double getFinalPrice(String itemName){
        return Double.parseDouble(getCellValue(itemName, "priceAfterDiscount"));
    }

    public double getFooterTotalQuantity(){
        By footerQty = By.xpath("//div[contains(@class,'tabulator-calcs-bottom')]//div[@tabulator-field='qty']");
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(footerQty));
        return Double.parseDouble(el.getText().trim());
    }

    public double getFooterTotalFinalPrice(){
        By footerTotal = By.xpath("//div[contains(@class,'tabulator-calcs-bottom')]//div[@tabulator-field='priceAfterDiscount']");
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(footerTotal));
        return Double.parseDouble(el.getText().trim());
    }

    public void clickResetTable(){
        wait.until(ExpectedConditions.elementToBeClickable(ResetTableBtn)).click();
    }

    // ---------- Totals field on the form ----------
    public double getTotalPriceAfterDiscountField(){
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(TotalDiscount));
        return Double.parseDouble(field.getAttribute("value").trim());
    }

    // ---------- Save actions ----------
    public void clickSave(){
        waitForSpinnerToDisappear();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", btn);
        }
        waitForSpinnerToDisappear();

        // The Pay confirmation modal opens after Save — confirm it to complete the invoice
        confirmPayModal();
    }
    public void clickSaveOnly(){
        waitForSpinnerToDisappear();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", btn);
        }
        waitForSpinnerToDisappear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(saveModal));
    }

    public void clickSaveAsDraft(){
        waitForSpinnerToDisappear();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveDraftBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", btn);
        }
        waitForSpinnerToDisappear();
    }

    public void clickQuickPay(){
        waitForSpinnerToDisappear();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(quickPayBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", btn);
        }
        waitForSpinnerToDisappear();
    }
    public double getShippingFeesValue(){
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(ShippingFees));
        String val = field.getAttribute("value");
        return (val == null || val.trim().isEmpty()) ? 0.0 : Double.parseDouble(val.trim());
    }
    public void confirmPayModal(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(saveModal));
        waitForSpinnerToDisappear();

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveDialogSaveBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", saveBtn);
        try {
            saveBtn.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", saveBtn);
        }

        waitForSpinnerToDisappear();
    }

    /* asserting it matches the invoice total. */
    public double getPayModalPaidAmount(){
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(payModalPaidInput));
        String val = field.getAttribute("value");
        return Double.parseDouble(val.trim());
    }
    public boolean waitForSuccessToast(){
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}