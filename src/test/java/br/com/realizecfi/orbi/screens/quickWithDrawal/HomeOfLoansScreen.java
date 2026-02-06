package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class HomeOfLoansScreen extends BaseScreen {

    private static final String REPLACE = " ";

    @iOSXCUITFindBy(accessibility = "Como funciona")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnHowDoesItWork")
    private MobileElement btnHowDoesItWork;

    @iOSXCUITFindBy(accessibility = "label_avaliable_limit_title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPreApprovedLimit")
    private MobileElement tvPreApprovedLimit;

    @iOSXCUITFindBy(accessibility = "label_avaliable_limit_amount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPreApprovedLimitValue")
    private MobileElement tvPreApprovedLimitValue;

    @iOSXCUITFindBy(accessibility = "homeQWSimulateButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnSimulate")
    private MobileElement btnSimulate;

    @iOSXCUITFindBy(accessibility = "homeQWHowItWorksButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnHowDoesItWork")
    private MobileElement homeQWHowItWorksButton;

    @iOSXCUITFindBy(accessibility = "homeQWContractsTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_recent_contracts")
    private MobileElement homeQWContracts;

    @iOSXCUITFindBy(accessibility = "homeQWSecondaryMessageLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_loans_home_title")
    private MobileElement txtTitleMenuLoan;

    public String validateTextScreenHomeOfLoans() {
        return txtTitleMenuLoan.getText();
    }

    public String availableQuickWithDrawalLimit() {
        waitUntilElementIsVisible(tvPreApprovedLimitValue);

        return tvPreApprovedLimitValue.getText().replace(" ", REPLACE);
    }

    public void clickSimulate() {
        waitUntilElementIsVisible(btnSimulate);
        btnSimulate.click();
    }

    public void validateSimulateButton() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(btnSimulate);
            Assert.assertFalse(btnSimulate.findElementById("br.com.realizecfi.orbi.hml:id/button").isEnabled());
        }
    }

    public void clickOnHowItWorks() {
        waitUntilElementIsVisible(btnHowDoesItWork);
        btnHowDoesItWork.click();
    }

    public boolean isLimitApprovedVisible() {
        return isElementVisible(tvPreApprovedLimitValue);
    }

    public boolean isTxtLimitApprovedVisible() {
        return isElementVisible(tvPreApprovedLimit);
    }

    public boolean isBtnSimulateVisible() {
        return isElementVisible(btnSimulate);
    }

    public boolean isBtnHowItWorksVisible() {
        return isElementVisible(homeQWHowItWorksButton);
    }

    public boolean isTxtContactsVisible() {
        return isElementVisible(homeQWContracts);
    }

    public boolean isTitleMenuLoanVisible() {
        return isElementVisible(txtTitleMenuLoan);
    }
}
