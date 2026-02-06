package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class InvoiceClosedScreen extends BaseScreen {

    // Botao Baixar PDF
    @iOSXCUITFindBy(id = "icnReceipt")
    @AndroidFindBy(accessibility = "Recibo")
    private MobileElement btnDownloadPDFInvoice;

    // Validacao que o PDF foi baixado
    // iOS - Valida que o elemento nativo para salvar o pdf foi aberto
    // Android - Valida que o arquivo PDF foi aberto na tela
    @iOSXCUITFindBy(accessibility = "ActivityListView")
    @AndroidFindBy(id = "com.google.android.apps.docs:id/pdf_view")
    private MobileElement btnOptionSavePDF;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow[1]/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/"
            + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView/"
            + "XCUIElementTypeOther[1]/XCUIElementTypeOther[2]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstTransactionItem")
    private List<MobileElement> listTrasactionItens;

    @iOSXCUITFindBy(accessibility = "lblCardTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/viewInvoiceResume")
    private MobileElement blocoFaturaFechada;

    // Botao Pagar Fatura
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Pagar fatura'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnPayInvoiceClosed;

    // Valor Total Fatura Fech.
    @iOSXCUITFindBy(accessibility = "lblTotalValue")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceResumeValue")
    private MobileElement txtInvoiceClosedTotalValue;

    // Valor Pag. Minino Fatura Fechada
    @iOSXCUITFindBy(accessibility = "lblTotalValueDetail")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvMinimumPaymentValue")
    private MobileElement txtInvoiceClosedMinimumValue;

    // Data Vencimento Fatura Fechada
    @iOSXCUITFindBy(accessibility = "lblDueDate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceDateValue")
    private MobileElement txtInvoiceClosedDate;

    // Titulo Vencimento Fatura Fechada
    @iOSXCUITFindBy(accessibility = "lblDueDateTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceDateTitle")
    private MobileElement txtInvoiceClosedDateTitle;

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

    public void validateInvoiceClosedValues() {
        waitLoadInvoiceClosedScreen();
        Assert.assertTrue(txtInvoiceClosedTotalValue.isDisplayed());
        Assert.assertTrue(txtInvoiceClosedMinimumValue.isDisplayed());
        Assert.assertTrue(txtInvoiceClosedMinimumValue.getText().contains("Pagamento Mín. "));
        Assert.assertTrue(txtInvoiceClosedDate.isDisplayed());
        Assert.assertTrue(txtInvoiceClosedDateTitle.isDisplayed());
        Assert.assertEquals(txtInvoiceClosedDateTitle.getText(), "Vencimento");
    }

    public void validateBtnDownloadPDF() {
        waitLoadInvoiceClosedScreen();
        Assert.assertTrue(btnDownloadPDFInvoice.isDisplayed());
    }

    public void clickToDownloadPDFInvoice() {
        btnDownloadPDFInvoice.click();
    }

    public void validateSavePDFOption() {
        waitUntilElementIsVisible(btnOptionSavePDF);
        Assert.assertTrue(btnOptionSavePDF.isDisplayed());
    }

    public void validateInvoiceClosedScreenTransactions() {
        waitLoadInvoiceClosedScreen();
        Assert.assertTrue(listTrasactionItens.get(0).isDisplayed());
    }

    public void validateInvoiceClosedPayButton() {
        waitLoadInvoiceClosedScreen();
        Assert.assertTrue(btnPayInvoiceClosed.isDisplayed());
        Assert.assertEquals(btnPayInvoiceClosed.getText(), "Pagar fatura");
    }

    public void validateInvoiceClosedSummaryValues() {
        Assert.assertTrue(txtLastInvoiceValue.isDisplayed());
        Assert.assertTrue(txtPaymentCreditsValue.isDisplayed());
        Assert.assertTrue(txtPurchaseDebitsValue.isDisplayed());
    }

    public void validateInvoiceClosedSummaryTitles() {
        Assert.assertTrue(txtLastInvoiceTitle.isDisplayed());
        Assert.assertEquals(txtLastInvoiceTitle.getText(), "Saldo da Fatura Anterior");
        Assert.assertTrue(txtPaymentCreditsTitle.isDisplayed());
        Assert.assertTrue(txtPaymentCreditsTitle.getText().contains("Pagamentos/Créditos"));
        Assert.assertTrue(txtPurchaseDebitsTitle.isDisplayed());
        Assert.assertTrue(txtPurchaseDebitsTitle.getText().contains("Compras/Débitos"));
    }

    private void waitLoadInvoiceClosedScreen() {
        waitUntilElementIsVisible(blocoFaturaFechada);
        waitUntilElementIsVisible(btnDownloadPDFInvoice);
    }

    public String getInvoiceTotalValue() {
        waitLoadInvoiceClosedScreen();

        return formatFrontendStringValue(txtInvoiceClosedTotalValue.getText());
    }

    public String getInvoiceMinimumValue() {
        waitLoadInvoiceClosedScreen();

        return formatFrontendStringValue(txtInvoiceClosedMinimumValue.getText());
    }

    public String getInvoiceClosedDate() {
        waitLoadInvoiceClosedScreen();

        return txtInvoiceClosedDate.getText();
    }

    public String getLastInvoiceValue() {
        waitLoadInvoiceClosedScreen();

        return formatFrontendStringValue(txtLastInvoiceValue.getText());
    }

    public String getPaymentCreditsValue() {
        waitLoadInvoiceClosedScreen();

        return formatFrontendStringValue(txtPaymentCreditsValue.getText());
    }

    public String getPurchaseDebitsValue() {
        waitLoadInvoiceClosedScreen();

        return formatFrontendStringValue(txtPurchaseDebitsValue.getText());
    }

    public void clickOnPayInvoiceButton() {
        waitLoadInvoiceClosedScreen();
        btnPayInvoiceClosed.click();
    }
}
