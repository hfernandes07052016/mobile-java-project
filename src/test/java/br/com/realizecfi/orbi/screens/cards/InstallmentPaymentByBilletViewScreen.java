package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class InstallmentPaymentByBilletViewScreen extends BaseScreen {

    // Título
    @iOSXCUITFindBy (id = "labelBilletTitle")
    @AndroidFindBy(accessibility = "Boleto")
    private MobileElement txtTitle;

    // Valor de entrada
    @iOSXCUITFindBy (id = "labelHeadAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/down_payment_value")
    private MobileElement txtLabelHeadAmount;

    // Código do boleto
    @iOSXCUITFindBy (accessibility = "labelTitleSingleDetail_barcode")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_tvBarcode")
    private MobileElement txtBarCode;

    // Txt Parcelas
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_parcelas")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankParcel")
    private MobileElement txtInstallment;

    // Valor Valor Parcelas
    @iOSXCUITFindBy (accessibility = "labelValueCoupleDetail_parcelas")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankParcelValue")
    private MobileElement valueInstallment;

    // Txt Valor Original
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_valorOriginal")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankOriginalCount")
    private MobileElement txtOriginalValue;

    // Valor Valor Original
    @iOSXCUITFindBy(accessibility = "labelValueCoupleDetail_valorOriginal")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankOriginalValue")
    private MobileElement valueOriginalValue;

    // Txt Valor total c/ juros
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_valorTotalComJuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankAmount")
    private MobileElement txtValueWithInterests;

    // Valor total c/ juros
    @iOSXCUITFindBy (accessibility = "labelValueCoupleDetail_valorTotalComJuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankAmountValue")
    private MobileElement valueWithInterests;

    // Txt IOF
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_IOF")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankIOF")
    private MobileElement txtIof;

    // Valor IOF
    @iOSXCUITFindBy (accessibility = "labelValueCoupleDetail_IOF")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankIOFValue")
    private MobileElement valueIof;

    // Txt Juros ao mês
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_jurosMes")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankInterestMonth")
    private MobileElement txtInterestMonth;

    // Valor Juros ao mês
    @iOSXCUITFindBy (accessibility = "labelValueCoupleDetail_jurosMes")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankInterestMonthValue")
    private MobileElement valueInterestMonth;

    // TXT CET ao ano
    @iOSXCUITFindBy (accessibility = "labelTitleCoupleDetail_CET")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankCET")
    private MobileElement txtCetYear;

    // Valor CET ao ano
    @iOSXCUITFindBy (accessibility = "labelValueCoupleDetail_CET")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankCETValue")
    private MobileElement valueCetYear;

    // Mensagem
    @iOSXCUITFindBy (id = "labelTitleNoteView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement txtMessage;

    // Botão baixar fatura
    @iOSXCUITFindBy (id = "buttonDownloadPDF")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_btPdf")
    private MobileElement btnGeneratePDFBillet;

    // Botão copiar codigo
    @iOSXCUITFindBy (id = "buttonCopyBarcode")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/paymentBankSlip_btCopy")
    private MobileElement btnCopyBilletCode;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(btnGeneratePDFBillet);
        waitUntilElementIsVisible(btnCopyBilletCode);
    }

    public Boolean isScreenTitleDisplayed() {
        waitLoadScreen();

        return txtTitle.isDisplayed();
    }

    public Boolean isHeadAmountValueDisplayed() {
        waitLoadScreen();

        return txtLabelHeadAmount.isDisplayed();
    }

    public String getHeadAmountValue() {
        waitLoadScreen();

        return txtLabelHeadAmount.getText();
    }

    public Boolean isBarCodeDisplayed() {
        waitLoadScreen();

        return txtBarCode.isDisplayed();
    }

    public String getTxtBarCode() {
        waitLoadScreen();

        return txtBarCode.getText();
    }

    public Boolean isInstalmentDisplayed() {
        waitLoadScreen();

        return txtInstallment.isDisplayed();
    }

    public String getInstallmentValue() {
        waitLoadScreen();

        return valueInstallment.getText();
    }

    public Boolean isValueOriginalDisplayed() {
        waitLoadScreen();

        return txtOriginalValue.isDisplayed();
    }

    public String getValueOriginal() {
        waitLoadScreen();

        return valueOriginalValue.getText();
    }

    public Boolean isValueWithInterestsDisplayed() {
        waitLoadScreen();

        return txtValueWithInterests.isDisplayed();
    }

    public String getValueWithInterests() {
        waitLoadScreen();

        return valueWithInterests.getText();
    }

    public Boolean isIofDisplayed() {
        waitLoadScreen();

        return txtIof.isDisplayed();
    }

    public String getValueIof() {
        waitLoadScreen();

        return valueIof.getText();
    }

    public Boolean isInterestMonthDisplayed() {
        waitLoadScreen();

        return txtInterestMonth.isDisplayed();
    }

    public String getValueInterestMonth() {
        waitLoadScreen();

        return valueInterestMonth.getText();
    }

    public Boolean isCetYearDisplayed() {
        waitLoadScreen();

        return txtCetYear.isDisplayed();
    }

    public String getValueCetYear() {
        waitLoadScreen();

        return valueCetYear.getText();
    }

    public Boolean isMessageDisplayed() {
        waitLoadScreen();

        return txtMessage.isDisplayed();
    }

    public String getMessageText() {
        waitLoadScreen();

        return txtMessage.getText();
    }

    public Boolean isBtnGenerateDownloadAsPDFDisplayed() {
        waitLoadScreen();

        return btnGeneratePDFBillet.isDisplayed();
    }

    public Boolean isBtnCopyBilletCodeDisplayed() {
        waitLoadScreen();

        return btnCopyBilletCode.isDisplayed();
    }
}
