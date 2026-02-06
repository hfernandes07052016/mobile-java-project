package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomeMenuScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "odLabel.medium24")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceValue")
    private MobileElement balanceValue;

    @iOSXCUITFindBy(accessibility = "label_remuneration_amount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvRemunerationBalanceValue")
    private MobileElement remunerationBalanceValue;

    @iOSXCUITFindBy(accessibility = "odLabel.regular13")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnSeeStatement;

    @iOSXCUITFindBy(accessibility = "odLabel.regular13")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceSubtitle")
    private MobileElement lbBalance;

    @iOSXCUITFindBy(accessibility = "label_remuneration")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBalanceRemunerationSubtitle")
    private MobileElement lbRemuneration;

    public Boolean accountBalanceIsDisplayed() {
        return isDisplayed(balanceValue);
    }

    public String getAccountBalance() {
        return formatMonetaryStringFromIos(balanceValue.getText());
    }

    public Boolean currentMonthRemunerationIsDisplayed() {
        return isDisplayed(remunerationBalanceValue);
    }

    public void clickOnBtnSeeStatement() {
        waitUntilElementIsClickable(btnSeeStatement);
        btnSeeStatement.click();
    }

    public String getTxtLabelBalance() {
        return lbBalance.getText();
    }

    public String getTxtLabelRemuneration() {
        return lbRemuneration.getText();
    }
}
