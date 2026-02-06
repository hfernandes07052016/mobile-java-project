package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class TransferPixKeyScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Escolha o tipo de chave'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement editText;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Transferir para esta chave'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonItem")
    private MobileElement buttonItem;
    
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private List<MobileElement> listKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private List<MobileElement> btnConfirm;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'manualTransferConfirmationConfirmButton'")
    private MobileElement btnConfirmTransaction;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'transferConfirmationConfirmButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnConfirmPixKeyTransaction;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private List<MobileElement> btnSeeReceipt;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odButon.secondary'")
    private MobileElement btnOpenReceipt;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.currency'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement editValue;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private List<MobileElement> iconDate;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.normal(placeholder: \"Descrição (opcional)\")'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement inputDescript;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'manualTransferConfirmationDestinationLabel'")
    private MobileElement manualConfirmationlabel;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'transferKeyTypeSelectionHeaderLabel'")
    private MobileElement headerLabel;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private List<MobileElement> inputKey;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.normal(placeholder: \"Insira aqui a chave Pix\")'")
    private MobileElement inputPixKey;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'manualTransferAmountContinueButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'transferAmountContinueButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinuePixKeyTransfer;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'button_toggle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgHideShowBalanceCardView")
    private MobileElement btnBalance;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular13'")
    private MobileElement labelBalance;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Confirme os dados da transferência'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement tlTittle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Para qual chave Pix você deseja transferir?'")
    private MobileElement whichKeyTittle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Confirme os dados da transferência'")
    private MobileElement tlTittleConfirmation;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Prontinho! Sua transferência foi enviada'")
    private MobileElement tlTittleDone;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'CPF/CNPJ'")
    private MobileElement cpfValue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Celular'")
    private MobileElement phoneValue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'E-mail'")
    private MobileElement emailValue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Chave aleatória'")
    private MobileElement evpValue;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvMessage")
    private MobileElement tvMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Conheça o Seguro Pix'")
    private MobileElement btnPixSecure;

    public void clickKeyEditText() {
        editText.click();
    }

    public void clickOnEvpKey() {
        if (platformNameIsAndroid()) {
            listKey.get(MathUtil.THREE).click();
        } else {
            waitUntilElementIsVisible(evpValue);
            evpValue.click();
        }
    }

    public void clickOnPhoneKey() {
        if (platformNameIsAndroid()) {
            listKey.get(2).click();
        } else {
            waitUntilElementIsVisible(phoneValue);
            phoneValue.click();
        }
    }

    public void clickOnEmailKey() {
        if (platformNameIsAndroid()) {
            listKey.get(1).click();
        } else {
            waitUntilElementIsVisible(emailValue);
            emailValue.click();
        }
    }

    public void clickOnCpfKey() {
        if (platformNameIsAndroid()) {
            listKey.get(0).click();
        } else {
            waitUntilElementIsVisible(cpfValue);
            cpfValue.click();
        }
    }

    public void insertKeyPix(String inputChaves) {
        if (platformNameIsAndroid()) {
            inputKey.get(1).sendKeys(inputChaves);
        } else {
            inputPixKey.sendKeys(inputChaves);
            headerLabel.click();
        }
    }

    public void clickButtonConfirm() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(btnConfirm.get(1));
            btnConfirm.get(1).click();
            waitUntilElementIsVisible(tvMessage);
        } else {
            waitUntilElementIsVisible(btnConfirmTransaction);
            btnConfirmTransaction.click();
            waitUntilElementIsVisible(tvMessage);
        }
    }

    public void clickButtonConfirmPixKeyTransaction() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(btnConfirm.get(1));
            btnConfirm.get(1).click();
            waitUntilElementIsVisible(tvMessage);
        } else {
            waitUntilElementIsVisible(btnConfirmPixKeyTransaction);
            btnConfirmPixKeyTransaction.click();
            waitUntilElementIsVisible(btnPixSecure);
        }
    }

    public void clickOnButtonSeeReceipt() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(btnSeeReceipt.get(1));
            btnSeeReceipt.get(1).click();
            waitUntilElementIsVisible(tvMessage);
        } else {
            waitUntilElementIsClickable(btnOpenReceipt);
            btnOpenReceipt.click();
            waitUntilElementIsVisible(tvMessage);
        }
    }

    public void clickOnIconDate() {
        iconDate.get(0).click();
    }

    public void clickButtonKey() {
        buttonItem.click();
    }

    public void insertValue(String valor) {
        waitUntilElementIsVisible(btnBalance);
        editValue.sendKeys(valor);
    }

    public void insertDescript(String descricao) {
        inputDescript.sendKeys(descricao);
    }

    public void clickManualConfirmationLabel() {
        manualConfirmationlabel.click();
    }

    public void clickOnButtonContinue() {
        if (platformNameIsAndroid()) {
            btnBalance.click();
        } else {
            btnBalance.click();
            labelBalance.click();
        }

        waitUntilElementIsVisible(btnContinue);
        btnContinue.click();
        waitUntilElementIsClickable(inputDescript);
    }

    public void clickOnButtonContinuePixKeyTransaction() {
        if (platformNameIsAndroid()) {
            btnBalance.click();
        } else {
            btnBalance.click();
            labelBalance.click();
        }

        waitUntilElementIsVisible(btnContinuePixKeyTransfer);
        btnContinuePixKeyTransfer.click();
        waitUntilElementIsClickable(inputDescript);
    }

    public void clickBtnContinue() {
        btnContinue.click();
    }

    public String getTittle() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(tlTittle);

            return tlTittle.getAttribute("content-desc");
        } else {
            waitUntilElementIsVisible(tlTittle);

            return tlTittle.getText();
        }
    }

    public String getWhichKeyTittle() {
        waitUntilElementIsVisible(whichKeyTittle);

        return whichKeyTittle.getText();
    }

    public MobileElement getDoneTittle() {
        return tlTittleDone;
    }

    public void setEditValue(MobileElement inputValor) {
        this.editValue = inputValor;
    }
}
