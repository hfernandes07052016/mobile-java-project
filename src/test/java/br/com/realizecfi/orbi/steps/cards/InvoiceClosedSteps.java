package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.cards.HomeCardsScreen;
import br.com.realizecfi.orbi.screens.cards.InvoiceClosedScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.math.BigDecimal;
import java.text.ParseException;

public class InvoiceClosedSteps {
    private static final String REAL = "R$";
    private HomeCardsScreen homeCardsScreen;
    private InvoiceClosedScreen invoiceClosedScreen;
    private BFFUtil bffUtil;

    public InvoiceClosedSteps() {
        homeCardsScreen = new HomeCardsScreen();
        invoiceClosedScreen = new InvoiceClosedScreen();
        bffUtil = new BFFUtil();
    }

    @Entao("valido que a tela de fatura fechada foi carregada com sucesso")
    public void validoQueATelaDeFaturaFechadaFoiCarregadaComSucesso() {
        invoiceClosedScreen.validateInvoiceClosedValues();
        invoiceClosedScreen.validateInvoiceClosedSummaryValues();
        invoiceClosedScreen.validateInvoiceClosedSummaryTitles();
        invoiceClosedScreen.validateInvoiceClosedScreenTransactions();
        invoiceClosedScreen.validateInvoiceClosedPayButton();
        invoiceClosedScreen.validateBtnDownloadPDF();
    }

    @Entao("valido que o valor da fatura fechada presente na tela de fatura esta correto")
    public void validoQueOValorDaFaturaFechadaPresenteNaTelaDeFaturaEstaCorreto() {
        BigDecimal valorFaturaFechadaBack = bffUtil.getResponseMonetaryValue("totalValue");
        String valorFaturaFechadaFrontend = invoiceClosedScreen.getInvoiceTotalValue();
        Assert.assertEquals(REAL + valorFaturaFechadaBack, valorFaturaFechadaFrontend);
    }

    @Entao("valido que o valor de pagamento minino da fatura fechada esta correto")
    public void validoQueOValorDePagamentoMininoEstaCorreto() {
        String valorMinimoFaturaFechadaBackend = "Pagamento Mín R$" + bffUtil.getResponseMonetaryValue("minimumPaymentValue");
        String valorMinimoFaturaFechadaFrontend = invoiceClosedScreen.getInvoiceMinimumValue();
        Assert.assertEquals(valorMinimoFaturaFechadaBackend, valorMinimoFaturaFechadaFrontend);
    }

    @Entao("valido que a data de vencimento da fatura fechada esta correta")
    public void validoQueADataDeVencimentoDaFaturaEstaCorreta() throws ParseException {
        String dataFaturaFechadaBackend = bffUtil.getResponseStringValue("displayDate");
        String dataFaturaFechadaFrontend = invoiceClosedScreen.getInvoiceClosedDate();
        Assert.assertEquals(dataFaturaFechadaBackend, dataFaturaFechadaFrontend);
    }

    @Entao("valido que o valor da fatura fechada anterior esta correto")
    public void validoQueOValorDaFaturaFechadaAnteriorEstaCorreto() {
        BigDecimal valorFaturaFechadaAnteriorBack = bffUtil.getResponseMonetaryValue("summary.previousBalance");
        String valorFaturaFechadaAnteriorFront = invoiceClosedScreen.getLastInvoiceValue();
        Assert.assertEquals(REAL + valorFaturaFechadaAnteriorBack, valorFaturaFechadaAnteriorFront);
    }

    @Entao("valido que o valor de Pagamentos-Creditos da fatura fechada esta correto")
    public void validoQueOValorDePagamentosCreditosDaFaturaFechadaEstaCorreto() {
        BigDecimal valorvalorPagCredBackBack = bffUtil.getResponseMonetaryValue("summary.previousPaymentsAndCredits");
        String valorPagCredBackFront = invoiceClosedScreen.getPaymentCreditsValue();
        Assert.assertEquals(REAL + valorvalorPagCredBackBack, valorPagCredBackFront);
    }

    @Entao("valido que o valor de Compras-Debitos da fatura fechada esta correto")
    public void validoQueOValorDeComprasDebitosDaFaturaFechadaEstaCorreto() {
        BigDecimal valorComprasDebitosBack = bffUtil.getResponseMonetaryValue("summary.purchasesAndDebits");
        String valorComprasDebitosFront = invoiceClosedScreen.getPurchaseDebitsValue();
        Assert.assertEquals(REAL + valorComprasDebitosBack, valorComprasDebitosFront);
    }

    @Quando("clico em pagar fatura")
    public void clicoEmPagarFatura() {
        invoiceClosedScreen.clickOnPayInvoiceButton();
    }

    @Quando("clico no botao para baixar o pdf da fatura")
    public void clicoNoBotaoParaBaixarOPdfDaFatura() {
        invoiceClosedScreen.clickToDownloadPDFInvoice();
    }

    @Entao("valido que a opcao para salvar o pdf foi carregada com sucesso")
    public void validoQueAOpcaoParaSalvarOPdfFoiCarregadaComSucesso() {
        invoiceClosedScreen.validateSavePDFOption();
    }
}
