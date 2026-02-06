package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class TrustContactsScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement titleToolbar;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_title")
    private MobileElement titleTv;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement textTvSubtitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFavoritesTitle")
    private MobileElement titleDescription;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Adicionar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement addContact;

    @AndroidFindBy(xpath = "//*[@text='Chave Pix']")
    private MobileElement btnPixKey;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Dados bancários'")
    @AndroidFindBy(xpath = "//*[@text='Dados bancários']")
    private MobileElement btnBankData;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Cadastrar'")
    @AndroidFindBy(xpath = "//*[@text='Cadastrar']")
    private MobileElement btnRegister;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ok, entendido'")
    @AndroidFindBy(xpath = "//*[@text='Ok, entendido']")
    private MobileElement btnOk;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement sucessfullTittle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement sucessfullMessage;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'registerTrustedAccountContinueButton'")
    private MobileElement btnContinueTrustContact;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Contatos de confiança'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingContent_tvHeading")
    private MobileElement getValidadeHeadingTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'registeredAccountLimitHeaderInfoLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFavoritesTitle")
    private MobileElement getValidadeTextFavoritesTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cl_main")
    private MobileElement selectOneRegisteredAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemoptionRegisteredAccountlabelTitle'")
    @AndroidFindBy(xpath = "//*[@text='Contatos de confiança']")
    private MobileElement menuIconTrustContact;

    public String validateSucessfullTittle() {
        return sucessfullTittle.getText();
    }

    public String validateSucessfullMessage() {
        return sucessfullMessage.getText();
    }

    public MobileElement getSucessfullElement() {
        return sucessfullMessage;
    }

    public String validateTitle() {
        return titleToolbar.getText();
    }

    public String validateSubTitle() {
        return titleTv.getText();
    }

    public String validateText() {
        return titleDescription.getText();
    }

    public void clickAddContact() {
        waitUntilElementIsVisible(addContact);
        addContact.click();
    }

    public void clickPixKey() {
        btnPixKey.click();
    }

    public void clickBankData() {
        if (platformNameIsAndroid()) {
            btnBankData.click();
        } else {
            waitUntilElementIsVisible(btnBankData);
            btnBankData.click();
        }
    }

    public void clickBtnContinue() {
        btnContinue.click();
    }

    public void clickBtnRegister() {
        btnRegister.click();
    }

    public void waitConfirmPage() {
        waitUntilElementIsVisible(btnRegister);
        waitUntilElementIsClickable(btnRegister);
    }

    public void waitOkBtn() {
        waitUntilElementIsVisible(btnOk);
    }

    public void clickOkBtn() {
        btnOk.click();
    }

    public void verifyContinueTrustContactBtn() {
        btnContinueTrustContact.isDisplayed();
        Assert.assertTrue(btnContinueTrustContact.isEnabled());
    }

    public void continueAddContact() {
        btnContinueTrustContact.click();
    }

    public void clickOnTrustContact() {
        waitUntilElementIsClickable(menuIconTrustContact);
        menuIconTrustContact.click();
    }

    public String validadeHeadingTitle() {
        waitUntilElementIsVisible(getValidadeHeadingTitle);

        return getValidadeHeadingTitle.getText();
    }

    public String validadeTextFavoritesTitle() {
        waitUntilElementIsVisible(getValidadeTextFavoritesTitle);

        return getValidadeTextFavoritesTitle.getText();
    }

    public void clickOneRegisteredAccount() {
        waitUntilElementIsVisible(getValidadeTextFavoritesTitle);
        selectOneRegisteredAccount.click();
    }
}
