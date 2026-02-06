package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class CodeValidationScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    @iOSXCUITFindBy(accessibility = "Voltar")
    private MobileElement btnBack;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    @iOSXCUITFindBy(id = "labelTitle")
    private MobileElement txtInsertCodeTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_token_screen_legend")
    @iOSXCUITFindBy(accessibility = "labelMaskedPhone")
    private MobileElement txtMaskedPhone;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/linearLayout2")
    @iOSXCUITFindBy(accessibility = "textFieldPassword")
    private MobileElement txtFieldPassword;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_token_screen_action")
    @iOSXCUITFindBy(accessibility = "Enviar novo código")
    private MobileElement btnResend;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_token_screen_action_description")
    @iOSXCUITFindBy(accessibility = "resendCountdownLabel")
    private MobileElement txtResendCountdown;

    @iOSXCUITFindBy(accessibility = "odLabel.regular14")
    private MobileElement txtInvalidToken;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(btnBack);
        waitUntilElementIsVisible(txtInsertCodeTitle);
        waitUntilElementIsVisible(txtMaskedPhone);
        waitUntilElementIsVisible(txtFieldPassword);
        waitUntilElementIsVisible(btnResend);
    }

    public boolean txtResendCountdownIsDisplayed() {
        waitLoadScreen();

        return txtResendCountdown.isDisplayed();
    }

    public boolean txtInsertCodeTitleIsDisplayed() {
        return txtInsertCodeTitle.isDisplayed();
    }

    public boolean txtMaskedPhoneIsDisplayed() {
        return txtMaskedPhone.isDisplayed();
    }

    public boolean btnResendIsDisplayed() {
        return btnResend.isDisplayed();
    }

    public String getTxtInsertCodeTitle() {
        return txtInsertCodeTitle.getText();
    }

    public String getTxtMaskedPhone() {
        return txtMaskedPhone.getText();
    }

    public String getTxtBtnResend() {
        return btnResend.getText();
    }

    public boolean txtFieldPasswordIsDisplayed() {
        return txtFieldPassword.isDisplayed();
    }

    public void inputCodeAsList(List<String> listCode) {
        for (int i = 0; i < listCode.size(); i++) {
            driver.getKeyboard().pressKey(listCode.get(i));
        }
    }
}
