package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class SecurityTokenScreen extends BaseScreen {

    //texto token de segurança
    @iOSXCUITFindBy(className = "successTitleLabel")
    private MobileElement txtSecurityToken;

    //descrição token de segurança
    @iOSXCUITFindBy(className = "successMsgLabel")
    private MobileElement descriptionSecurityToken;

    //botao continuar
    @iOSXCUITFindBy(accessibility = "Continuar")
    private MobileElement btnContinue;

    private void waitSecurityTokenScreenLoad() {
        waitUntilElementIsVisible(txtSecurityToken);
        waitUntilElementIsVisible(btnContinue);
    }

    public Boolean isTxtSecurityTokenDisplayed() {
        return isElementVisible(txtSecurityToken); }

    public Boolean isDescriptionSecurityTokenDisplayed() {
        return isElementVisible(descriptionSecurityToken);
    }

    public Boolean isBtnContinueDisplayed() {
        waitSecurityTokenScreenLoad();

        return isElementVisible(btnContinue);
    }

    public void clickBtnContinue() {
        btnContinue.click(); }
}
