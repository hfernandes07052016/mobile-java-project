package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

public class FirstAccessScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_login_first_access")
    private MobileElement btnFirstAccess;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_continue")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Enviar e-mail\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_send_email")
    private MobileElement btnSendEmail;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Enviar SMS\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_send_sms")
    private MobileElement btnSendSms;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Continuar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Continuar\")")
    private MobileElement btnContineFirstAccess;

    public void clickFirstAccess() {
        waitUntilElementIsClickable(btnFirstAccess).click();
    }

    public void clickContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
    }

    public void clickContinueCodeScreen() {
        btnContineFirstAccess.click();
    }

    public void clickSendCode(String type) {
        if (Objects.equals(type, "EMAIL")) {
            wait.until(ExpectedConditions.elementToBeClickable(btnSendEmail)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(btnSendSms)).click();
        }
    }
}
