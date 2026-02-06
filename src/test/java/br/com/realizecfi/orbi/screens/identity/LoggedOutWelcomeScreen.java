package br.com.realizecfi.orbi.screens.identity;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class LoggedOutWelcomeScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Abra sua conta gratuitamente e conheça todos os benefícios que Orbi Bank oferece!'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_welcome_title")
    private MobileElement lblWelcomeInOrbiBank;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement lblWelcomeTitleInOrbiBank;

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Já tenho conta'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Já tenho conta\")")
    private MobileElement btnHaveAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Quero abrir uma conta'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Quero abrir uma conta\")")
    private MobileElement btnCreatAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Atenção!\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement lblInviteScreen;

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Já tenho cartão!'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Já tenho cartão!\")")
    private MobileElement btnCheckInvite;

    @iOSXCUITFindBy(iOSNsPredicate = "label = 'Pular'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Pular\")")
    private MobileElement btnSkip;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Oba! Legal\")")
    private MobileElement btnObaLegal;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Adorei! Conta mais\")")
    private MobileElement btnAdoreiContaMais;

    public boolean validateWelcomeScreen() {
        waitUntilElementIsVisible(lblWelcomeInOrbiBank);

        return isElementVisible(lblWelcomeInOrbiBank);
    }

    public boolean validateWelcomeTitleScreen() {
        waitUntilElementIsVisible(lblWelcomeTitleInOrbiBank);

        return isElementVisible(lblWelcomeTitleInOrbiBank);
    }

    public void setBtnSkip() {
        waitUntilElementIsClickable(btnSkip).click();
    }

    public void setBtnObaLegal() {
        waitUntilElementIsClickable(btnObaLegal).click();
    }

    public void setBtnAdoreiContaMais() {
        waitUntilElementIsClickable(btnAdoreiContaMais).click();
    }

    public void setBtnCreatAccount() {
        if (platformNameIsIos()) {
            waitUntilElementIsVisible(lblWelcomeInOrbiBank);
        }

        waitUntilElementIsClickable(btnCreatAccount).click();
    }

    public void verifyInviteScreen() {
        if (platformNameIsIos()) {
            waitUntilElementIsVisible(lblWelcomeInOrbiBank);
        }

        btnCheckInvite.click();
    }

    public void setBtnHaveAccount() {
        waitUntilElementIsVisible(lblWelcomeInOrbiBank);
        btnHaveAccount.click();
    }
}
