package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class TrustAccountsLimitsScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odIconViewOptional(OrbiDesign.ODIconType.icnEdit)'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivEdit")
    private MobileElement clickIcon;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Limites de confiança'")
    @AndroidFindBy(className = "android.widget.TextView")
    private MobileElement getTitleTrustLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'registeredAccountLimitManagementHeadInfoLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvContent")
    private MobileElement getTextTrustLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'registeredAccountLimitManagementEditFieldTitleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDailyLimit")
    private MobileElement getLabelDailyLimit;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.currency'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement editValueLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'registeredAccountLimitManagementUpdateLimitButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement clickUpdateLimitButton;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement getTitleModal;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement getTextModal;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.primaryButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement clickButtonPrimary;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'labelTitleNoteView'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement getNoteView;

    public void clickIconEdit() {
        clickIcon.click();
    }

    public String validateTitleTrustLimits() {
        waitUntilElementIsVisible(getTitleTrustLimits);

        return getTitleTrustLimits.getText();
    }

    public String validateTextTrustLimits() {
        return getTextTrustLimits.getText();
    }

    public String validateLabelDailyLimit() {
        return getLabelDailyLimit.getText();
    }

    public void editValueDailyLimit(String value) {
        waitUntilElementIsVisible(getLabelDailyLimit);
        editValueLimits.sendKeys(value);
    }

    public void editValueDailyLimitIos(String value) {
        waitUntilElementIsVisible(getLabelDailyLimit);
        editValueLimits.clear();
        editValueLimits.sendKeys(value);
        getLabelDailyLimit.click();
    }

    public String valueUpdateDailyLimit() {
        return editValueLimits.getText();
    }

    public void clickLimitButton() {
        waitUntilElementIsClickable(clickUpdateLimitButton);

        clickUpdateLimitButton.click();
    }

    public String validateTitleModal() {
        waitUntilElementIsVisible(getTitleModal);

        return getTitleModal.getText();
    }

    public String validateTextModal() {
        waitUntilElementIsVisible(getTextModal);

        return getTextModal.getText();
    }

    public void clickTheButtonOkUnderstood() {
        clickButtonPrimary.click();
    }

    public String validateNoteView() {
        waitUntilElementIsVisible(getNoteView);

        return getNoteView.getText();
    }

    public String validateTitleErrorModal() {
        waitUntilElementIsVisible(getTitleModal);

        return getTitleModal.getText();
    }

    public String validateTextErrorModal() {
        waitUntilElementIsVisible(getTextModal);

        return getTextModal.getText();
    }
}
