package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.steps.commons.CommonsSteps;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.IOException;

public class SenhaOrbiScreen extends BaseScreen {
    private final CommonsSteps commonsSteps;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'insira sua senha Orbi Bank'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lbOrbiPasswordScreenTitle;

    @iOSXCUITFindBy(accessibility = "Esqueci minha senha")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Esqueci minha senha\")")
    private MobileElement btnEsqueciMinhaSenha;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Ok, criar nova senha'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ok, criar nova senha\")")
    private MobileElement btnCriarNovaSenha;

    public SenhaOrbiScreen() {
        commonsSteps = new CommonsSteps();
    }

    public boolean checkOrbiPasswordScreen() {
        return isElementVisible(lbOrbiPasswordScreenTitle, MathUtil.FIFTEEN);
    }

    public void checkDialogMessage(String message) {
        try {
            commonsSteps.verificoOTexto(message);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void clicarEsqueciMinhaSenha() {
        wait.until(ExpectedConditions.elementToBeClickable(btnEsqueciMinhaSenha)).click();
    }

    public void clicarCriarNovaSenha() {
        wait.until(ExpectedConditions.elementToBeClickable(btnCriarNovaSenha)).click();
    }
}
