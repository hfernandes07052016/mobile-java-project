package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class CreateYourAccessPasswordScreen extends BaseScreen {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Vamos criar sua senha de acesso?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lbCreateYourPassword;

    @iOSXCUITFindBy(iOSNsPredicate = "value = 'Bora criar a senha'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lbCreateYourLetsCreatePassword;

    @iOSXCUITFindBy(iOSNsPredicate = "value = 'Insira uma senha de 6 dígitos'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Insira uma senha de 6 dígitos\")")
    private MobileElement inputPassword;

    @iOSXCUITFindBy(iOSNsPredicate = "value = 'Confirme sua senha'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Confirme sua senha\")")
    private MobileElement inputPasswordConfirmation;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Criar senha'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_create")
    private MobileElement btnCreatePassword;

    @iOSXCUITFindBy(accessibility = "A senha não preenche os requisitos mínimos")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement btnCreatePasswordError1;

    @iOSXCUITFindBy(accessibility = "Como criar uma senha segura")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement lbRules;

    @iOSXCUITFindBy(accessibility = "how_to_create_password_button_info")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_how_to_create")
    private MobileElement btnHowToCreate;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name = 'second_password_textfield'`]"
            + "/XCUIElementTypeOther/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/textinput_helper_text")
    private MobileElement lbTextInputHelper;

    @iOSXCUITFindBy(accessibility = "button_confirm")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnConfirm;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'icnEyeClosed'")
    private MobileElement icnEyeClosed;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Vamos criar uma nova senha para o seu cartão Orbi Bank'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lbMultipleCardPassword;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_description")
    private MobileElement txtMultipleCardPassword;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Como criar uma senha válida e segura'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Como criar uma senha válida e segura\")")
    private MobileElement btnHowToCreatePassword;

    @iOSXCUITFindBy(iOSNsPredicate = "type = 'XCUIElementTypeSecureTextField'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/od_password")
    private MobileElement inputMultipleCardPassword;

    @iOSXCUITFindBy(accessibility = "view.digit.0")
    private MobileElement firstDigit;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private List<MobileElement> firstDigitOfList;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'odButon.primary'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continuar\")")
    private MobileElement btnContinuarMultipleCardPassword;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ok, continuar\")")
    private MobileElement btnOkContinuarMultipleCardPassword;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Digite a senha novamente para confirmá-la'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lbMultipleCardPasswordConfirmationScreen;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odTvError")
    private MobileElement titleMultipleCardPasswordBottomsheetError;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odTvError")
    private MobileElement textMultipleCardPasswordBottomsheetError;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'odLabel.regular20'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_title")
    private MobileElement lbMultipleCardPasswordChangedScreen;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_description")
    private MobileElement textMultipleCardPasswordChangedScreen;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement lbMultipleCardSafePasswordModal;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'alert.modal.primaryButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnOkMultipleCardSafePasswordModal;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement textMultipleCardSafePasswordModal;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'odLabel.regular14'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odTvError")
    private MobileElement lbMultipleCardPasswordError;

    public boolean validateLbCreateYourPasswordScreen() {
        return isElementVisible(lbCreateYourPassword);
    }

    public void clickBtnHowToCreate() {
        btnHowToCreate.click();
    }

    public void inputPassword(String password) {
        if (platformNameIsIos()) {
            icnEyeClosed.click();
        }

        inputText(inputPassword, password);
    }

    public void inputPasswordConfirmation(String password) {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            icnEyeClosed.click();
        }

        inputText(inputPasswordConfirmation, password);
    }

    public void clickBtnCreatePassword() {
        btnCreatePassword.click();
    }

    public void closeModalRule() {
        btnCreatePasswordError1.click();
    }

    public void validateRules() {
        Assert.assertTrue(isDisplayed(lbRules));
    }

    public void validatePasswordLessThanSixDigits(String msg) {
        Assert.assertEquals(msg, lbTextInputHelper.getText());
    }

    public boolean validateStatusContinueButton(String buttonStatus) {
        btnCreatePassword.click();
        waitForThePBarToBeInvisible();

        switch (buttonStatus) {
            case "habilitado":
                return !isDisplayed(lbCreateYourPassword);
            case "desabilitado":
                return isDisplayed(lbCreateYourPassword);
            default:
                throw new RuntimeException("Opção " + buttonStatus + " não encontrada");
        }
    }

    public void clickTheConfirmButton() {
        btnConfirm.click();
    }

    public boolean validateBottomSheetPassWordInvalidrequirements() {
        return findElementByTextContains("Sua senha não segue nossas recomendações de segurança").isDisplayed();
    }

    public String validateTitileMultipleCardPassword() {
        waitUntilElementIsVisible(lbMultipleCardPassword);
        String text = lbMultipleCardPassword.getText();

        return text;
    }

    public void clickBtnHowToCreateMultipleCardPassword() {
        btnHowToCreatePassword.click();
    }

    public String validateTitleMultipleCardSafePasswordModal() {
        waitUntilElementIsVisible(lbMultipleCardSafePasswordModal);
        String text = lbMultipleCardSafePasswordModal.getText();

        return text;
    }

    public String validateTextMultipleCardSafePasswordModal() {
        String text = textMultipleCardSafePasswordModal.getText();

        return text;
    }

    public void clickBtnOkMultipleCardSafePasswordModal() {
        btnOkMultipleCardSafePasswordModal.click();
    }

    public void inputMultipleCardPassword(String password) {
        if (platformNameIsIos()) {
            inputText(inputMultipleCardPassword, password);
        } else {
            writeAndContinueAndroid(password);
        }
    }

    public void clickBtnContinuarMultipleCardPassword() {
        btnContinuarMultipleCardPassword.click();
    }

    public void clickBtnOkContinuarMultipleCardPasswordAndroid() {
        btnOkContinuarMultipleCardPassword.click();
    }

    public boolean validateLbMultipleCardPasswordConfirmationScreen() {
        return isElementVisible(lbMultipleCardPasswordConfirmationScreen);
    }

    public boolean validateLbMultipleCardPasswordChangedScreen() {
        return isElementVisible(lbMultipleCardPasswordChangedScreen);
    }

    public String validateLbMultipleCardsPasswordErrorAndroid() {
        isElementVisible(titleMultipleCardPasswordBottomsheetError);
        String text = textMultipleCardPasswordBottomsheetError.getText();

        return text;
    }

    public String validateLbMultipleCardsPasswordError() {
        isElementVisible(lbMultipleCardPasswordError);
        String text = lbMultipleCardPasswordError.getText();

        return text;
    }

    public void writeAndContinueIOS(String code) {
        new BaseScreen().writeCodeAndContinueIOS(code, firstDigit);
    }

    public void writeAndContinueAndroid(String code) {
        new BaseScreen().writeCodeAndContinueAndroid(code);
    }
}
