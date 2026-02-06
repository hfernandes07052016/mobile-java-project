package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CardNewPasswordScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "Voltar")
    private MobileElement btnBack;

    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    private MobileElement txtCardNewPasswordTitle;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    private MobileElement txtCardNewPasswordDescription;

    @iOSXCUITFindBy(accessibility = "change.password.inputPassword")
    private MobileElement txtFieldNewPassword;

    @iOSXCUITFindBy(accessibility = "Como criar uma senha válida e segura")
    private MobileElement txtPasswordTips;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(btnBack);
        waitUntilElementIsVisible(txtCardNewPasswordTitle);
        waitUntilElementIsVisible(txtCardNewPasswordDescription);
        waitUntilElementIsVisible(txtFieldNewPassword);
        waitUntilElementIsVisible(txtPasswordTips);
    }

    public boolean btnBackIsDisplayed() {
        waitLoadScreen();

        return btnBack.isDisplayed();
    }

    public boolean txtCardNewPasswordTitleIsDisplayed() {
        return txtCardNewPasswordTitle.isDisplayed();
    }

    public boolean txtCardNewPasswordDescriptionIsDisplayed() {
        return txtCardNewPasswordDescription.isDisplayed();
    }

    public boolean txtFieldNewPasswordIsDisplayed() {
        return txtFieldNewPassword.isDisplayed();
    }

    public boolean txtPasswordTipsIsDisplayed() {
        return txtPasswordTips.isDisplayed();
    }

    public String getTxtCardNewPasswordTitle() {
        return txtCardNewPasswordTitle.getText();
    }

    public String getTxtCardNewPasswordDescription() {
        return txtCardNewPasswordDescription.getText();
    }

    public String getTxtPasswordTips() {
        return txtPasswordTips.getText();
    }

    public void inputCardNewPassword() {
        txtFieldNewPassword.setValue("0102");
    }
}
