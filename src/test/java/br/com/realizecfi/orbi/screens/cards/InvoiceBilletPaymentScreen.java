package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class InvoiceBilletPaymentScreen extends BaseScreen {

    private static final String BILLET_INFO_TXT = "No momento do pagamento deste "
           + "boleto será necessário digitar o valor exato que deseja pagar.";

    private static final String DOWNLOAD_TXT_BUTTON = "Baixar boleto em PDF";

    private static final String COPY_BAR_CODE_TXT_BUTTON = "Copiar código do boleto";

    // Titulo Tela Pagar Fatura
    @iOSXCUITFindBy(accessibility = "labelBilletTitle")
    private MobileElement txtBilletPaymentScreenTitle;

    // Titulo Valor Total

    @iOSXCUITFindBy(accessibility = "labelInvoiceTotalTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvTotalValueLabel")
    private MobileElement txtInvoiceTotalValueTitle;

    // Valor Total
    @iOSXCUITFindBy(accessibility = "labelInvoiceTotalAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvTotalValue")
    private MobileElement txtInvoiceTotalValue;

    // Pag. Minimo
    @iOSXCUITFindBy(accessibility = "labelInvoiceMinimumPayment")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvMinPayment")
    private MobileElement txtInvoiceMinimumValue;

    // Data Vencimento Fatura
    @iOSXCUITFindBy(accessibility = "labelInvoiceDueDate")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvDueDate")
    private MobileElement txtInvoiceDueDate;

    // Linha Digital Boleto
    @iOSXCUITFindBy(accessibility = "labelInvoiceBarcode")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvBarcode")
    private MobileElement txtInvoiceBarCode;

    // Obs Pag. Boleto
    @iOSXCUITFindBy(accessibility = "labelTitleNoteView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement txtBilletInfo;

    // Botao Baixar Boleto em PDF
    @iOSXCUITFindBy(accessibility = "buttonDownloadAction")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Baixar boleto em PDF\"]")
    private MobileElement btnDownloadBilletPdf;

    // Botao Copiar Codigo Boleto
    @iOSXCUITFindBy(accessibility = "buttonCopyBarcodeAction")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Copiar código do boleto\"]")
    private MobileElement btnCopyBilletBarCode;

    private void waitBilletPaymentLoadScreen() {
        waitUntilElementIsVisible(txtBilletPaymentScreenTitle);
    }

    public void validateBilletPaymentValueIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(txtInvoiceTotalValueTitle.isDisplayed());
        Assert.assertTrue(txtInvoiceTotalValue.isDisplayed());
    }

    public void validateBilletPaymentMininumValueIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(txtInvoiceMinimumValue.isDisplayed());
    }

    public void validateInvoiceDueDateIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(txtInvoiceDueDate.isDisplayed());
    }

    public void validateBilletBarCodeIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(txtInvoiceBarCode.isDisplayed());
    }

    public void validateBilletInfoNoteIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(txtBilletInfo.isDisplayed());
        Assert.assertEquals(txtBilletInfo.getText(), BILLET_INFO_TXT);
    }

    public void validateDownloadBilletButtonIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(btnDownloadBilletPdf.isDisplayed());
        Assert.assertEquals(btnDownloadBilletPdf.getText(), DOWNLOAD_TXT_BUTTON);
    }

    public void validateCopyBarCodeBilletButtonIsDisplayed() {
        waitBilletPaymentLoadScreen();
        Assert.assertTrue(btnCopyBilletBarCode.isDisplayed());
        Assert.assertEquals(btnCopyBilletBarCode.getText(), COPY_BAR_CODE_TXT_BUTTON);
    }

    public String getInvoiceTotalValue() {
        waitBilletPaymentLoadScreen();

        return formatFrontendStringValue(txtInvoiceTotalValue.getText());
    }

    public String getInvoiceMinimumValue() {
        waitBilletPaymentLoadScreen();

        return formatFrontendStringValue(txtInvoiceMinimumValue.getText());
    }

    public String getInvoiceDueDate() {
        waitBilletPaymentLoadScreen();

        return txtInvoiceDueDate.getText();
    }

    public String getBilletBarCode() {
        waitBilletPaymentLoadScreen();

        return txtInvoiceBarCode.getText();
    }
}
