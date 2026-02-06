package br.com.realizecfi.orbi.screens.identity;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class RecoveryPasswordScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeOther' AND name == 'view.digit.0'")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
    private List<MobileElement> fieldToken;

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeSecureTextField'")
    private MobileElement iosFieldToken;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Enviar código'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Enviar código\")")
    private MobileElement btnEnviarCodigo;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Não tenho mais acesso a esse número'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Não tenho mais acesso a esse número\")")
    private MobileElement btnNaoTemAcessoAoNum;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Voltar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Voltar\")")
    private MobileElement btnVoltarToken;

    @iOSXCUITFindBy(iOSNsPredicate = "label contains "
            + "'Enviaremos um código para criação de uma nova senha por sms para'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains"
            + "(\"Enviaremos um código para criação de uma nova senha por sms para\")")
    private MobileElement lblNumEnvToken;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS '0800 600 6601'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"0800 600 6601\")")
    private MobileElement lblSac0800;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Continuar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continuar\")")
    private MobileElement btnContinuar;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Voltar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"br.com.realizecfi.orbi.hml:id/toolbar\")"
            + ".childSelector(new UiSelector().className(\"android.widget.ImageButton\"))")
    private MobileElement btnVoltar;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Não recebeu?  Enviar um novo código em'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Não recebeu? Enviar um novo código em\")")
    private MobileElement lblEnviarUmNovoCodigoEm;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Ok, entendi'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Ok, entendi\")")
    private MobileElement btnOkEntendi;

    public boolean checkRecoveryPasswordScreen() {
        return isElementVisible(lblNumEnvToken);
    }

    public boolean checkNaoTenhoAcessoAoNum() {
        return isElementVisible(lblSac0800);
    }

    public void clicarOkEntendi() {
        waitUntilElementIsClickable(btnOkEntendi).click();
    }

    public void writeTokenAndContinue(String token) {
        wait.until(ExpectedConditions.visibilityOf(lblEnviarUmNovoCodigoEm));

        if (platformNameIsIos()) {
            fieldToken.get(0).click();
            iosFieldToken.sendKeys(token);
        } else {
            for (int i = 0; i < token.length(); i++) {
                fieldToken.get(i).click();
                driver.getKeyboard().sendKeys(String.valueOf(token.charAt(i)));
            }

            btnContinuar.click();
        }
    }

    public void clearToken() {
        if (platformNameIsIos()) {
            iosFieldToken.clear();
        } else {
            for (MobileElement element : fieldToken) {
                element.clear();
            }
        }
    }

    public void sendToken() {
        wait.until(ExpectedConditions.elementToBeClickable(btnEnviarCodigo)).click();
    }

    public void voltarPagina() {
        wait.until(ExpectedConditions.elementToBeClickable(btnVoltar)).click();
    }

    public void clicarNaoTenhoAcessoAoNum() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNaoTemAcessoAoNum)).click();
    }

    public void clicarTentarNovamente() {
        wait.until(ExpectedConditions.elementToBeClickable(btnVoltarToken)).click();
    }
}
