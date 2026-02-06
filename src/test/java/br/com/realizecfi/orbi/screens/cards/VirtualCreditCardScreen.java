package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class VirtualCreditCardScreen extends BaseScreen {

    private static final String SENHA_TRANSACIONAL = "1";

    //Botao Fechar - X
    @iOSXCUITFindBy(accessibility = "labelCardNumber")
    private MobileElement btnClose;

    //Titulo Tela
    @iOSXCUITFindBy(className = "Cartão Virtual Meu Cartão")
    @AndroidFindBy(xpath = "//*[@text='Cartão Virtual Meu Cartão']")
    private MobileElement txtScreenTitle;

    @iOSXCUITFindBy(className = "Cartão Virtual Orbi Bank")
    @AndroidFindBy(xpath = "//*[@text='Cartão Virtual Orbi Bank']")
    private MobileElement txtScreenTitleMultiApp;

    //Btn ocultar dados
    @iOSXCUITFindBy(accessibility = "button_show_hide_amount")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@content-desc='Orbi'])[1]")
    private MobileElement btnHidden;

    //Btn Ajuda
    @iOSXCUITFindBy(accessibility = "icnSettings")
    private MobileElement btnFaqHelp;

    //Nome Cartao
    @iOSXCUITFindBy(accessibility = "labelInformation.cardName")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDescriptionTypeCard")
    private MobileElement txtCardName;

    //Numero Cartao
    @iOSXCUITFindBy(accessibility = "labelInformation.cardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvNumberCard")
    private MobileElement txtCardNumber;

    //Txt titulo gerar cartao virtual credito
    @iOSXCUITFindBy(accessibility = "generateVirtualCardTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/virtual_card_title")
    private MobileElement txtGenerateVirtualCreditCardTitle;

    @iOSXCUITFindBy(accessibility = "labelTitle.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lblSecurityCode")
    private MobileElement txtGenerateSecurityCode;

    //Txt Descricao gerar cartao virtual credito
    @iOSXCUITFindBy(accessibility = "generateVirtualCardDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/virtual_card_legend")
    private MobileElement txtGenerateVirtualCreditCardDescription;

    //Txt Titulo Diferencia cartao virtual credito
    @iOSXCUITFindBy(accessibility = "generateVirtualCardSubtitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/card_different")
    private MobileElement txtDifferenceVirtualCardTitle;

    //Txt informacao cartao virtual credito
    @iOSXCUITFindBy(accessibility = "InfoItemTitle")
    private List<MobileElement> listInfoVirtualCreditCardDescription;

    //ANDROID
    //Descricao Diferencial Cartao
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/use_account_balance")
    private MobileElement txtDescriptionDifferencialCardPayWithAccountBalance;

    //ANDROID
    //Descricao DIferencial Cartao
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/more_security_in_transactions")
    private MobileElement txtDescriptionDifferencialCardSecurity;

    //Btn Gerar Cartao Virtual credito
    @iOSXCUITFindBy(accessibility = "generateVirtualCardButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnGenerateVirtualCreditCard;

    //Titulo Componente Senha Transacional
    @iOSXCUITFindBy(accessibility = "Insira a senha do Meu Cartão Renner para ativar seu Cartão Virtual Meu Cartão")
    private MobileElement txtFillPasswordTitle;

    //Input Senha Transacional
    @iOSXCUITFindBy(accessibility = "passwordField")
    private MobileElement inputPasswordField;

    //MODAL Sucesso Ativacao Cartao Virtual
    //Img Sucesso Ativacao Cartao
    @iOSXCUITFindBy(accessibility = "image.alert.modal.image")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/icon")
    private MobileElement imgVirtualCreditCardActived;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtTitle")
    private MobileElement txtModalVirtualCreditCardActived;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.text")
    private MobileElement txtDescriptionModalCreditCardActived;

    @iOSXCUITFindBy(accessibility = "icnClose")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_close")
    private MobileElement btnCloseModal;

    //Tela visualizacao dados cartao virtual credito
    //Txt Nome Titular
    @iOSXCUITFindBy(accessibility = "labelTitle.cardName")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lblName")
    private MobileElement labelHolderName;

    //Valor Nome Titular
    @iOSXCUITFindBy(accessibility = "labelInformation.cardName")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/name")
    private MobileElement valueHolderName;

    //Txt Numero Cartao
    @iOSXCUITFindBy(accessibility = "labelTitle.cardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lblCardNumber")
    private MobileElement labelCardNumber;

    //Valor Numero Cartao
    @iOSXCUITFindBy(accessibility = "labelInformation.cardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardNumber")
    private MobileElement valueCardNumber;

    //Btn Copiar
    @iOSXCUITFindBy(accessibility = "Copiar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnCopyNumber")
    private MobileElement btnCopy;

    //Txt Data Vencimento
    @iOSXCUITFindBy(accessibility = "labelTitle.duedate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lblDueDate")
    private MobileElement labelCardDueDate;

    //Valor Data Vencimento
    @iOSXCUITFindBy(accessibility = "labelInformation.duedate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardDueDate")
    private MobileElement valueCardDueDate;

    //Txt cvv
    @iOSXCUITFindBy(accessibility = "labelTitle.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lblSecurityCode")
    private MobileElement labelCvv;

    //Valor Cvv
    @iOSXCUITFindBy(accessibility = "labelInformation.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/securityCode")
    private MobileElement valueCvv;

    //Valor expiracao cvv
    @iOSXCUITFindBy(accessibility = "labelExpiration.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cvvExpirationDate")
    private MobileElement valueCvvExpiration;

    //Btn Renovar Cvv
    @iOSXCUITFindBy(accessibility = "button.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnCVV")
    private MobileElement btnRenewCvv;

    //Titulo Modal Renovar CVV
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtRenewCvvModalTitle;

    //Descricao Modal Renovar CVV
    @iOSXCUITFindBy(accessibility = "alert.modal.textLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement descriptionRenewCvvModal;

    //Botao Confirmar Renovar CVV Modal
    @iOSXCUITFindBy(accessibility = "alert.modal.primaryButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sim, quero renovar o código!\")")
    private MobileElement btnConfirmRenewCvvModal;

    //switch Bloqueio Temporario
    @iOSXCUITFindBy(accessibility = "switch.block")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/temporaryLock")
    private MobileElement btnTemporaryBlock;

    //Titulo Modal Bloqueio
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Bloqueio temporário\")")
    private MobileElement txtBLockCardModalTitle;

    //Descricao Modal Bloqueio
    @iOSXCUITFindBy(accessibility = "alert.modal.textLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement descriptionBlockCardModal;

    //Botao Bloquear
    @iOSXCUITFindBy(accessibility = "alert.modal.secondaryButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Quero bloquear\")")
    private MobileElement btnBLockCardModal;

    //Switch Bloquear Temp.
    @iOSXCUITFindBy(accessibility = "switch.block")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/temporaryLock")
    private MobileElement btnSwitchBlock;

    //Tela Cartao Bloqueado
    @iOSXCUITFindBy(accessibility = "labelTitleNoteView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement descriptionVirtualCardBlocked;

    //Titulo Modal desbloqueio
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtUnblockCardModalTitle;

    //Descricao Modal Desbloqueio
    @iOSXCUITFindBy(accessibility = "alert.modal.textLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement descriptionUnblockCardModal;

    //Botao Desbloquear
    @iOSXCUITFindBy(accessibility = "alert.modal.secondaryButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ok, desbloquear cartão\")")
    private MobileElement btnUnbLockCardModal;

    @iOSXCUITFindBy(accessibility = "Excluir cartão virtual")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Excluir cartão virtual\")")
    private MobileElement deleteVirtualCardButton;

    //Modal Excluir Cartao
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement deleteVirtualCardTitleModal;

    @iOSXCUITFindBy(accessibility = "alert.modal.textLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement deleteVirtualCardDescription;

    @iOSXCUITFindBy(accessibility = "alert.modal.primaryButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Excluir\")")
    private MobileElement btnDeleteVirtualCard;

    private void waitActiveVirtualCreditCardScreenLoad() {
        waitUntilElementIsVisible(valueHolderName);
    }

    private void waitVirtualCreditCardActivedScreenLoad() {
        waitUntilElementIsVisible(labelHolderName);
        waitUntilElementIsVisible(btnSwitchBlock);
    }

    public void waitDeleteVirtualCardModalLoad() {
        waitUntilElementIsVisible(deleteVirtualCardTitleModal);
    }

    public Boolean isScreenTitleDisplayed() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(txtScreenTitle);
    }

    public Boolean isScreenTitleDisplayedMultiApp() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(txtScreenTitleMultiApp);
    }

    public Boolean isCardNameDisplayed() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(txtCardName);
    }

    public Boolean isCardNumberDisplayed() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(txtCardNumber);
    }

    public Boolean isGenerateVirtualCreditCardTitleDisplayed() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(txtGenerateVirtualCreditCardTitle);
    }

    public String getTextGenerateVirtualCreditCardTitle() {
        return txtGenerateVirtualCreditCardTitle.getText();
    }

    public String getTextSecuritycodeMultiApp() {
        return txtGenerateSecurityCode.getText();
    }

    public Boolean isGenerateVirtualCreditCardDescriptionDisplayed() {
        return isElementVisible(txtGenerateVirtualCreditCardDescription);
    }

    public String getTextGenerateVirtualCreditCardDescription() {
        return txtGenerateVirtualCreditCardDescription.getText();
    }

    public Boolean isDifferenceVirtualCardTitleDisplayed() {
        return isElementVisible(txtDifferenceVirtualCardTitle);
    }

    public Boolean isDifferencialCreditCardPayWithAccountBalanceDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(txtDescriptionDifferencialCardPayWithAccountBalance);
    }

    public Boolean isDifferencialCreditCardSecurityDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(txtDescriptionDifferencialCardSecurity);
    }

    public Boolean islInfoVirtualCreditCardDescriptionDisplayed() {
        waitActiveVirtualCreditCardScreenLoad();

        return !listInfoVirtualCreditCardDescription.isEmpty();
    }

    public Boolean isBtnGenerateVirtualCreditCard() {
        waitActiveVirtualCreditCardScreenLoad();

        return isElementVisible(btnGenerateVirtualCreditCard);
    }

    public void clickToGenerateVirtualCreditCard() {
        btnGenerateVirtualCreditCard.click();
    }

    public Boolean isPasswordPopUpTitleDisplayed() {
        return isElementVisible(txtFillPasswordTitle);
    }

    public void fillPasswordField() {
        waitUntilElementIsVisible(inputPasswordField);
        //TODO Refatorar e melhorar esse codigo no proximo PR
        driver.getKeyboard().sendKeys(SENHA_TRANSACIONAL);
        driver.getKeyboard().sendKeys(SENHA_TRANSACIONAL);
        driver.getKeyboard().sendKeys(SENHA_TRANSACIONAL);
        driver.getKeyboard().sendKeys(SENHA_TRANSACIONAL);
    }

    public Boolean isLabelHolderNameDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(labelHolderName);
    }

    public Boolean isValueHolderNameDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(valueHolderName);
    }

    public String getHolderName() {
        return valueHolderName.getText();
    }

    public Boolean islabelCardNumberDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(labelCardNumber);
    }

    public Boolean isValueCardNumberDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(valueCardNumber);
    }

    public String getCardNumber() {
        return valueCardNumber.getText();
    }

    public Boolean isBtnCopyDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(btnCopy);
    }

    public void clickCopyButton() {
        btnCopy.click();
    }

    public Boolean islabelCardDueDateDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(labelCardDueDate);
    }

    public Boolean isValueCardDueDateDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(valueCardDueDate);
    }

    public String getCardDueDate() {
        return valueCardDueDate.getText();
    }

    public Boolean isLabelCvvDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(labelCvv);
    }

    public Boolean isValueCvvDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(valueCvv);
    }

    public String getCvvNumber() {
        return valueCvv.getText();
    }

    public Boolean isValueCvvExpirationDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(valueCvvExpiration);
    }

    public Boolean isBtnRenewCvvDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(btnRenewCvv);
    }

    public void clickToRenewCVV() {
        btnRenewCvv.click();
    }

    public Boolean isBtnTemporaryBlockDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(btnTemporaryBlock);
    }

    public void clickSwitchBlockUnblockVirtualCard() {
        btnTemporaryBlock.click();
    }

    public Boolean isTitleBlockCardModalDisplayed() {
        return isElementVisible(txtBLockCardModalTitle);
    }

    public String getTitleBlockCardModal() {
        return txtBLockCardModalTitle.getText();
    }

    public Boolean isDescriptionBlockCardModalDisplayed() {
        return isElementVisible(descriptionBlockCardModal);
    }

    public String getDescriptionBlockModal() {
        return descriptionBlockCardModal.getText();
    }

    public Boolean isBtnBlockCardModalDisplayed() {
        return isElementVisible(btnBLockCardModal);
    }

    public void clickBlockCardModal() {
        btnBLockCardModal.click();
    }

    public Boolean isBtnSwitchBlockDisplayed() {
        waitVirtualCreditCardActivedScreenLoad();

        return isElementVisible(btnSwitchBlock);
    }

    public Boolean isDescriptionBLockedCardDisplayed() {
        return descriptionVirtualCardBlocked.isEnabled();
    }

    public String getDescriptionBlockedCard() {
        return descriptionVirtualCardBlocked.getText();
    }

    public void clickHiddenButton() {
        btnHidden.click();
    }

    public Boolean isTitleUnblockCardModalDisplayed() {
        return isElementVisible(txtUnblockCardModalTitle);
    }

    public String getTitleUnbblockCardModal() {
        return txtUnblockCardModalTitle.getText();
    }

    public Boolean isDescriptionUnblockCardModalDisplayed() {
        return isElementVisible(descriptionUnblockCardModal);
    }

    public String getDescriptionUnblockCardModal() {
        return descriptionUnblockCardModal.getText();
    }

    public void clickUnblockCardModal() {
        btnUnbLockCardModal.click();
    }

    public Boolean isImgVirtualCreditCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return imgVirtualCreditCardActived.isEnabled();
    }

    public Boolean isModalVirtualCreditCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return isElementVisible(txtModalVirtualCreditCardActived);
    }

    public Boolean isModalDescriptionVirtualCreditCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return isElementVisible(txtDescriptionModalCreditCardActived);
    }

    public void clickToCloseModal() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);
        btnCloseModal.click();
    }

    public String getTextModalTitle() {
        return txtModalVirtualCreditCardActived.getText();
    }

    public String getTextModalDescription() {
        return txtDescriptionModalCreditCardActived.getText();
    }

    public Boolean isRenewCvvModalTitleDisplayed() {
        return isElementVisible(txtRenewCvvModalTitle);
    }

    public String getRenewCvvModalTitle() {
        return txtRenewCvvModalTitle.getText();
    }

    public Boolean isDescriptionRenewCvvModalDisplayed() {
        return isElementVisible(descriptionRenewCvvModal);
    }

    public String getDescriptionRenewCvv() {
        return descriptionRenewCvvModal.getText();
    }

    public void confirmRenewCvv() {
        btnConfirmRenewCvvModal.click();
    }

    public void clickToDeleteVirtualCard() {
        waitDeleteVirtualCardModalLoad();
        deleteVirtualCardButton.click();
    }

    public Boolean isDeleteVirtualCardModalTitleDisplayed() {
        waitDeleteVirtualCardModalLoad();

        return deleteVirtualCardTitleModal.isDisplayed();
    }

    public Boolean isDeleteVirtualCardModalDescriptionDisplayed() {
        waitDeleteVirtualCardModalLoad();

        return deleteVirtualCardDescription.isDisplayed();
    }

    public String getDeleteVirtualCardDescriptionText() {
        waitDeleteVirtualCardModalLoad();

        return deleteVirtualCardDescription.getText();
    }

    public String getDeleteVirtualCardModalTitle() {
        waitDeleteVirtualCardModalLoad();

        return deleteVirtualCardTitleModal.getText();
    }

    public void clickToConfirmDeleteVirtualCard() {
        waitDeleteVirtualCardModalLoad();
        btnDeleteVirtualCard.click();
    }
}
