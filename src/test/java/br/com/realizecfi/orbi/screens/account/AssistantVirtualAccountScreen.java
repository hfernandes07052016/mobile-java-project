package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AssistantVirtualAccountScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "icnAlertHelp")
    @AndroidFindBy(accessibility = "Ajuda")
    private MobileElement btnHelp;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'faq_title_button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnChat;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ajuda'")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnComeBack;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Conta'")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnComeBackAccount;

    @iOSXCUITFindBy(accessibility = "Digite sua mensagem aqui")
    @AndroidFindBy(id = "msg-textarea")
    private MobileElement inputEnterYourMessage;

    public void clickOnBtnHelp() {
        waitUntilElementIsVisible(btnHelp);
        btnHelp.click();
    }

    public void openVirtualAssistant() {
        waitUntilElementIsVisible(btnChat);
        btnChat.click();
    }

    public void clickInComeBack() {
        waitUntilElementIsVisible(btnComeBack);
        btnComeBack.click();
    }

    public void clickInComeBackAccount() {
        waitUntilElementIsVisible(btnComeBackAccount);
        btnComeBackAccount.click();
    }

    public Boolean isInputEnterYourMessageVisible() {
        waitUntilElementIsVisible(inputEnterYourMessage);

        return isElementVisible(inputEnterYourMessage);
    }
}
