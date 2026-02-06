package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ActivateTokenScreen extends BaseScreen {

    //Titulo Ativar Token
    @iOSXCUITFindBy(accessibility = "Para continuar ative o seu Token de Segurança")
    private MobileElement activateToken;

    //Descricao Token
    @iOSXCUITFindBy(accessibility = "home.infoLabel.security")
    private MobileElement descriptionActivateToken;

    //Botao Ativar Token
    @iOSXCUITFindBy(accessibility = "home.button.primary")
    private MobileElement btnActivateToken;

    //Botao O que e Token?
    @iOSXCUITFindBy(accessibility = "home.button.secondary")
    private MobileElement btnWhatIsToken;

    private void waitActivateTokenScreenLoad() {
        waitUntilElementIsVisible(activateToken);
        waitUntilElementIsVisible(btnWhatIsToken);
    }

    public Boolean isTitleActivateTokenDisplayed() {
        return isElementVisible(activateToken); }

    public Boolean isDescriptionTokenDisplayed() {
        return isElementVisible(descriptionActivateToken); }

    public void clickActivateToken() {
        btnActivateToken.click(); }

    public Boolean isBtnWhatIsTokenDisplayed() {
        waitActivateTokenScreenLoad();

        return isElementVisible(btnWhatIsToken);
    }
}
