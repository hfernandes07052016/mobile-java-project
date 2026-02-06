package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CardUnblockByPasswordScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "unblockCardResultLabelTitle")
    private MobileElement titleScreen;

    @iOSXCUITFindBy(accessibility = "imageView")
    private MobileElement img;

    @iOSXCUITFindBy(accessibility = "labelContent")
    private MobileElement lblDescriptionCardUnblocked;

    @iOSXCUITFindBy(accessibility = "unblockCardResultBackToCardHomeButton")
    private MobileElement btnOk;

    public Boolean isTitleScreenDisplayed() {
        return titleScreen.isDisplayed();
    }

    public Boolean isImgViewDisplayed() {
        return img.isEnabled();
    }

    public Boolean isDescriptionCardUnblockedDisplayed() {
        return lblDescriptionCardUnblocked.isDisplayed();
    }

    public String getDescritpionCardUnblockedText() {
        return lblDescriptionCardUnblocked.getText();
    }

    public void clickOkBtn() {
        btnOk.click();
    }
}
