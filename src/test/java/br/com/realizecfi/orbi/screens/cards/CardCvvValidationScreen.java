package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CardCvvValidationScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "cvv.validation.closeButton")
    private MobileElement btnClose;

    @iOSXCUITFindBy(accessibility = "cvv.validation.labelTitle")
    private MobileElement txtValidateCvvTitle;

    @iOSXCUITFindBy(accessibility = "cvv.validation.labelDescription")
    private MobileElement txtValidateCvvDescription;

    @iOSXCUITFindBy(accessibility = "cvv.validation.inputPassword")
    private MobileElement txtFieldCvv;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(btnClose);
        waitUntilElementIsVisible(txtValidateCvvTitle);
        waitUntilElementIsVisible(txtValidateCvvDescription);
        waitUntilElementIsVisible(txtFieldCvv);
    }

    public boolean txtValidateCvvTitleIsDisplayed() {
        return txtValidateCvvTitle.isDisplayed();
    }

    public boolean txtValidateCvvDescriptionIsDisplayed() {
        return txtValidateCvvDescription.isDisplayed();
    }

    public String getTxtValidateCvvTitle() {
        waitLoadScreen();

        return txtValidateCvvTitle.getText();
    }

    public String getTxtValidateCvvDescription() {
        return txtValidateCvvDescription.getText();
    }

    public boolean txtFieldCvvIsDisplayed() {
        return txtFieldCvv.isDisplayed();
    }

    public void inputCvv(String cvv) {
        txtFieldCvv.setValue(cvv);
    }

    public boolean btnCloseIsDisplayed() {
        return btnClose.isDisplayed();
    }
}
