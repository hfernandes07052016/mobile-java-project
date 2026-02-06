package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.base.util.DateTimeUtil;
import br.com.realizecfi.orbi.screens.cards.InvoiceBilletPaymentScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.math.BigDecimal;
import java.text.ParseException;

public class InvoiceBilletPaymentSteps {

    private InvoiceBilletPaymentScreen invoiceBilletPaymentScreen;
    private BFFUtil bffUtil;
    private DateTimeUtil dateTimeUtil;

    public InvoiceBilletPaymentSteps() {
        invoiceBilletPaymentScreen = new InvoiceBilletPaymentScreen();
        bffUtil = new BFFUtil();
        dateTimeUtil = new DateTimeUtil();
    }

    @Entao("valido que a tela de pagamento da fatura por boleto foi carregada com sucesso")
    public void validoQueATelaDePagamentoDaFaturaFoiCarregadaComSucesso() {
        invoiceBilletPaymentScreen.validateBilletPaymentValueIsDisplayed();
        invoiceBilletPaymentScreen.validateBilletPaymentMininumValueIsDisplayed();
        invoiceBilletPaymentScreen.validateInvoiceDueDateIsDisplayed();
        invoiceBilletPaymentScreen.validateBilletBarCodeIsDisplayed();
        invoiceBilletPaymentScreen.validateBilletInfoNoteIsDisplayed();
        invoiceBilletPaymentScreen.validateDownloadBilletButtonIsDisplayed();
        invoiceBilletPaymentScreen.validateCopyBarCodeBilletButtonIsDisplayed();
    }

    @Entao("valido que o valor total da fatura fechada na tela do boleto gerado esta correto")
    public void validoQueOValorTotalDaFaturaFechadaNaTelaDoBoletoGeradoEstaCorreto() {
        BigDecimal valorTotalFatura = bffUtil.getResponseMonetaryValue("totalValue");
        String valorTotalFaturaFrontend = invoiceBilletPaymentScreen.getInvoiceTotalValue();
        Assert.assertEquals("R$" + valorTotalFatura, valorTotalFaturaFrontend);
    }

    @Entao("valido que valor de pagamento minimo da fatura fechada na tela do boleto gerado esta correto")
    public void validoQueValorDePagamentoMinimoDaFaturaFechadaNaTelaDoBoletoGeradoEstaCorreto() {
        String valorMinimoFaturaFechadaBackend = "Pagamento Mín R$"
                + bffUtil.getResponseMonetaryValue("minimumPaymentValue");
        String valorMinimoFaturaFechadaFront = invoiceBilletPaymentScreen.getInvoiceMinimumValue();
        Assert.assertEquals(valorMinimoFaturaFechadaBackend, valorMinimoFaturaFechadaFront);
    }

    @Entao("valido que a data de vencimento da fatura fechada na tela do boleto gerado esta correto")
    public void validoQueADataDeVencimentoDaFaturaFechadaNaTelaDoBoletoGeradoEstaCorreto() throws ParseException {
        String dataFaturaFechadaBackend = bffUtil.getResponseStringValue("invoiceDueDate");
        String dataFormatada = dateTimeUtil.formatDateFromBackend(dataFaturaFechadaBackend);
        String dataFaturaFechadaFront = invoiceBilletPaymentScreen.getInvoiceDueDate();
        Assert.assertEquals("Vencimento " + dataFormatada, dataFaturaFechadaFront);
    }

    @Entao("valido que a linha digital do boleto na tela do boleto gerado esta correta")
    public void validoQueALinhaDigitalDoBoletoNaTelaDoBoletoGeradoEstaCorreta() {
        String linhaDigitalBoletoBackend = bffUtil.getResponseStringValue("typableLine");
        String linhaDigitavelBoletoFrontend = invoiceBilletPaymentScreen.getBilletBarCode();
        Assert.assertEquals(linhaDigitalBoletoBackend, linhaDigitavelBoletoFrontend);
    }
}
