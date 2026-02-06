package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AccountReasonsForClosureScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'motivo'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtReasonCancellation;

    @iOSXCUITFindBy(accessibility = "button_continue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(accessibility = "button_option_0")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/radioButton1")
    private MobileElement firstReason;

    @iOSXCUITFindBy(accessibility = "button_option_5")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/radioButton6")
    private MobileElement reasonOther;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/edtInputReason")
    private MobileElement descReason;

    public boolean isTextReasonCancellationVisible() {
        return isElementVisible(txtReasonCancellation);
    }

    public void clickOnFirstReason() {
        waitUntilElementIsClickable(firstReason);
        firstReason.click();
    }

    public void inputReasonOther(String text) {
        inputText(descReason, text);
    }

    public void clickOnReasonOther() {
        reasonOther.click();
    }

    public void clickOnContinue() {
        btnContinue.click();
    }
}
