package br.com.realizecfi.orbi.screens.identity;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CpfScreen extends BaseScreen {

    private static final String HABILITADO = "habilitado";
    private static final String DESABILITADO = "desabilitado";

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Pra gente começar, qual é o seu CPF?'")
    @AndroidFindBy(accessibility = "Que bom ver você aqui! Por favor preencha seus dados para entrar")
    private MobileElement lbTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Pra gente começar, qual é o seu CPF?'")
    @AndroidFindBy(accessibility = "Pra gente começar, qual é o seu CPF?")
    private MobileElement lbTitleFirstAccess;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"odTextField.cpf\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"CPF\")")
    private MobileElement inputCPF;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'O CPF digitado é inválido'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/textinput_helper_text")
    private MobileElement lbCpfErrorMessage;

    @iOSXCUITFindBy(accessibility = "Continuar")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continuar\")")
    private MobileElement btnContinue;

    public boolean validateCpfScreen() {
        return isElementVisible(lbTitle);
    }

    public void inputCPF(String cpf) {
        inputText(inputCPF, cpf);
    }

    public void clickTheContinueButton() {
        btnContinue.click();
    }

    public boolean validateStatusContinueButton(String buttonStatus) {
        isDisplayed(btnContinue);
        btnContinue.click();
        waitForThePBarToBeInvisible();

        switch (buttonStatus) {
            case HABILITADO:
                return !isDisplayed(lbTitleFirstAccess);
            case DESABILITADO:
                return isDisplayed(lbTitleFirstAccess);
            default:
                throw new RuntimeException("Opção " + buttonStatus + " não encontrada");
        }
    }

    public boolean validateStatusContinueButtonFirstAccess(String buttonStatus) {
        isDisplayed(btnContinue);
        btnContinue.click();
        waitForThePBarToBeInvisible();

        switch (buttonStatus) {
            case HABILITADO:
                return !isDisplayed(lbTitleFirstAccess);
            case DESABILITADO:
                return isDisplayed(lbTitleFirstAccess);
            default:
                throw new IllegalArgumentException("Status do botão não reconhecido: " + buttonStatus);
        }
    }

    public boolean validatesErrorMessage(String msg) {
        if (" ".equals(msg)) {
            return lbCpfErrorMessage.getText().equals(msg);
        }

        return true;
    }
}
