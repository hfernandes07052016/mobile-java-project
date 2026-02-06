package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class TransactionalPasswordScreen extends BaseScreen {

    private static final String SENHA_TRANSACIONAL = "1";

    //Texto de informacao de senha transacional
    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    private MobileElement txtPassword;

    //primeiro digito
    @iOSXCUITFindBy(className = "view.digit.0")
    private MobileElement firstDigit;

    //segundo digito
    @iOSXCUITFindBy(className = "view.digit.1")
    private MobileElement secondDigit;

    //terceiro digito
    @iOSXCUITFindBy(className = "view.digit.2")
    private MobileElement thirdDigit;

    //quarto digito
    @iOSXCUITFindBy(className = "view.digit.3")
    private MobileElement fourthDigit;

    public void enterPassword() {
        waitUntilElementIsVisible(fourthDigit);
        firstDigit.sendKeys(SENHA_TRANSACIONAL);
        secondDigit.sendKeys(SENHA_TRANSACIONAL);
        thirdDigit.sendKeys(SENHA_TRANSACIONAL);
        fourthDigit.sendKeys(SENHA_TRANSACIONAL);
    }

    public Boolean isTxtPasswordDisplayed() {
        return isElementVisible(txtPassword);
    }
}
