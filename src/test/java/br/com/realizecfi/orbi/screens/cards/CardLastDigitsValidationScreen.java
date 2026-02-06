package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CardLastDigitsValidationScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "last.digits.validation.closeButton")
    private MobileElement btnClose;

    @iOSXCUITFindBy(accessibility = "last.digits.validation.labelTitle")
    private MobileElement txtValidateCardLastDigitsTitle;

    @iOSXCUITFindBy(accessibility = "last.digits.validation.labelDescription")
    private MobileElement txtValidateCardLastDigitsDescription;

    @iOSXCUITFindBy(accessibility = "last.digits.validation.inputPassword")
    private MobileElement txtFieldLastDigits;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(btnClose);
        waitUntilElementIsVisible(txtValidateCardLastDigitsTitle);
        waitUntilElementIsVisible(txtValidateCardLastDigitsDescription);
        waitUntilElementIsVisible(txtFieldLastDigits);
    }

    public boolean txtValidateCardLastDigitsTitleIsDisplayed() {
        return txtValidateCardLastDigitsTitle.isDisplayed();
    }

    public boolean txtValidateCardLastDigitsDescriptionIsDisplayed() {
        return txtValidateCardLastDigitsDescription.isDisplayed();
    }

    public boolean btnCloseIsDisplayed() {
        return btnClose.isDisplayed();
    }

    public String getTxtValidateCardLastDigitsTitle() {
        waitLoadScreen();

        return txtValidateCardLastDigitsTitle.getText();
    }

    public String getTxtValidateCardLastDigitsDescription() {
        return txtValidateCardLastDigitsDescription.getText();
    }

    public boolean txtFieldLastDigitsIsDisplayed() {
        return txtFieldLastDigits.isDisplayed();
    }

    public void inputLastDigits(String lastDigits) {
        txtFieldLastDigits.setValue(lastDigits);
    }
}
