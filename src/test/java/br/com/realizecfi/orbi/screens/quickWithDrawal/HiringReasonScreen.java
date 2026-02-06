package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HiringReasonScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "withdrawReasonQWDescriptionLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_know_you_better")
    private MobileElement knowYouBetter;

    @iOSXCUITFindBy(accessibility = "Pagar o cartão de crédito")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/option_pay_the_credit_card")
    private MobileElement payTheCreditCard;

    @iOSXCUITFindBy(accessibility = "Pular")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_skip")
    private MobileElement btnSkip;

    @iOSXCUITFindBy(accessibility = "Reformar a casa")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/option_reform_the_house")
    private MobileElement reformTheHouse;

    @iOSXCUITFindBy(accessibility = "Outros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/option_another_reason")
    private MobileElement anotherReason;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/textinput_helper_text")
    private MobileElement helperText;

    @iOSXCUITFindBy(accessibility = "Solucionar dívidas")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/option_settle_debts")
    private MobileElement optionSettleDebts;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_error_title")
    private MobileElement textTitle;

    @iOSXCUITFindBy(accessibility = "odTextField.normal(placeholder: \"Informe o motivo (opcional)\")")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement customEditiText;

    @iOSXCUITFindBy(accessibility = "Sair")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_ok_got_it")
    private MobileElement btnButton;

    @iOSXCUITFindBy(accessibility = "authorizedQWMessageLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_withdraw_approved_message")
    private MobileElement approvedMessage;

    public Boolean isPayTheCreditCard() {
        return payTheCreditCard.isDisplayed();
    }

    public Boolean isReformTheHouse() {
        return reformTheHouse.isDisplayed();
    }

    public Boolean isKnowYouBetter() {
        waitUntilElementIsVisible(knowYouBetter);

        return knowYouBetter.isDisplayed();
    }

    public Boolean isHelperText() {
        waitUntilElementIsVisible(helperText);

        return helperText.isDisplayed();
    }

    public void clickSkip() {
        waitUntilElementIsVisible(btnSkip);
        btnSkip.click();
    }

    public String textTitle() {
        waitUntilElementIsVisible(textTitle);

        return textTitle.getText();
    }

    public String textApprovedMessage() {
        waitUntilElementIsVisible(approvedMessage);

        return approvedMessage.getText();
    }

    public void clickoptionSettleDebts() {
        optionSettleDebts.click();
    }

    public void clickBtnButton() {
        waitUntilElementIsVisible(btnButton);
        btnButton.click();
    }

    public void clickAnotherReason() {
        waitUntilElementIsVisible(anotherReason);
        anotherReason.click();
    }

    public Boolean isEditiText() {
        waitUntilElementIsVisible(customEditiText);

        return customEditiText.isDisplayed();
    }
}
