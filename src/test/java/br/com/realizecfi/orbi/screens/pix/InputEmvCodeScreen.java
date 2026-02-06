package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class InputEmvCodeScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Insira abaixo o código do QR code'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    public MobileElement tittle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Return'")
    public MobileElement returnKeyboard;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.normal(placeholder: \"Código\")'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    public MobileElement inputEmvField;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'paymentCopyPasteContinueButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    public MobileElement continueBtn;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Código inválido'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    public MobileElement invalidText;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    public MobileElement invalidFullText;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Ok, entendido'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    public MobileElement btnOkGotIt;

    public final String value = "value";

    public void fillWithInvalidEmv(String invalidEMV) {
        waitUntilElementIsVisible(tittle);
        waitUntilElementIsClickable(inputEmvField);
        inputEmvField.sendKeys(invalidEMV);
        tittle.click();

        if (platformNameIsIos()) {
            returnKeyboard.click();
        }
    }

    public void fillWithValidEmv(String validEMV) {
        waitUntilElementIsVisible(tittle);
        waitUntilElementIsClickable(inputEmvField);
        inputEmvField.sendKeys(validEMV);
        tittle.click();

        if (platformNameIsIos()) {
            returnKeyboard.click();
        }
    }

    public void continueQrPayment() {
        waitUntilElementIsClickable(continueBtn);
        continueBtn.click();
    }

    public String getTittle() {
        waitUntilElementIsVisible(invalidText);

        if (platformNameIsAndroid()) {
            return invalidText.getText();
        } else {
            return invalidText.getAttribute(value);
        }
    }

    public String getFullText() {
        if (platformNameIsAndroid()) {
            return invalidFullText.getText();
        } else {
            return invalidFullText.getAttribute(value);
        }
    }
}
