package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ChoiceOfInstallmentScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "installmentSelectionQWFirstInstallmentLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_first_installment")
    private MobileElement tvFisrtInstallment;

    // @iOSXCUITFindBy(accessibility = "installmentSelectionQWWarningNote")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement tvSubtitle;

    @iOSXCUITFindBy(accessibility = "Simular novamente")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_simulate_again")
    private MobileElement btnSimulateAgain;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement customEditText;

    @iOSXCUITFindBy(accessibility = "Avançar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_next")
    private MobileElement btnNext;

    @iOSXCUITFindBy(accessibility = "odLabel.regular12")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/text_input_end_icon")
    private MobileElement endIcon;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivClose")
    private MobileElement close;

    @iOSXCUITFindBy(accessibility = "odLabel.bold16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTitle")
    private MobileElement tvTitle;

    public Boolean isButtonSimulateAgainDisplayed() {
        return btnSimulateAgain.isDisplayed();
    }

    public Boolean isAlertMessageDisplayed() {
        return btnSimulateAgain.isDisplayed();
    }

    public void clickNext() {
        btnNext.click();
    }

    public void clickSimulateAgain() {
        btnSimulateAgain.click();
    }

    public void clickSelectinstallments() {
        endIcon.click();
    }

    public Boolean isFisrtInstallmentisDisplayed() {
        waitUntilElementIsVisible(tvFisrtInstallment);

        return tvFisrtInstallment.isDisplayed();
    }

    public Boolean isSelectNumberOfInstallmentsDisplayed() {
        waitUntilElementIsVisible(tvTitle);

        return tvTitle.isDisplayed();
    }
}
