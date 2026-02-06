package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class MyAccountScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "account_name")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvName")
    private MobileElement lbAccountName;

    @iOSXCUITFindBy(accessibility = "account_agency")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBranch")
    private MobileElement lbAccountAgency;

    @iOSXCUITFindBy(accessibility = "account_account_number")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvAccount")
    private MobileElement lbAccountNumber;

    @iOSXCUITFindBy(accessibility = "account_bank")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBank")
    private MobileElement lbAccountBank;

    @iOSXCUITFindBy(accessibility = "account_share_data_info")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btShare")
    private MobileElement btnShare;

    public Boolean isAccountNameVisible() {
        waitUntilElementIsVisible(lbAccountName);

        return isElementVisible(lbAccountName);
    }

    public Boolean isAccountAgencyVisible() {
        return isElementVisible(lbAccountAgency);
    }

    public Boolean isAccountNumberVisible() {
        return isElementVisible(lbAccountNumber);
    }

    public Boolean isAccountBankVisible() {
        return isElementVisible(lbAccountBank);
    }

    public Boolean isBtnShareEnabled() {
        return btnShare.isEnabled();
    }

    public void clickOnBtnShare() {
        btnShare.click();
    }

    public void clickOnAccountList(String listAccount) {
        findElementByText(listAccount).click();
    }
}
