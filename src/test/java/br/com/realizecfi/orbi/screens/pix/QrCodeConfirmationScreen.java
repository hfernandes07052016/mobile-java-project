package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class QrCodeConfirmationScreen extends BaseScreen {

    public final String value = "value";

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirme os dados do seu pagamento'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    public MobileElement confirmationTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Prontinho! Seu pagamento foi enviado'")
    @AndroidFindBy(xpath = "//*[@text='Prontinho! Seu pagamento foi enviado']")
    public MobileElement donePaymentTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirmar'")
    @AndroidFindBy(xpath = "//*[@text='Confirmar']")
    public MobileElement btnContinueQrPayment;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvIdentifierLabel")
    public MobileElement identifierLabel;

    public String getConfirmationTittle() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(identifierLabel);

            return confirmationTitle.getText();
        } else {
            waitUntilElementIsVisible(confirmationTitle);

            return confirmationTitle.getAttribute(value);
        }
    }

    public String getPaymentConfirmation() {
        waitUntilElementIsVisible(donePaymentTitle);

        if (platformNameIsAndroid()) {
            return donePaymentTitle.getText();
        } else {
            return donePaymentTitle.getAttribute(value);
        }
    }

    public void confirmQrPayment() {
        btnContinueQrPayment.click();
    }
}
