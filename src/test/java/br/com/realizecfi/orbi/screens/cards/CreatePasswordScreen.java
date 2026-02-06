package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CreatePasswordScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "unblockCreatePasswordTitle")
    private MobileElement txtTitleScreen;

    @iOSXCUITFindBy(accessibility = "unblockCreatePasswordDescription")
    private MobileElement descriptionPassword;

    @iOSXCUITFindBy(accessibility = "unblockCreatePasswordPrimaryButton")
    private MobileElement btnCreatePassword;

    public Boolean isTitleScreenDisplayed() {
        return txtTitleScreen.isDisplayed();
    }

    public Boolean isDescriptionPasswordDisplayed() {
        return descriptionPassword.isDisplayed();
    }

    public String getDescriptionPasswordText() {
        return descriptionPassword.getText();
    }

    public void clickCreatePassword() {
        btnCreatePassword.click();
    }
}
