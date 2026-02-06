package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CardNewPasswordConfirmationScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "Voltar")
    private MobileElement btnBack;

    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    private MobileElement txtCardNewPasswordConfirmationTitle;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    private MobileElement txtCardNewPasswordConfirmationDescription;

    @iOSXCUITFindBy(accessibility = "change.password.inputPassword")
    private MobileElement txtFieldNewPasswordConfirmation;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(btnBack);
        waitUntilElementIsVisible(txtCardNewPasswordConfirmationTitle);
        waitUntilElementIsVisible(txtCardNewPasswordConfirmationDescription);
        waitUntilElementIsVisible(txtFieldNewPasswordConfirmation);
    }

    public boolean btnBackIsDisplayed() {
        waitLoadScreen();

        return btnBack.isDisplayed();
    }

    public boolean txtCardNewPasswordConfirmationTitleIsDisplayed() {
        return txtCardNewPasswordConfirmationTitle.isDisplayed();
    }

    public boolean txtCardNewPasswordConfirmationDescriptionIsDisplayed() {
        return txtCardNewPasswordConfirmationDescription.isDisplayed();
    }

    public boolean txtFieldNewPasswordConfirmationIsDisplayed() {
        return txtFieldNewPasswordConfirmation.isDisplayed();
    }

    public String getTxtCardNewPasswordConfirmationTitle() {
        return txtCardNewPasswordConfirmationTitle.getText();
    }

    public String getTxtCardNewPasswordConfirmationDescription() {
        return txtCardNewPasswordConfirmationDescription.getText();
    }
}
