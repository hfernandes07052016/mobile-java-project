package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class BlockedCardScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "onboarding_screen_label_title")
    private MobileElement titleScreen;

    @iOSXCUITFindBy(accessibility = "textBlockView_labelTitle")
    private MobileElement lblCardBlocked;

    @iOSXCUITFindBy(accessibility = "textBlockView_labelDescription")
    private MobileElement descriptionCardBlocked;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Código para desbloqueio'")
    private MobileElement lblUnblockCode;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='textBlockView_labelDescription'])[2]")
    private MobileElement descriptionUnblockCode;

    @iOSXCUITFindBy(accessibility = "onboarding_screen_button_primary")
    private MobileElement btnUnblockCard;

    @iOSXCUITFindBy(accessibility = "onboarding_screen_button_secondary")
    private MobileElement cancelBtn;

    public Boolean isTitleScreenDisplayed() {
        return titleScreen.isDisplayed();
    }

    public String getTextTitleScreen() {
        return titleScreen.getText();
    }

    public Boolean isLabelCardBlockedDisplayed() {
        return lblCardBlocked.isDisplayed();
    }

    public String getTextLabelCardBlocked() {
        return lblCardBlocked.getText();
    }

    public Boolean isDescriptionCardBlockedDisplayed() {
        return descriptionCardBlocked.isDisplayed();
    }

    public String getTextDescriptionCardBlocked() {
        return descriptionCardBlocked.getText();
    }

    public Boolean isLabelUnblockCodeDisplayed() {
        return lblUnblockCode.isDisplayed();
    }

    public String getTextLabelUnblockCode() {
        return lblUnblockCode.getText();
    }

    public Boolean isDescriptionUnblockCodeDisplayed() {
        return descriptionUnblockCode.isDisplayed();
    }

    public String getTextDescriptionUnblockCode() {
        return descriptionUnblockCode.getText();
    }

    public void clickBtnUnblockCard() {
        btnUnblockCard.click();
    }
}
