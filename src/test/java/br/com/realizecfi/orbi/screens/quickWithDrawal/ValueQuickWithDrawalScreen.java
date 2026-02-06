package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class ValueQuickWithDrawalScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "Avançar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnButton;

    @iOSXCUITFindBy(accessibility = "odTextField.currency")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement customEditText;

    @iOSXCUITFindBy(accessibility = "OK, entendi")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement btnOk;

    public void inputValueQuickWithdrawal(String valor) {
        waitUntilElementIsVisible(customEditText);
        inputText(customEditText, valor);
    }

    public void clickNext() {
        waitUntilElementIsVisible(btnButton);
        btnButton.click();
    }

    public void clickBottomSheet() {
        waitUntilElementIsVisible(btnOk);
        btnOk.click();
    }

    public void waitButtonNext() {
        waitUntilElementIsVisible(btnButton);
    }

    public Boolean isButtonNextEnabled() {
        waitButtonNext();

        return btnButton.isEnabled();
    }

    public Boolean isCustomEditTextDisplayed() {
        waitCustomEditText();

        return customEditText.isDisplayed();
    }

    public void waitCustomEditText() {
        waitUntilElementIsVisible(customEditText);
    }

    public void validateChoiceValueofLoan() {
        Assert.assertTrue(customEditText.isDisplayed());
        Assert.assertTrue(btnButton.isDisplayed());
    }
}
