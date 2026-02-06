package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class KeyTokenScreen extends BaseScreen {
    public final String continuar = "Continuar";

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement buttonContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Enviar novo código'")
    private MobileElement sendCodeLabel;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirmar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonItemConfirmToken")
    private MobileElement buttonConfirmToken;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement inputKey;

    public void clickButtonConfirmToken() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsClickable(buttonConfirmToken);
        } else {
            tapToCoordinate(MathUtil.ONE_HUNDRED_THIRTY_SIX, MathUtil.FOUR_HUNDRED_FIFTY);
            waitUntilElementIsClickable(buttonConfirmToken);
        }

        buttonConfirmToken.click();
    }

    public void waitSendCodeLabel() {
        waitUntilElementIsVisible(sendCodeLabel);
    }
}
