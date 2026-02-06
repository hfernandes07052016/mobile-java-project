package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ClosurePendingIssuesScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "button_cancel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnCancelAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'pendência'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtCancelPendingIssues;

    public boolean isTxtCancelPendingIssuesVisible() {
        return isElementVisible(txtCancelPendingIssues);
    }

    public boolean btnCancelIsEnabled() {
        return isEnabled(btnCancelAccount);
    }

    public void clickOnCancelAccount(String txtBtnCancelAccount) {
        if (platformNameIsAndroid()) {
            findElementByText(txtBtnCancelAccount).click();
        } else {
            waitUntilElementIsClickable(btnCancelAccount);
            btnCancelAccount.click();
        }
    }
}
