package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class InvoicePaymentOptionScreen extends BaseScreen {

    private static final String PAYMENT_OPTION_BILLET = "Gerar Boleto";
    private static final String PAYMENT_OPTION_INSTALLMENT_PLANS = "Quero parcelar minha fatura ›";
    private static final String PAYMENT_OPTION_ACCOUNT_BALANCE = "Pagar com saldo da conta";

    // Titulo Tela Pagar Fatura
    @iOSXCUITFindBy(accessibility = "labelInvoicePaymentTitle")
    private MobileElement txtInvoicPaymentScreenTitle;

    // Titulo Valor Total
    @iOSXCUITFindBy(accessibility = "labelInvoiceTotalTitle")
    private MobileElement txtInvoiceTotalValueTitle;

    // Valor Total
    @iOSXCUITFindBy(accessibility = "labelInvoiceTotalAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentOptions_tvTotalValue")
    private MobileElement txtInvoiceTotalValue;

    // Pag. Minimo
    @iOSXCUITFindBy(accessibility = "labelInvoiceMinimumPayment")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentOptions_tvMinPayment")
    private MobileElement txtInvoiceMinimumValue;

    // Data Vencimento Fatura
    @iOSXCUITFindBy(accessibility = "labelInvoiceDueDate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentOptions_tvDueDate")
    private MobileElement txtInvoiceDueDate;

    // Opcao - Gerar Boleto
    @iOSXCUITFindBy(accessibility = "verticalMenuItemBILLETlabelTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement btnOpenBilletPage;

    // Descricao - Gerar Boleto
    @iOSXCUITFindBy(accessibility = "verticalMenuItemBILLETLabelDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/description")
    private MobileElement txtBilletDescription;

    // Opcao - Parcelar Fatura
    @iOSXCUITFindBy(accessibility = "Quero parcelar minha fatura ›")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/parcelTitle")
    private MobileElement btnInstallmentPlansPage;

    // Descricao - Parcelar Fatura
    @iOSXCUITFindBy(accessibility = "labelDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/parcelLegend")
    private MobileElement txtInstallmentPlanDescription;

    //Opcao Pagar Fatura Saldo Conta
    @iOSXCUITFindBy(accessibility = "verticalMenuItemBALANCElabelTitle")
    private MobileElement btnPayInvoiceByAccountBalance;

    public InvoicePaymentOptionScreen() {
    }

    private void waitInvoicePaymentLoadScreen() {
        waitUntilElementIsVisible(txtInvoicPaymentScreenTitle);
        waitUntilElementIsVisible(txtInvoiceTotalValue);
    }

    public Boolean isInvoicePaymentValueDisplayed() {
        waitInvoicePaymentLoadScreen();

        return txtInvoiceTotalValue.isDisplayed();
    }

    public Boolean isInvoicePaymentMininumValueDisplayed() {
        waitInvoicePaymentLoadScreen();

        return txtInvoiceMinimumValue.isDisplayed();
    }

    public Boolean isInvoiceDueDateDisplayed() {
        waitInvoicePaymentLoadScreen();

        return txtInvoiceDueDate.isDisplayed();
    }

    public String getBilletOptinDescription() {
        waitInvoicePaymentLoadScreen();

        return txtBilletDescription.getText();
    }

    public Boolean isBilletOptionDescriptionDisplayed() {
        waitInvoicePaymentLoadScreen();

        return txtBilletDescription.isDisplayed();
    }

    public Boolean isBtnBilletDisplayed() {
        waitInvoicePaymentLoadScreen();

        return btnOpenBilletPage.isDisplayed();
    }

    public void clickPaymentOption(String paymenteOption) throws Exception {
        waitInvoicePaymentLoadScreen();

        if (paymenteOption.equals(PAYMENT_OPTION_BILLET)) {
            Assert.assertTrue(btnOpenBilletPage.isDisplayed());
            btnOpenBilletPage.click();
        } else if (paymenteOption.equals(PAYMENT_OPTION_INSTALLMENT_PLANS)) {
            Assert.assertTrue(btnInstallmentPlansPage.isDisplayed());
            btnInstallmentPlansPage.click();
        } else if (paymenteOption.equals(PAYMENT_OPTION_ACCOUNT_BALANCE)) {
            Assert.assertTrue(btnPayInvoiceByAccountBalance.isDisplayed());
            btnPayInvoiceByAccountBalance.click();
        } else {
            throw new Exception("Informar opcao correta");
        }
    }

    public Boolean isInstallmentPlanOptionDisplayed() {
        waitInvoicePaymentLoadScreen();

        return btnInstallmentPlansPage.isDisplayed();
    }

    public String getInstallmentPlanOption() {
        waitInvoicePaymentLoadScreen();

        return btnInstallmentPlansPage.getText();
    }

    public String getPaymentOptionBillet() {
        waitInvoicePaymentLoadScreen();

        return btnOpenBilletPage.getText();
    }

    public Boolean isInstallmentPlanDecriptionDisplayed() {
        waitInvoicePaymentLoadScreen();

        return txtInstallmentPlanDescription.isDisplayed();
    }

    public String getInstallmentPlanDescription() {
        waitInvoicePaymentLoadScreen();

        return txtInstallmentPlanDescription.getText();
    }

    public String getInvoiceTotalValue() {
        waitInvoicePaymentLoadScreen();

        return formatFrontendStringValue(txtInvoiceTotalValue.getText());
    }

    public String getInvoiceMinimumValue() {
        waitInvoicePaymentLoadScreen();

        return formatFrontendStringValue(txtInvoiceMinimumValue.getText());
    }

    public String getInvoiceClosedDate() {
        waitInvoicePaymentLoadScreen();

        return txtInvoiceDueDate.getText();
    }
}
