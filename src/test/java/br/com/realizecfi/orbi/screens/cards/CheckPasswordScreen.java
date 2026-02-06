package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CheckPasswordScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    @iOSXCUITFindBy(accessibility = "show.password.labelTitle")
    private MobileElement txtScreenTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/forgot_password_view_message")
    @iOSXCUITFindBy(accessibility = "show.password.labelSubtitle")
    private MobileElement txtPasswordLabelSubtitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_password_display_value")
    @iOSXCUITFindBy(accessibility = "label_password")
    private MobileElement txtPassword;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_password_display_icon")
    @iOSXCUITFindBy(accessibility = "odButon.link")
    private MobileElement btnHiddenPassword;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/forgot_password_view_expire")
    @iOSXCUITFindBy(accessibility = "show.password.labelTimerDescription")
    private MobileElement txtLabelTimeDescription;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    @iOSXCUITFindBy(accessibility = "show.password.primaryButton")
    private MobileElement btnBackToHome;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(txtScreenTitle);
    }

    public Boolean isPasswordLabelSubtitleDisplayed() {
        waitLoadScreen();

        return txtPasswordLabelSubtitle.isDisplayed();
    }

    public String getPasswordLabelSubtitlText() {
        return txtPasswordLabelSubtitle.getText();
    }

    public Boolean isTxtPasswordDisplayed() {
        waitLoadScreen();

        return txtPassword.isDisplayed();
    }

    public String getPasswordText() {
        if (platformNameIsIos()) {
            return txtPassword.getAttribute("value");
        } else {
            return txtPassword.getText();
        }
    }

    public Boolean isBtnHiddenPasswordDisplayed() {
        waitLoadScreen();

        return btnHiddenPassword.isDisplayed();
    }

    public Boolean isLabelTimeDescriptioDisplayed() {
        waitLoadScreen();

        return txtLabelTimeDescription.isDisplayed();
    }

    public String getLabelTimetext() {
        return txtLabelTimeDescription.getText();
    }

    public void clickBackToHome() {
        btnBackToHome.click();
    }
}
