package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class MovimentacoesContaScreen extends BaseScreen {

    private static final String ANDROID = "Android";
    private static final String PLATFORM = "platformName";

    @iOSXCUITFindBy(accessibility = "icnFilter")
    @AndroidFindBy(accessibility = "Filtrar")
    private MobileElement filterButton;

    @iOSXCUITFindBy(accessibility = "Personalizado")
    @AndroidFindBy(accessibility = "Personalizado")
    private MobileElement customFilterButton;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Últimos 15 dias\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/optionHalfMonth")
    private MobileElement lastFifteenDays;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Últimos 30 dias\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/optionOneMonth")
    private MobileElement lastMonth;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Últimos 60 dias\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/optionTwoMonth")
    private MobileElement lastTwoMonths;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Aplicar\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement applyButtonFilter;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeImage[`name CONTAINS \"icnClose\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFilterTag")
    private MobileElement filterTag;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeTable")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstRowLayout")
    private List<MobileElement> transactionList;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Você não tem movimentações nas "
        + "datas selecionadas\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odEmptyState_tvState")
    private MobileElement emptyList;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Início\"`]")
    private MobileElement initialDate;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Fim\"`]")
    private MobileElement endDate;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/text_input_start_icon")
    private List<MobileElement> inputDate;

    @iOSXCUITFindBy(accessibility = "icnDownload")
    @AndroidFindBy(accessibility = "Baixar")
    private MobileElement shareButton;

    @iOSXCUITFindBy(accessibility = "Baixar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement applyButtonShare;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow[1]/**/XCUIElementTypeTable/XCUIElementTypeCell[1]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivReceiptStatementItem")
    private MobileElement lastReceipt;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label CONTAINS \"R$\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtBalanceBalanceCardView")
    private MobileElement balanceCardView;

    public void clickOnFilterButton() {
        waitUntilElementIsVisible(filterButton);
        filterButton.click();
    }

    public void selectPremadeFilter(String days) {
        switch (days) {
            case "15":
                lastFifteenDays.click();
                break;
            case "30":
                lastMonth.click();
                break;
            case "60":
                lastTwoMonths.click();
                break;
            default:
                Assert.fail("Período não existe ou configurado.");
        }
    }

    public boolean isFilterTagEnabled() {
        return filterTag.isEnabled();
    }

    public boolean isEmptyListVisible() {
        return isElementVisible(emptyList);
    }

    public String getTextEmptyList() {
        return emptyList.getText();
    }

    public boolean checkTransactionList() {
        waitUntilElementIsVisible(transactionList.get(0));

        return transactionList.size() > 0;
    }

    public void selectCustomerFilter() {
        waitUntilElementIsVisible(customFilterButton);
        customFilterButton.click();
    }

    public void applyFilter() {
        waitUntilTheElementIsClickable(applyButtonFilter);
        applyButtonFilter.click();
    }

    public void applyShare() {
        waitUntilTheElementIsClickable(applyButtonShare);
        applyButtonShare.click();
    }

    public void selectInitialDate() {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            waitUntilElementIsVisible(inputDate.get(0));
            inputDate.get(0).click();
        } else {
            waitUntilElementIsVisible(initialDate);
            initialDate.click();
        }
    }

    public void selectEndDate() {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            inputDate.get(1).click();
        } else {
            endDate.click();
        }
    }

    public void clickOnShareMovement() {
        waitUntilElementIsVisible(shareButton);
        shareButton.click();
    }

    public boolean checkFilePdfMov(String conta) {
        return findElementByTextContains("Movimentações_" + conta).isDisplayed();
    }

    public void clickInLastReceipt() {
        waitUntilElementIsVisible(lastReceipt);
        lastReceipt.click();
    }

    public boolean isBalanceCardViewVisible() {
        return isElementVisible(balanceCardView);
    }
}
