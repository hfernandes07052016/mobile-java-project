package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AndroidFindBys;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class MyAvailableKeysScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.email'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement inputKeyField;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Pendente'")
    @AndroidFindBy(xpath = "//*[@text='Pendente']")
    private MobileElement pendingKey;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Validar Chave'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnValidateKey")
    private MobileElement btnValidateClaim;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'E-mail'")
    @AndroidFindBy(xpath = "//*[@text='E-mail']")
    private MobileElement btnFirstKey;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'ATIVO'")
    @AndroidFindBy(xpath = "//*[@text='ATIVO']")
    private MobileElement activeFlag;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemEmailLabelDescription'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnValidateKey")
    private MobileElement emailKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvChoosePixDescription")
    private MobileElement lbDescriptionPix;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvChoosePixTitle")
    private MobileElement lbTitleDescriptionKeyType;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenu")
    private List<MobileElement> keyTypeList;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'E-mail'")
    private MobileElement emailKeyBtn;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Celular'")
    private MobileElement phoneKeyBtn;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemCpflabelTitle'")
    private MobileElement cpfKeyOption;

    @AndroidFindBys({@AndroidBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenu")})
    private List<MobileElement> txtlistaTiposChaves;

    @AndroidFindBys({@AndroidBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")})
    private List<MobileElement> btnConfirmExclude;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnEstouCiente;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement tlInfoGerais;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonDeleteKey")
    private MobileElement btnDeleteKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement txInfoModal;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDocument")
    private MobileElement txDescriDocument;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBank")
    private MobileElement txDescriBank;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonRegisterKey;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Continuar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'return'")
    private MobileElement btnReturn;

    public void inputKeyValue(String keyValue) {
        waitUntilElementIsVisible(inputKeyField);
        inputKeyField.sendKeys(keyValue);
    }

    public void clickOnEvpKey() {
        keyTypeList.get(MathUtil.THREE).click();
    }

    public void clickOnPhoneKey() {
        if (platformNameIsAndroid()) {
            keyTypeList.get(1).click();
        } else {
            phoneKeyBtn.click();
        }
    }

    public void clickOnEmailKey() {
        if (platformNameIsAndroid()) {
            keyTypeList.get(2).click();
        } else {
            emailKeyBtn.click();
        }
    }

    public void clickOnCpfKey() {
        if (platformNameIsAndroid()) {
            keyTypeList.get(0).click();
        } else {
            cpfKeyOption.click();
        }
    }

    public void clickButtonContinue() {
        waitUntilElementIsClickable(buttonContinue);
        buttonContinue.click();
    }

    public void clickReturn() {
        btnReturn.click();
    }

    public void clickPendingKey() {
        pendingKey.click();
    }

    public void waitPendingKey() {
        waitUntilElementIsVisible(pendingKey);
    }

    public void validateClaim() {
        waitUntilElementIsVisible(btnValidateClaim);
        btnValidateClaim.click();
    }

    public void selectKey() {
        waitUntilElementIsVisible(btnFirstKey);
        btnFirstKey.click();
        activeFlag.isDisplayed();
    }
}
