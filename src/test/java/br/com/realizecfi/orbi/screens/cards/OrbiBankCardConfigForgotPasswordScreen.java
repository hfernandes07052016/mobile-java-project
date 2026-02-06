package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class OrbiBankCardConfigForgotPasswordScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "forgot.password.labelTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement screenTitle;

    @iOSXCUITFindBy(accessibility = "forgot.password.imageView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/illustration")
    private MobileElement imageView;

    @iOSXCUITFindBy(accessibility = "forgot.password.labelDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement forgotPasswordDescriptionText;

    @iOSXCUITFindBy(accessibility = "forgot.password.primaryButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnCreateNewPassword;

    public void waitLoadScreen() {
        waitUntilElementIsClickable(btnCreateNewPassword);
    }

    public Boolean isImageViewDisplayed() {
        waitLoadScreen();

        return imageView.isEnabled();
    }

    public Boolean isScreenDescriptionDisplayed() {
        waitLoadScreen();

        return forgotPasswordDescriptionText.isDisplayed();
    }

    public Boolean isBtnCreateNewPasswordDisplayed() {
        waitLoadScreen();

        return btnCreateNewPassword.isDisplayed();
    }

    public void clickCreateNewPassword() {
        btnCreateNewPassword.click();
    }
}
