package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class WelcomeScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Oba! Agora você é Orbi Bank!'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_password_creation_title")
    private MobileElement lbTitlePasswordCreated;

    @iOSXCUITFindBy(iOSNsPredicate = "value = 'Senha alterada com sucesso!'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Senha alterada com sucesso!\")")
    private MobileElement lbTitlePasswordChanged;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Acessar conta'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnAcessarConta;

    public boolean validateTitleOfWelcomeScreen() {
        waitUntilElementIsVisible(lbTitlePasswordCreated);

        return isElementVisible(lbTitlePasswordCreated);
    }

    public boolean validateTitleOfPasswordChangedSuccess() {
        return isElementVisible(lbTitlePasswordChanged);
    }

    public void clickBtnAcessarConta() {
        btnAcessarConta.click();
    }
}
