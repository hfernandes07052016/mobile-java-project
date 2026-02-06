package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class InvoiceViewScreen extends BaseScreen {

    // Titulo Fatura Aberta
    @iOSXCUITFindBy(accessibility = "lblCardTitle")
    private MobileElement invoiceViewTitle;

    @iOSXCUITFindBy(accessibility = "lblTotalValueTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceTotalValueTitle")
    private MobileElement txtInvoiceViewValueTotalTitle;

    // Valor Total Fatura Aberta.
    @iOSXCUITFindBy(accessibility = "lblTotalValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceResumeValue")
    private MobileElement txtInvoiceResumeValue;

    // Data Vencimento Fatura Aberta
    @iOSXCUITFindBy(accessibility = "lblDueDate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceDateValue")
    private MobileElement txtInvoiceResumeDate;

    // Titulo Fecha em
    @iOSXCUITFindBy(accessibility = "lblDueDateTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceDateTitle")
    private MobileElement txtInvoiceViewDateTitle;

    // Valor Saldo Fatura Anterior
    @iOSXCUITFindBy(accessibility = "lbllastInvoiceValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPreviousInvoiceBalanceValue")
    private MobileElement txtLastInvoiceValue;

    // Titulo do Valor Saldo Fatura Anterior
    @iOSXCUITFindBy(accessibility = "lbllastInvoiceTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPreviousInvoiceBalanceTitle")
    private MobileElement txtLastInvoiceTitle;

    // Valor Pagamento/Credito
    @iOSXCUITFindBy(accessibility = "lblpaymentCreditsValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPaymentsCreditsValue")
    private MobileElement txtPaymentCreditsValue;

    // Titulo  Valor Pagamento/Credito
    @iOSXCUITFindBy(accessibility = "lblpaymentCreditsTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPaymentsCreditsTitle")
    private MobileElement txtPaymentCreditsTitle;

    // Valor compras/debitos
    @iOSXCUITFindBy(accessibility = "lblpurchaseDebitsValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPurchasesDebitsValue")
    private MobileElement txtPurchaseDebitsValue;

    // Titulo Valor compras/debitos
    @iOSXCUITFindBy(accessibility = "lblpurchaseDebitsTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPurchasesDebitsTitle")
    private MobileElement txtPurchaseDebitsTitle;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow[1]"
            + "/XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeScrollView/XCUIElementTypeOther[1]"
            + "/XCUIElementTypeOther[2]/XCUIElementTypeOther")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstTransactionItem")
    private List<MobileElement> listTrasactionItens;

    // Botao Pagar Fatura
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Pagar fatura'")
    private MobileElement btnPayInvoiceView;

    public void waitLoadInvoiceViewScreen() {
        waitUntilElementIsVisible(invoiceViewTitle);
    }

    public void validateInvoiceViewValues() {
        waitLoadInvoiceViewScreen();
        Assert.assertTrue(txtInvoiceResumeValue.isDisplayed());
        Assert.assertTrue(txtInvoiceViewValueTotalTitle.isDisplayed());
        Assert.assertTrue(txtInvoiceResumeDate.isDisplayed());
        Assert.assertTrue(txtInvoiceViewDateTitle.isDisplayed());
        Assert.assertEquals(txtInvoiceViewDateTitle.getText(), "Fecha em");
    }

    public void validateInvoiceViewSummaryValues() {
        waitLoadInvoiceViewScreen();
        Assert.assertTrue(txtLastInvoiceValue.isDisplayed());
        Assert.assertTrue(txtPaymentCreditsValue.isDisplayed());
        Assert.assertTrue(txtPurchaseDebitsValue.isDisplayed());
    }

    public void validateInvoiceViewSummaryTitles() {
        Assert.assertTrue(txtLastInvoiceTitle.isDisplayed());
        Assert.assertEquals(txtLastInvoiceTitle.getText(), "Saldo da Fatura Anterior");
        Assert.assertTrue(txtPaymentCreditsTitle.isDisplayed());
        Assert.assertTrue(txtPaymentCreditsTitle.getText().contains("Pagamentos/Créditos"));
        Assert.assertTrue(txtPurchaseDebitsTitle.isDisplayed());
        Assert.assertTrue(txtPurchaseDebitsTitle.getText().contains("Compras/Débitos"));
    }

    public String getInvoiceOpenedValue() {
        waitLoadInvoiceViewScreen();

        return formatFrontendStringValue(txtInvoiceResumeValue.getText());
    }

    public String getInvoiceViewDueDate() {
        waitLoadInvoiceViewScreen();

        return formatFrontendStringValue(txtInvoiceResumeDate.getText());
    }

    public String getLastInvoiceValue() {
        waitLoadInvoiceViewScreen();

        return formatFrontendStringValue(txtLastInvoiceValue.getText());
    }

    public String getPaymentCreditsValue() {
        waitLoadInvoiceViewScreen();

        return formatFrontendStringValue(txtPaymentCreditsValue.getText());
    }

    public String getPurchaseDebitsValue() {
        waitLoadInvoiceViewScreen();

        return formatFrontendStringValue(txtPurchaseDebitsValue.getText());
    }

    public void validateInvoiceViewScreenTransactions() {
        waitLoadInvoiceViewScreen();
        Assert.assertTrue(listTrasactionItens.get(0).isDisplayed());
    }
}
