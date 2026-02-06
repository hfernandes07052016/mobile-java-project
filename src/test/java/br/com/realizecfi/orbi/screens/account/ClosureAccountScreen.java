package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ClosureAccountScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "button_cancel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnCloseMyAccount;

    public boolean btnIsEnable() {
        return btnCloseMyAccount.isEnabled();
    }

    public void clickOnCloseMyAccount(String txtBtnCloseMyAccount) {
        if (platformNameIsAndroid()) {
            findElementByText(txtBtnCloseMyAccount).click();
        } else {
            waitUntilTheElementIsClickable(btnCloseMyAccount);
            btnCloseMyAccount.click();
        }
    }
}
