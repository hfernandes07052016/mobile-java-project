package br.com.realizecfi.orbi.screens.cards.configScreen;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class DueDateConfigScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Vencimento da fatura'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement screenTitle;

    @iOSXCUITFindBy(accessibility = "imageView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_card_information_card")
    private MobileElement cardImgView;

    @iOSXCUITFindBy(accessibility = "labelCardTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_card_information_card_name")
    private MobileElement labelCardTitle;

    @iOSXCUITFindBy(accessibility = "labelCardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_card_information_card_final")
    private MobileElement labelCardNumber;

    @iOSXCUITFindBy(accessibility = "labelDuedate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_card_information_day")
    private MobileElement labelCurrentDuedate;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement selectBoxDueDate;

    @iOSXCUITFindBy(accessibility = "labelTitleNoteView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement labelTitleNoteView;

    @iOSXCUITFindBy(accessibility = "odButon.primary")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnChangeDueDate;

    //BottomSheet - Confirma Alteracao
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement titleModalConfirmation;

    @iOSXCUITFindBy(accessibility = "alert.modal.primaryButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sim, quero alterar\")")
    private MobileElement btnConfirmChangeDueDate;

    //Tela Data Alter. Sucesso
    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement titleDueDateChangedSuccessView;

    @iOSXCUITFindBy(accessibility = "imageView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odIllustrationContent_ivImage")
    private MobileElement imageViewDueDateChangedSuccess;

    @iOSXCUITFindBy(accessibility = "labelContent")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odIllustrationContent_tvText")
    private MobileElement labelContentDueDateChangedSuccess;

    @iOSXCUITFindBy(accessibility = "odButon.primary")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnOkDueDateChangedSuccess;

    public void waitScreenLoad() {
        waitUntilElementIsVisible(screenTitle);
    }

    public Boolean isCardImgViewDisplayed() {
        waitScreenLoad();

        return cardImgView.isEnabled();
    }

    public Boolean isLabelCardTitleDisplayed() {
        return labelCardTitle.isDisplayed();
    }

    public String getLabelCardTitleText() {
        return labelCardTitle.getText();
    }

    public Boolean isLabelCardNumberDisplayed() {
        return labelCardNumber.isDisplayed();
    }

    public String getLabelCardNumberText() {
        return labelCardNumber.getText();
    }

    public Boolean isLabelCurrentDueDateDisplayed() {
        return labelCurrentDuedate.isDisplayed();
    }

    public String getLabelCurrentDuedateText() {
        return labelCurrentDuedate.getText();
    }

    public Boolean isLabelTitleNoteViewDisplayed() {
        return labelTitleNoteView.isDisplayed();
    }

    public String getLabelTitleNoteViewText() {
        return labelTitleNoteView.getText();
    }

    public Boolean isSelectBoxDueDateDisplayed() {
        return selectBoxDueDate.isDisplayed();
    }

    public void clickToOpenDueDate() {
        selectBoxDueDate.click();
    }

    public String getSelectedDueDate() {
        return selectBoxDueDate.getText();
    }

    public Boolean isBtnChangeDueDateDisplayed() {
        return btnChangeDueDate.isDisplayed();
    }

    public void clickToChangeDueDate() {
        btnChangeDueDate.click();
    }

    public void selectDueDay(String dueDay) {
        findElementByText(dueDay).click();
    }

    public Boolean isModalConfirmChangeDueDateDisplayed() {
        return titleModalConfirmation.isDisplayed();
    }

    public void clickToConfirmChangeDueDate() {
        btnConfirmChangeDueDate.click();
    }

    public Boolean isTitleDueDateChangedSuccessViewDisplayed() {
        return titleDueDateChangedSuccessView.isDisplayed();
    }

    public String geTtitleDueDateChangedSuccessViewText() {
        return titleDueDateChangedSuccessView.getText();
    }

    public Boolean isImageViewDueDateChangedSuccessDisplayed() {
        return imageViewDueDateChangedSuccess.isEnabled();
    }

    public Boolean isLabelContentDueDateChangedSuccessDisplayed() {
        return labelContentDueDateChangedSuccess.isDisplayed();
    }

    public String getLabelContentDueDateChangedSuccessText() {
        return labelContentDueDateChangedSuccess.getText();
    }

    public void clickOkDueDateChangedSuccess() {
        btnOkDueDateChangedSuccess.click();
    }
}
