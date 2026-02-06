package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ForgotPasswordInfoScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    @iOSXCUITFindBy(accessibility = "show.password.warning.labelTitle")
    private MobileElement txtScreenTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/forgot_password_warning_message")
    @iOSXCUITFindBy(accessibility = "show.password.warning.labelDescription")
    private MobileElement txtLabelDescription;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    @iOSXCUITFindBy(accessibility = "labelTitleNoteView")
    private MobileElement txtWarningLabelDescription;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    @iOSXCUITFindBy(accessibility = "show.password.warning.primaryButton")
    private MobileElement btnViewPassword;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(txtScreenTitle);
    }

    public Boolean isLabelDescriptionDisplayed() {
        waitLoadScreen();

        return txtLabelDescription.isDisplayed();
    }

    public String getLabelDescriptionText() {
        return txtLabelDescription.getText()
            .replaceAll("\n[ \t]*\n", "\n");
    }

    public Boolean isWarningLabelDescriptionDisplayed() {
        waitLoadScreen();

        return txtWarningLabelDescription.isDisplayed();
    }

    public String getWarningLabelDescriptionText() {
        return txtWarningLabelDescription.getText();
    }

    public void clickToViewPassword() {
        btnViewPassword.click();
    }
}
