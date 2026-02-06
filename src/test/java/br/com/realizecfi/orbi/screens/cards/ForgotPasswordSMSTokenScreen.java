package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ForgotPasswordSMSTokenScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "forgot.password.labelTitle")
    private MobileElement txtScreenTitle;

    @iOSXCUITFindBy(accessibility = "forgot.password.imageView")
    private MobileElement img;

    @iOSXCUITFindBy(accessibility = "forgot.password.labelSubTitle")
    private MobileElement txtLabelSubTitle;

    @iOSXCUITFindBy(accessibility = "forgot.password.labelDescription")
    private MobileElement txtLabelDescription;

    @iOSXCUITFindBy(accessibility = "forgot.password.primaryButton")
    private MobileElement btnGetSmsToken;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(btnGetSmsToken);
    }

    public Boolean isImgDisplayed() {
        waitLoadScreen();

        return img.isEnabled();
    }

    public Boolean isLabelSubTitleDisplayed() {
        waitLoadScreen();

        return txtLabelSubTitle.isDisplayed();
    }

    public String getLabelSubTitleText() {
        return txtLabelSubTitle.getText();
    }

    public Boolean isLabelDescriptionDisplayed() {
        waitLoadScreen();

        return txtLabelDescription.isDisplayed();
    }

    public String getLabelDescriptionText() {
        return txtLabelDescription.getText();
    }

    public void clickButtonGetSmsToken() {
        btnGetSmsToken.click();
    }
}
