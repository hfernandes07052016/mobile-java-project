package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class InvoiceInstallmentPlansPaymentsScreen extends BaseScreen {

    // Titulo Tela
    @iOSXCUITFindBy(accessibility = "labelTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtScreenTitle;

    // TXT Valor Entrada
    // P/ iOS o el. é o texto e valor do el.
    @iOSXCUITFindBy(accessibility = "labelDownpayment")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/downPayment")
    private MobileElement txtDownPayment;

    // Valor Primeira Parcela
    // P/ iOS o el. é o texto e valor do el.
    @iOSXCUITFindBy(accessibility = "labelInstallmentValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/installment")
    private MobileElement vlInstallment;

    // TXT Valor Original Fatura
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/originalValueTitle")
    private MobileElement txtOriginalValueTitle;

    // Valor Original Fatura
    // P/ iOS o el. é o texto e valor do el.
    @iOSXCUITFindBy(accessibility = "labelOriginalValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/originalValue")
    private MobileElement vlOriginalValue;

    // TXT Valor Total Fatura
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/totalValueTitle")
    private MobileElement txtOriginalValue;

    // Valor Total Fatura
    // P/ iOS o el. é o texto e valor do el.
    @iOSXCUITFindBy(accessibility = "labelValueWithInterests")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/totalValue")
    private MobileElement vlTotalValue;

    // Lista Plano de Parcelamento - Parcelas
    @iOSXCUITFindBy(accessibility = "installmentsView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/installment")
    private List<MobileElement> listInstallmentPlans;

    // Lista Valor Entrada + Parcela
    @iOSXCUITFindBy(accessibility = "labelEntry")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private List<MobileElement> listDownValueWithInstallPlanValue;

    // Lista Valor Total Opcao Parcelamento
    @iOSXCUITFindBy(accessibility = "labelTotalAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private List<MobileElement> listTotalValueWithInstallmentPlanValue;

    // Lista Radio Button selecao parcela
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='installmentsView']/XCUIElementTypeTable/XCUIElementTypeCell")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/radio")
    private List<MobileElement> listRadioButtonInstallmentPlan;

    // BTN Gerar Boleto
    @iOSXCUITFindBy(accessibility = "Gerar boleto")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnGenerateBillet;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(txtScreenTitle);
        waitUntilElementIsVisible(txtDownPayment);
    }

    public Boolean isScreenTitleDisplayed() {
        waitLoadScreen();

        return txtScreenTitle.isDisplayed();
    }

    public Boolean isDownPaymentTextDisplayed() {
        waitLoadScreen();

        return txtDownPayment.isDisplayed();
    }

    public String getDownPayment() {
        waitLoadScreen();

        return txtDownPayment.getText();
    }

    public Boolean isInstallmentValueDisplayed() {
        waitLoadScreen();

        return vlInstallment.isDisplayed();
    }

    public String getInstallmentValue() {
        waitLoadScreen();

        return vlInstallment.getText();
    }

    public Boolean isTxtOriginalValueTitleDisplayed() {
        waitLoadScreen();

        return txtOriginalValueTitle.isDisplayed();
    }

    public String getOriginalValue() {
        waitLoadScreen();

        return vlOriginalValue.getText();
    }

    public Boolean isOriginalValueDisplayed() {
        waitLoadScreen();

        return vlOriginalValue.isDisplayed();
    }

    public Boolean isTxtOriginalValueDisplayed() {
        waitLoadScreen();

        return txtOriginalValue.isDisplayed();
    }

    public Boolean isTotalValueDisplayed() {
        waitLoadScreen();

        return vlTotalValue.isDisplayed();
    }

    public String getTotalValue() {
        waitLoadScreen();

        return vlTotalValue.getText();
    }

    public Boolean isListInstallmentPlansEmpty() {
        waitLoadScreen();

        return listInstallmentPlans.isEmpty();
    }

    public Boolean isListDownValueWithInstallPlanValueEmpty() {
        waitLoadScreen();

        return listDownValueWithInstallPlanValue.isEmpty();
    }

    public String getFirstInstallmentPlan() {
        waitLoadScreen();

        return listDownValueWithInstallPlanValue.get(0).getText();
    }

    public Boolean isListTotalValueWithInstallmentPlanValueEmpty() {
        waitLoadScreen();

        return listTotalValueWithInstallmentPlanValue.isEmpty();
    }

    public String getFirstInstallmentPlanValue() {
        waitLoadScreen();

        return listTotalValueWithInstallmentPlanValue.get(0).getText();
    }

    public Boolean isBtnGenerateBilletDisplayed() {
        waitLoadScreen();

        return btnGenerateBillet.isDisplayed();
    }

    public void clickBtnGeneratedBillet() {
        btnGenerateBillet.click();
    }

    public void clickInstallmentPlanByIndex(int index) {
        waitLoadScreen();
        listRadioButtonInstallmentPlan.get(index).click();
    }
}
