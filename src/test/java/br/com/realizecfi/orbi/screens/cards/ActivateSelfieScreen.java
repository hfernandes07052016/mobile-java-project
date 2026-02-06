package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ActivateSelfieScreen extends BaseScreen {

    //Descricao autenticacao selfie
    @iOSXCUITFindBy(accessibility = "transactional.password.titleLabel")
    private MobileElement txtActivateSelfie;

    //Descricao selfie
    @iOSXCUITFindBy(accessibility = "transactional.password.msgLabel")
    private MobileElement descriptionSelfie;

    //Botao Autenticar minha senha
    @iOSXCUITFindBy(accessibility = "transactional.password.buttonOpenPassword")
    private MobileElement btnAuthPassoword;

    //cancelar
    @iOSXCUITFindBy(accessibility = "transactional.password.buttonCancel")
    private MobileElement btnCancel;

    private void waitAuthSelfieScreenLoad() {
        waitUntilElementIsVisible(txtActivateSelfie);
        waitUntilElementIsVisible(btnCancel);
    }

    public Boolean isTxtActivateSelfieDisplayed() {
        return isElementVisible(txtActivateSelfie);
    }

    public Boolean isTxtDescriptionSelfieDisplayed() {
        return isElementVisible(descriptionSelfie); }

    public void clickAuthPassword() {
        btnAuthPassoword.click(); }

    public Boolean isBtnCancelDisplayed() {
        waitAuthSelfieScreenLoad();

        return isElementVisible(btnCancel);
    }
}
