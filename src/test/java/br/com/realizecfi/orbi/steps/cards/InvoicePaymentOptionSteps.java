package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.base.util.DateTimeUtil;
import br.com.realizecfi.orbi.screens.cards.InvoicePaymentOptionScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.math.BigDecimal;
import java.text.ParseException;

public class InvoicePaymentOptionSteps {

    private static final String BILLET_DESCRIPTION_TXT = "O reconhecimento do pagamento "
            + "e a liberação do seu limite podem levar até 3 dias úteis.";

    private static final String INSTALLMENT_PLAN_DESCRIPTION_TXT = "Selecione a melhor opção "
             + "de parcelamento e pague com o saldo da conta ou boleto.";

    private InvoicePaymentOptionScreen invoicePaymentOptionScreen;
    private BFFUtil bffUtil;
    private DateTimeUtil dateTimeUtil;

    public InvoicePaymentOptionSteps() {
        invoicePaymentOptionScreen = new InvoicePaymentOptionScreen();
        bffUtil = new BFFUtil();
        dateTimeUtil = new DateTimeUtil();
    }

    @Entao("valido que a tela de opcao de pagamento da fatura foi carregada com sucesso")
    public void validoQueATelaDePagamentoDeFaturaFoiCarregadaComSucesso() {
        Assert.assertTrue(invoicePaymentOptionScreen.isInvoiceDueDateDisplayed());
        Assert.assertTrue(invoicePaymentOptionScreen.isInvoicePaymentValueDisplayed());
        Assert.assertTrue(invoicePaymentOptionScreen.isInvoicePaymentMininumValueDisplayed());
    }

    @Entao("valido que a opcao {string} esta visivel na tela")
    public void validoQueAOpcaoEstaVisivelNaTela(String paymentOption) throws Exception {
        if ("Gerar Boleto".equals(paymentOption)) {
            Assert.assertTrue(invoicePaymentOptionScreen.isBtnBilletDisplayed());
            Assert.assertEquals(paymentOption, invoicePaymentOptionScreen.getPaymentOptionBillet());
            Assert.assertTrue(invoicePaymentOptionScreen.isBilletOptionDescriptionDisplayed());
            Assert.assertEquals(BILLET_DESCRIPTION_TXT, invoicePaymentOptionScreen.getBilletOptinDescription());
        } else if ("Quero parcelar minha fatura ›".equals(paymentOption)) {
            Assert.assertTrue(invoicePaymentOptionScreen.isInstallmentPlanOptionDisplayed());
            Assert.assertEquals(paymentOption, invoicePaymentOptionScreen.getInstallmentPlanOption().replace(">", "›"));
            Assert.assertTrue(invoicePaymentOptionScreen.isInstallmentPlanDecriptionDisplayed());
            Assert.assertEquals(INSTALLMENT_PLAN_DESCRIPTION_TXT,
                    invoicePaymentOptionScreen.getInstallmentPlanDescription());
        } else {
            throw new Exception("Opcao de pagamento invalida");
        }
    }

    @Quando("clico na opcao {string} para abrir a tela de pagamento")
    public void clicoNaOpcaoParaAbrirATelaDePagamento(String paymentOption) throws Exception {
        invoicePaymentOptionScreen.clickPaymentOption(paymentOption);
    }

    @Entao("valido que o valor total da fatura fechada na tela de pagamento esta correto")
    public void validoQueOValorTotalDaFaturaFechadaNaTelaDePagamentoEstaCorreto() {
        BigDecimal valorTotalFatura = bffUtil.getResponseMonetaryValue("totalValue");
        String valorTotalFaturaFrontend = invoicePaymentOptionScreen.getInvoiceTotalValue();
        Assert.assertEquals("R$" + valorTotalFatura, valorTotalFaturaFrontend);
    }

    @Entao("valido que o valor de pagamento minino da fatura fechada na tela de pagamento esta correto esta correto")
    public void validoQueOValorDePagamentoMininoDaFaturaFechadaNaTelaDePagamentoEstaCorretoEstaCorreto() {
        String valorMinimoFaturaFechadaBackend = "Pagamento Mín R$"
                + bffUtil.getResponseMonetaryValue("minimumPaymentValue");
        String valorMinimoFaturaFechadaFrontend = invoicePaymentOptionScreen.getInvoiceMinimumValue();
        Assert.assertEquals(valorMinimoFaturaFechadaBackend, valorMinimoFaturaFechadaFrontend);
    }

    @Entao("valido que a data de vencimento da fatura fechada na tela de pagamento esta correta")
    public void validoQueADataDeVencimentoDaFaturaFechadaNaTelaDePagamentoEstaCorreta() throws ParseException {
        String dataFaturaFechadaBackend = bffUtil.getResponseStringValue("invoiceDueDate");
        String dataFormatada = dateTimeUtil.formatDateFromBackend(dataFaturaFechadaBackend);
        String dataFaturaFechadaFrontend = invoicePaymentOptionScreen.getInvoiceClosedDate();
        Assert.assertEquals("Vencimento " + dataFormatada, dataFaturaFechadaFrontend);
    }
}
