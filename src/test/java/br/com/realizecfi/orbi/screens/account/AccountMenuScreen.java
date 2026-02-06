package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class AccountMenuScreen extends BaseScreen {

    @iOSXCUITFindBy(className = "odLabel.regular14")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstRowLayout")
    private List<MobileElement> lastTransactionsList;

    @iOSXCUITFindBy(className = "odIconViewicnReceipt")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivReceiptStatementItem")
    private MobileElement lastReceipt;

    @iOSXCUITFindBy(accessibility = "odButon.secondary")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnViewMore;

    @iOSXCUITFindBy(accessibility = "odLabel.medium24")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceValue")
    private MobileElement balanceValue;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"SALDO EM CONTA\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceSubtitle")
    private MobileElement lbBalance;

    @iOSXCUITFindBy(accessibility = "label_remuneration_amount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvRemunerationBalanceValue")
    private MobileElement remunerationBalanceValue;

    @iOSXCUITFindBy(accessibility = "label_remuneration")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceRemunerationSubtitle")
    private MobileElement lbRemuneration;

    @iOSXCUITFindBy(className = "odLabel.bold16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTransactionsHeader")
    private MobileElement lbYourLastTransactions;

    public void clickOnBtnViewMore() {
        waitUntilElementIsClickable(btnViewMore);
        btnViewMore.click();
    }

    public boolean checkLastTransactionsList() {
        waitUntilElementIsVisible(lastTransactionsList.get(0));

        return lastTransactionsList.size() > 0;
    }

    public void clickInLastReceipt() {
        waitUntilElementIsVisible(lastReceipt);
        waitUntilElementIsClickable(lastReceipt);
        lastReceipt.click();
    }

    public Boolean accountBalanceIsDisplayed() {
        return isDisplayed(balanceValue);
    }

    public String getAccountBalanceValue() {
        waitUntilElementIsVisible(balanceValue);

        return formatMonetaryStringFromIos(balanceValue.getText());
    }

    public String getTxtLabelBalance() {
        return lbBalance.getText();
    }

    public Boolean currentMonthRemunerationIsDisplayed() {
        return isDisplayed(remunerationBalanceValue);
    }

    public String getTxtLabelRemuneration() {
        return lbRemuneration.getText();
    }

    public void waitLabelYourLastTransactions() {
        waitUntilElementIsVisible(lbYourLastTransactions);
    }
}
