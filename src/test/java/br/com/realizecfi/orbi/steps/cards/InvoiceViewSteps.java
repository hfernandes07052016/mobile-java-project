package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.cards.InvoiceViewScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.math.BigDecimal;

public class InvoiceViewSteps {

    private static final String EXCHANGE_CODE_WITHOUT_SPACE = "R$";

    private InvoiceViewScreen invoiceViewScreen;
    private BFFUtil bffUtil;

    public InvoiceViewSteps() {
        invoiceViewScreen = new InvoiceViewScreen();
        bffUtil = new BFFUtil();
    }

    @Dado("valido que o valor da fatura aberta presente na tela de fatura esta correto")
    public void validoQueOValorDoLimiteDisponivelPresenteNaTelaPresenteNaHomeCartoesEstaCorreto() {
        BigDecimal valorFaturaAbertaBackend = bffUtil.getResponseMonetaryValue("totalValue");
        String valorFaturaAbertaFrontend = invoiceViewScreen.getInvoiceOpenedValue();
        Assert.assertEquals(EXCHANGE_CODE_WITHOUT_SPACE + valorFaturaAbertaBackend, valorFaturaAbertaFrontend);
    }

    @Entao("valido que a tela de fatura aberta foi carregada com sucesso")
    public void validoQueATelaDeFaturaAbertaFoiCarregadaComSucesso() {
        invoiceViewScreen.validateInvoiceViewValues();
        invoiceViewScreen.validateInvoiceViewSummaryValues();
        invoiceViewScreen.validateInvoiceViewSummaryTitles();
        invoiceViewScreen.validateInvoiceViewScreenTransactions();
    }

    @Entao("valido que a data do fechamento da fatura esta correta")
    public void validoQueADataDoFechamentoDaFaturaEstaCorreta() {
        String dataFaturaFechadaBackend = bffUtil.getResponseStringValue("displayDate");
        String dataFaturaFechadaFrontend = invoiceViewScreen.getInvoiceViewDueDate();
        Assert.assertEquals(dataFaturaFechadaBackend, dataFaturaFechadaFrontend);
    }

    @Entao("valido que o valor da fatura anterior esta correto")
    public void validoQueOValorDaFaturaAnteriorEstaCorreto() {
        BigDecimal valorFaturaAnteriorBack = bffUtil.getResponseMonetaryValue("summary.previousBalance");
        String valorFaturaAnteriorFront = invoiceViewScreen.getLastInvoiceValue();
        Assert.assertEquals(EXCHANGE_CODE_WITHOUT_SPACE + valorFaturaAnteriorBack, valorFaturaAnteriorFront);
    }

    @Entao("valido que o valor de Pagamentos-Creditos esta correto")
    public void validoQueOValorDePagamentosCreditosEstaCorreto() {
        BigDecimal valorPagCredBack = bffUtil.getResponseMonetaryValue("summary.paymentsAndCredits");
        String valorPagCredFront = invoiceViewScreen.getPaymentCreditsValue();
        Assert.assertEquals(EXCHANGE_CODE_WITHOUT_SPACE + valorPagCredBack, valorPagCredFront);
    }

    @Entao("valido que o valor de Compras-Debitos esta correto")
    public void validoQueOValorDeComprasDebitosEstaCorreto() {
        BigDecimal valorComprasDebitosBack = bffUtil.getResponseMonetaryValue("summary.purchasesAndDebits");
        String valorComprasDebitosFront = invoiceViewScreen.getPurchaseDebitsValue();
        Assert.assertEquals(EXCHANGE_CODE_WITHOUT_SPACE + valorComprasDebitosBack, valorComprasDebitosFront);
    }
}
