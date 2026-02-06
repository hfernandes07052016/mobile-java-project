package br.com.realizecfi.orbi.screens.identity;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.commons.lang3.StringUtils;

public class LoginScreen extends BaseScreen {
    static final String SKIP_LINE = "\n";
    private static final String ACCOUNT_INFORMATION_TERMS = "Atualizamos os termos";

    @iOSXCUITFindBy(accessibility = "title_label_Qual é o seu CPF?")
    @AndroidFindBy(accessibility = "Que bom ver você aqui! Por favor preencha seus dados para entrar")
    private MobileElement lbTitle;

    @iOSXCUITFindBy(accessibility = "cpf_textfield")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"CPF\")")
    private MobileElement inputCpf;

    @iOSXCUITFindBy(accessibility = "odTextField.numeric(placeholder: \"\")")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Senha\")")
    private MobileElement inputPassword;

    @iOSXCUITFindBy(accessibility = "Continuar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_validate")
    private MobileElement btnContinuar;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Continuar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continuar\")")
    private MobileElement btnContinuarSenha;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"icnEyeClosed\"")
    @AndroidFindBy(accessibility = "Show password")
    private MobileElement icnEyeClosed;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Quero tentar de novo'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement btnTentarNovamente;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement errorTitleBox;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement errorMessageBox;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'icnClose'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgCloseBottomsheetError")
    private MobileElement closeErrorMessageBox;

    @iOSXCUITFindBy(id = "odButon.primary")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ok, entendido\")")
    private MobileElement btnPix;

    @iOSXCUITFindBy(id = "odButon.primary")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ok, entendi\")")
    private MobileElement btnAutomaticEarnings;

    @iOSXCUITFindBy(id = "odLabel.regular20")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtToolBar;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Poxa, não conseguimos criar sua conta'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement lblLoginError;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement textLoginError;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ok, até logo!'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnAteLogo;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonOkGotIt")
    private MobileElement btnAccountIncomeOk;

    public LoginScreen() {
    }

    public boolean checkLoginScreen() {
        return isElementVisible(lbTitle);
    }

    public void orbiLogin(String cpf) {
        inputText(inputCpf, cpf);
    }

    public void orbiLoginPassword(String password) {
        orbiLoginManual(password);
    }

    public void orbiLoginManual(String password) {
        waitUntilElementIsClickable(inputPassword);

        if (isElementVisible(icnEyeClosed, 0)) {
            icnEyeClosed.click();
        }

        if (platformNameIsIos()) {
            clearFieldIos(inputPassword, MathUtil.SIX);
            inputText(inputPassword, password);
        } else {
            inputPassword.clear();
            inputPassword.setValue(password);
        }

        btnContinuarSenha.click();
    }

    public void accountIncomeInformationScreen() {
        waitUntilElementIsVisible(btnAccountIncomeOk);

        if (presenceOfElementByTextContains(ACCOUNT_INFORMATION_TERMS)) {
            btnAccountIncomeOk.click();
        }
    }

    public boolean isVisibletxtToolBar() {
        return isElementVisible(txtToolBar);
    }

    public void automaticEarningsInformationScreen() {
        waitUntilElementIsVisible(txtToolBar);
        btnAutomaticEarnings.click();
    }

    public void pixInformationScreen() {
        waitUntilElementIsVisible(txtToolBar);
        btnPix.click();
    }

    public void clickTryAgain() {
        btnTentarNovamente.click();
    }

    public String validateErrorTitle() {
        waitUntilElementIsVisible(errorTitleBox);

        return errorTitleBox.getText().replace(StringUtils.CR, StringUtils.SPACE).replace(SKIP_LINE, StringUtils.SPACE);
    }

    public String validateErrorMessage() {
        waitUntilElementIsVisible(errorMessageBox);

        return errorMessageBox.getText().replace(StringUtils.CR, StringUtils.SPACE).replace(SKIP_LINE, StringUtils.SPACE);
    }

    public void closeErrorMessageBox() {
        closeErrorMessageBox.click();
    }

    public void clickContinueButton() {
        btnContinuarSenha.click();
    }

    public void getContentDescription(String text) {
        txtToolBar.getText().equals(text);
    }

    public String validateLblLoginError() {
        waitUntilElementIsVisible(lblLoginError);

        return lblLoginError.getText().replace(SKIP_LINE, StringUtils.SPACE);
    }

    public String validateTextLoginError() {
        waitUntilElementIsVisible(textLoginError);

        return textLoginError.getText().replace(SKIP_LINE, StringUtils.SPACE);
    }

    public void getBtnAteLogo() {
        waitUntilElementIsVisible(btnAteLogo);
        btnAteLogo.click();
    }
}
