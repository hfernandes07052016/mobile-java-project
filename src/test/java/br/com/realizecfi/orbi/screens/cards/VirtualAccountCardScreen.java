package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;
import org.openqa.selenium.Keys;

public class VirtualAccountCardScreen extends BaseScreen {

    static final String ANDROID = "Android";
    static final String PLATFORM = "platformName";

    // Cartao
    @iOSXCUITFindBy(accessibility = "imgLockedCard")
    private MobileElement iconCardLocked;

    @iOSXCUITFindBy(accessibility = "generateVirtualCardTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/virtual_card_title")
    private MobileElement txtGenerateVirtualCardTitle;

    // Info Cartao Gerado
    //desc nome do titular
    @iOSXCUITFindBy(accessibility = "labelTitle.cardName")
    private MobileElement txtTitleCardName;

    //nome do titular
    @iOSXCUITFindBy(accessibility = "labelInformation.cardName")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/name")
    private MobileElement txtOwnerName;

    //desc numero do cartao
    @iOSXCUITFindBy(accessibility = "labelTitle.cardNumber")
    private MobileElement txtTitleCardNumber;

    //numero do cartao
    @iOSXCUITFindBy(accessibility = "labelInformation.cardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardNumber")
    private MobileElement txtCardNumber;

    //botao Copiar
    @iOSXCUITFindBy(accessibility = "button.cardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnCopyNumber")
    private MobileElement btnCopyNumber;

    //des data vencimento
    @iOSXCUITFindBy(accessibility = "labelTitle.duedate")
    private MobileElement txtTitleDueDate;

    //data vencimento
    @iOSXCUITFindBy(accessibility = "labelInformation.duedate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardDueDate")
    private MobileElement txtCardDueDate;

    //desc codigo de seguranca
    @iOSXCUITFindBy(accessibility = "labelTitle.cvv")
    private MobileElement txtTitleCvv;

    //cvv
    @iOSXCUITFindBy(accessibility = "labelInformation.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/securityCode")
    private MobileElement txtCvvNumber;

    //botao renovar cvv
    @iOSXCUITFindBy(accessibility = "button.cvv")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnCVV")
    private MobileElement btnRenewCvv;

    // POP UP CONFIRMAR RENOVACAO CVV

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Tem certeza que deseja renovar o Código de Segurança?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtTitleRenewCvvPopUp;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ao renovar o seu Código de segurança, "
           + "será necessário inserir o novo número inclusive em sites e/ou apps onde "
           + "seu cartão foi cadastrado para efetuar compras recorrentes"
           + ", como assinatura de serviços ou compras parceladas.'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement txtDescriptionRenewCvvPopUp;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'Renovar Código de Segurança'`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/dynamicCVV")
    private MobileElement btnConfirmRenewCvvPopUP;

    @iOSXCUITFindBy(accessibility = "generateVirtualCardButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnAtivarCartao;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Utiliza o saldo da conta Orbi'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/use_account_balance")
    private MobileElement txtOrbiAccountDescription;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Mais segurança em suas transações'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/more_security_in_transactions")
    private MobileElement txtSecurityDescription;

    // Senha
    @iOSXCUITFindBy(accessibility = "Informe a senha do seu cartão")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtCardPasswordTitle;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == 'passwordField'`]"
            + "/XCUIElementTypeOther/XCUIElementTypeOther[1]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout"
            + "/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.view.ViewGroup/android.widget.HorizontalScrollView/android.view.ViewGroup/"
            + "android.widget.LinearLayout/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.EditText")
    private MobileElement passwordField01;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == 'passwordField'`]"
            + "/XCUIElementTypeOther/XCUIElementTypeOther[2]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout"
            + "/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.view.ViewGroup/android.widget.HorizontalScrollView/android.view.ViewGroup/"
            + "android.widget.LinearLayout/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.EditText")
    private MobileElement passwordField02;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == 'passwordField'`]"
            + "/XCUIElementTypeOther/XCUIElementTypeOther[3]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout"
            + "/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.view.ViewGroup/android.widget.HorizontalScrollView/android.view.ViewGroup/"
            + "android.widget.LinearLayout/android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.EditText")
    private MobileElement passwordField03;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == 'passwordField'`]"
            + "/XCUIElementTypeOther/XCUIElementTypeOther[1]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout"
            + "/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.view.ViewGroup/android.widget.HorizontalScrollView/android.view.ViewGroup/"
            + "android.widget.LinearLayout/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.EditText")
    private MobileElement passwordField04;

    // Modal ativacao sucesso
    @iOSXCUITFindBy(accessibility = "image.alert.modal.title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtTitle")
    private MobileElement txtCardActived;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.text")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessage")
    private MobileElement txCardActivedDescription;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.image")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/icon")
    private MobileElement imgVirtualCardActived;

    // TELA BLOQUEIO CARTAO

    @iOSXCUITFindBy(accessibility = "switch.block")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/temporaryLock")
    private MobileElement btnSwitchBlockVirtualCard;

    @iOSXCUITFindBy(accessibility = "Bloqueio temporário")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtTitlePopUpVirtualCardTemporaryBlock;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Bloquear']")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/lock")
    private MobileElement btnBLockVirtualCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Seu Cartão Virtual da "
            + "Conta está bloqueado por enquanto. Para utilizá-lo, desative o botão.']")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement txtDescriptionVirtualCardBlocked;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Ao bloquear o "
            + "Cartão Virtual da Conta, você não poderá utilizá-lo para realizar compras."
            + " O seu cartão físico continuará ativo.']")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement txtDescriptionVirtualCardTemporaryBlock;

    // TELA DESLOBQUEIO CARTAO

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Desbloquear Cartão Virtual da Conta']")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement txtTitlePopUpVirtualCardUnBlocked;

    @iOSXCUITFindBy(xpath = " //XCUIElementTypeStaticText[@name='Ao desbloquear o Cartão Virtual, "
            + "você poderá voltar a utilizá-lo para realizar compras.']")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private MobileElement txtDescriptionVirtualCardUnBlocked;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Desbloquear Cartão\"]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/unlock")
    private MobileElement btnUnblockVirtualCard;

    //Tela ativar cartao
    //titulo
    @iOSXCUITFindBy(accessibility = "generateVirtualCardTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/virtual_card_title")
    private MobileElement txtTitleactivateCard;

    //descricao
    @iOSXCUITFindBy(accessibility = "generateVirtualCardDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/virtual_card_legend")
    private MobileElement txtDescriptionActivateCard;

    //pergunta
    @iOSXCUITFindBy(accessibility = "generateVirtualCardSubtitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/card_different")
    private MobileElement txtSubtitleActivateCard;

    //texto seguranca
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Segurança em suas transações, através da renovação do CVV.'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/card_security_cvv")
    private MobileElement txtDescriptionSecurityCvv;

    //texto pos ativacao
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Depois de ativar, você já pode utilizar na mesma hora para fazer suas compras.'")
    private MobileElement txtDescriptionActivation;

    //botao ativar cartao
    @iOSXCUITFindBy(accessibility = "generateVirtualCardButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnActivateCard;

    //MODAL Sucesso Ativacao Cartao Virtual
    //Img Sucesso Ativacao Cartao
    @iOSXCUITFindBy(accessibility = "image.alert.modal.image")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/icon")
    private MobileElement imgVirtualCreditCardActived;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtTitle")
    private MobileElement txtModalVirtualCreditCardActived;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.text")
    private MobileElement txtDescriptionModalCardActived;

    @iOSXCUITFindBy(accessibility = "icnClose")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_close")
    private MobileElement btnClosModal;

    public Boolean isGenerateVirtualCardTitleDisplayed() {
        waitActivateCardScreenLoad();

        return isElementVisible(txtTitleactivateCard);
    }

    public String getTextGenerateVirtualCardTitle() {
        return txtTitleactivateCard.getText();
    }

    public Boolean isDescriptionActivateCardDisplayed() {
        waitActivateCardScreenLoad();

        return isElementVisible(txtDescriptionActivateCard);
    }

    public String getTextDescriptionActivateCard() {
        return txtDescriptionActivateCard.getText();
    }

    public Boolean isSubtitleActivateCardDisplayed() {
        waitActivateCardScreenLoad();

        return isElementVisible(txtSubtitleActivateCard);
    }

    public Boolean isDescriptionSecurityCvvDisplayed() {
        waitActivateCardScreenLoad();

        return isElementVisible(txtDescriptionSecurityCvv);
    }

    public Boolean isDescriptionActivationDisplayed() {
        waitActivateCardScreenLoad();

        return isElementVisible(txtDescriptionActivation);
    }

    public void clickToActivateCard() {
        btnActivateCard.click();
    }

    private void waitActivateCardScreenLoad() {
        waitUntilElementIsVisible(btnActivateCard);
    }

    private void waitLoadScreen() {
        //waitUntilElementIsVisible(txtGenerateVirtualCardTitle);
        waitUntilElementIsVisible(txtOwnerName);
    }

    private void waitTemporaryBlockCardPopUpLoad() {
        waitUntilElementIsVisible(txtTitlePopUpVirtualCardTemporaryBlock);
    }

    private void waitCardVirtualCardBlockedScreen() {
        waitUntilElementIsVisible(txtDescriptionVirtualCardBlocked);
    }

    private void waitCardVirtualUnblockPopUpLoad() {
        waitUntilElementIsVisible(txtTitlePopUpVirtualCardUnBlocked);
    }

    private void waitRenewCvvPopUpLoad() {
        waitUntilElementIsVisible(txtTitleRenewCvvPopUp);
    }

    public void validateCardPasswordTitle() {
        waitLoadScreen();
        Assert.assertTrue(txtCardPasswordTitle.isDisplayed());
    }

    public void fillPasswordField() {
        driver.getKeyboard().pressKey(Keys.NUMPAD1);
        tapOn(passwordField02);
        driver.getKeyboard().pressKey(Keys.NUMPAD1);
        tapOn(passwordField03);
        driver.getKeyboard().pressKey(Keys.NUMPAD1);
        tapOn(passwordField04);
        driver.getKeyboard().pressKey(Keys.NUMPAD1);
    }

    public Boolean isOwnerCardNameVisible() {
        waitLoadScreen();

        return isElementVisible(txtOwnerName);
    }

    public Boolean isTitleOwnerCardNameVisible() {
        return isElementVisible(txtTitleCardName);
    }

    public String getTextOwnerCardTitle() {
        return txtTitleCardName.getText();
    }

    public Boolean isCardNumberVisible() {
        waitLoadScreen();

        return isElementVisible(txtCardNumber);
    }

    public Boolean isTitleCardNumberVisible() {
        waitLoadScreen();

        return isElementVisible(txtTitleCardNumber);
    }

    public Boolean isCardDueDateVisible() {
        waitLoadScreen();

        return isElementVisible(txtCardDueDate);
    }

    public Boolean isTitleCardDueDateVisible() {
        waitLoadScreen();

        return isElementVisible(txtTitleDueDate);
    }

    public Boolean isCvvNumberVisible() {
        waitLoadScreen();

        return isElementVisible(txtCvvNumber);
    }

    public Boolean isTitleCvvNumberVisible() {
        waitLoadScreen();

        return isElementVisible(txtTitleCvv);
    }

    public Boolean isButtonCopyVisible() {
        waitLoadScreen();

        return isElementVisible(btnCopyNumber);
    }

    public Boolean isButtonRenewVisible() {
        waitLoadScreen();

        return isElementVisible(btnRenewCvv);
    }

    public Boolean isTemporaryBlockVisible() {
        waitLoadScreen();

        return isElementVisible(txtTitlePopUpVirtualCardTemporaryBlock);
    }

    public String getTemporaryBlockText() {
        return txtTitlePopUpVirtualCardTemporaryBlock.getText();
    }

    public Boolean isSwitchButtonVisible() {
        waitLoadScreen();

        return isElementVisible(btnSwitchBlockVirtualCard);
    }

    public String getCvvNumber() {
        waitLoadScreen();

        return txtCvvNumber.getText();
    }

    public void switchBlockUnblockVirtualCard() {
        waitLoadScreen();
        btnSwitchBlockVirtualCard.click();
    }

    public Boolean isSwitchBlockCardEnable() {
        // ANDROID PRECISA DO SCROLL ATE O ELEMENTO
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            scrollToElementyById("br.com.realizecfi.orbi.hml:id/temporaryLock");
        }

        Boolean isActived;

        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            // value == false o switch esta desativado - cartao desbloqueado
            // value == true o switch esta ativado - cartao bloqueado
            if (btnSwitchBlockVirtualCard.getAttribute("checked").equals("true")) {
                isActived = true;
            } else {
                isActived = false;
            }
        } else {
            // value == 0 o switch esta desativado - cartao desbloqueado
            // value == 1 o switch esta ativado - cartao bloqueado
            if (btnSwitchBlockVirtualCard.getAttribute("value").equals("1")) {
                isActived = true;
            } else {
                isActived = false;
            }
        }

        return isActived;
    }

    public void clickBlockVirtualCard() {
        waitTemporaryBlockCardPopUpLoad();
        btnBLockVirtualCard.click();
    }

    public void clickUnblockVirtualCard() {
        waitCardVirtualUnblockPopUpLoad();
        btnUnblockVirtualCard.click();
    }

    public String getDescriptionVirtualCardBlocked() {
        waitCardVirtualCardBlockedScreen();

        return txtDescriptionVirtualCardBlocked.getText();
    }

    public void waitVirtualCardUnblockPopUpLoad() {
        waitCardVirtualUnblockPopUpLoad();
    }

    public void waitVirtualCardBlockPopUpLoad() {
        waitTemporaryBlockCardPopUpLoad();
    }

    public String getTitleVirtualCardUnblockPopUp() {
        waitCardVirtualUnblockPopUpLoad();

        return txtTitlePopUpVirtualCardUnBlocked.getText();
    }

    public String getTitleVirtualCardBlockedPopUp() {
        waitTemporaryBlockCardPopUpLoad();

        return txtTitlePopUpVirtualCardTemporaryBlock.getText();
    }

    public String getDescriptionVirtualCardUnblockPopUp() {
        waitVirtualCardUnblockPopUpLoad();

        return txtDescriptionVirtualCardUnBlocked.getText();
    }

    public String getDescriptionVirtualCardTemporaryBlockPopUp() {
        waitTemporaryBlockCardPopUpLoad();

        return txtDescriptionVirtualCardTemporaryBlock.getText();
    }

    public void clickToCopyCardNumber() {
        waitLoadScreen();
        btnCopyNumber.click();
    }

    public void clickToRenewCvv() {
        waitLoadScreen();
        btnRenewCvv.click();
    }

    public String getTextTitleRenewCvvPopUp() {
        waitRenewCvvPopUpLoad();

        return txtTitleRenewCvvPopUp.getText();
    }

    public String getTextDescriptionRenewCvvPopUp() {
        waitRenewCvvPopUpLoad();

        return txtDescriptionRenewCvvPopUp.getText();
    }

    public void clickToRenewCvvPopUp() {
        waitRenewCvvPopUpLoad();
        btnConfirmRenewCvvPopUP.click();
    }

    public Boolean isImgVirtualCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return imgVirtualCreditCardActived.isEnabled();
    }

    public Boolean istModalVirtualCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return isElementVisible(txtModalVirtualCreditCardActived);
    }

    public Boolean istModalDescriptionVirtualCardActivedDisplayed() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);

        return isElementVisible(txtDescriptionModalCardActived);
    }

    public void clickToCloseModal() {
        waitUntilElementIsVisible(imgVirtualCreditCardActived);
        btnClosModal.click();
    }

    public String getTextModalTitle() {
        return txtCardActived.getText();
    }

    public String getTextModalDescription() {
        return txCardActivedDescription.getText();
    }
}
