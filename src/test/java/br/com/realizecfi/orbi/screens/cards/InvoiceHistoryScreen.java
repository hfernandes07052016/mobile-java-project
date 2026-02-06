package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;
import java.util.List;

public class InvoiceHistoryScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "Faturas futuras")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnFutureInvoice;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'FATURA PAGA'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"FATURA PAGA\")")
    private MobileElement btnPaidInvoice;

    @iOSXCUITFindBy(iOSNsPredicate = "label == '2023'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/year")
    private List<MobileElement> listYearInvoiceHistory;

    @iOSXCUITFindBy(id = "invoiceItemLabelTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/state")
    private List<MobileElement> listStateInvoiceHistory;

    @iOSXCUITFindBy(id = "invoiceItemLabelMonth")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/mounth")
    private List<MobileElement> listMounthInvoiceHistory;

    @iOSXCUITFindBy(id = "invoiceItemLabelAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/value")
    private List<MobileElement> listValueInvoiceHistory;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/listHistoric")
    private MobileElement listInvoiceHistory;

    // ELEMENTO DE ERRO QUANDO POSSUI FATURA

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ctnError")
    private MobileElement itemErrorWithoutInvoiceHistory;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(btnFutureInvoice);
    }

    public void isBtnFutureInvoiceDisplayed() {
        waitLoadScreen();
        Assert.assertTrue(btnFutureInvoice.isDisplayed());
    }

    public void clickOpenInvoiceFutureScreen() {
        waitLoadScreen();
        btnFutureInvoice.click();
    }

    public void clickOpenInvoicePaidScreen() {
        waitLoadScreen();
        btnPaidInvoice.click();
    }

    public Boolean isYearInvoiceHistoryDisplayed() {
        waitLoadScreen();

        return listYearInvoiceHistory.isEmpty();
    }

    public Boolean isStateInvoiceHistoryDisplayed() {
        waitLoadScreen();

        return listStateInvoiceHistory.isEmpty();
    }

    public Boolean isValueInvoiceHistoryDisplayed() {
        waitLoadScreen();

        return listValueInvoiceHistory.isEmpty();
    }

    public Boolean isListInvoiceHistoryDisplayed() {
        waitLoadScreen();

        return listInvoiceHistory.isDisplayed();
    }

    public Boolean isListMounthInvoiceHistoryDisplayed() {
        waitLoadScreen();

        return listMounthInvoiceHistory.isEmpty();
    }

    public List<String> getListInvoiceHistoryYear() {
        waitLoadScreen();

        return returnListValueByWebElement(listYearInvoiceHistory);
    }

    public List<String> getListInvoiceHistoryMonth() {
        waitLoadScreen();

        return returnListValueByWebElement(listMounthInvoiceHistory);
    }

    public List<String> getListTotalValueInvoiceHistory() {
        waitLoadScreen();

        return returnListValueByWebElement(listValueInvoiceHistory);
    }

    public List<String> getListProcessingSituationInvoiceHistory() {
        waitLoadScreen();

        return returnListValueByWebElement(listStateInvoiceHistory);
    }

    public void clickOnFirstInvoiceClosed() {
        waitLoadScreen();
        for (int i = 0; i < listStateInvoiceHistory.size(); i++) {
            if (listStateInvoiceHistory.get(i).getText().equals("Fatura fechada")) {
                listStateInvoiceHistory.get(i).click();
                break;
            }
        }
    }
}
