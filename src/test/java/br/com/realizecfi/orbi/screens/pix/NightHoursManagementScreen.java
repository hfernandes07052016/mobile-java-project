package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class NightHoursManagementScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemoptionNightlyTimeLimitlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconHours")
    private MobileElement menuIconHours;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'nightlyLimitHeadInformationText'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvNightHoursTitle")
    private MobileElement validateNightHoursTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'nightlyLimitHeadSubtitleText'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvNightHoursSubtitle")
    private MobileElement validateNightHoursSubTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'button_option_0'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/osEight")
    private MobileElement buttonEight;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'button_option_1'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/osTen")
    private MobileElement buttonTen;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'nightlyLimitUpdateButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonHoursConfirm;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement validateSheetTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement validateSheetMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'nightlyLimitUpdateButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonOk;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'labelTitleNoteView'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement validateTvSubtitleAnalyze;

    public void clickMenuIconHours() {
        waitUntilElementIsVisible(menuIconHours);
        menuIconHours.click();
    }

    public String validateTitleNightHours() {
        waitUntilElementIsVisible(validateNightHoursTitle);

        return validateNightHoursTitle.getText();
    }

    public String validateSubTitleNightHours() {
        return validateNightHoursSubTitle.getText();
    }

    public void clickButtonEight() {
        waitUntilElementIsVisible(buttonEight);
        buttonEight.click();
    }

    public void clickButtonTen() {
        waitUntilElementIsVisible(buttonTen);
        buttonTen.click();
    }

    public void clickButtonHoursConfirm() {
        waitUntilElementIsVisible(buttonHoursConfirm);
        buttonHoursConfirm.click();
    }

    public String validateSheetTitleSucess() {
        return validateSheetTitle.getText();
    }

    public String validateSheetMessageSucess() {
        return validateSheetMessage.getText();
    }

    public boolean isButtonEightDisabled() {
        return buttonEight.isEnabled();
    }

    public void clickButtonOK() {
        waitUntilElementIsVisible(buttonOk);
        buttonOk.click();
    }

    public String validateSubtitleAnalyze() {
        return validateTvSubtitleAnalyze.getText();
    }
}
