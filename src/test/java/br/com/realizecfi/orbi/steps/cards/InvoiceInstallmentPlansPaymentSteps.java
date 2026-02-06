package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.screens.cards.InvoiceHistoryScreen;
import br.com.realizecfi.orbi.screens.cards.InvoiceInstallmentPlansPaymentsScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class InvoiceInstallmentPlansPaymentSteps {

    private static final String ANDROID = "Android";
    private static final String PLATFORM = "platformName";
    private static final String INSTALLMENT_FIRST_VALUE = "installments.installmentValue[0]";
    private static final String INSTALMENT_TOTAL_VALUE_WITH_INTEREST_FIRST = "installments.totalValueWithInterest[0]";

    private InvoiceInstallmentPlansPaymentsScreen invoiceInstallmentPlansPaymentsScreen;
    private InvoiceHistoryScreen invoiceHistoryScreen;
    private BFFUtil bffUtil;
    private BaseScreen baseScreen;

    public InvoiceInstallmentPlansPaymentSteps() {
        invoiceHistoryScreen = new InvoiceHistoryScreen();
        bffUtil = new BFFUtil();
        invoiceInstallmentPlansPaymentsScreen = new InvoiceInstallmentPlansPaymentsScreen();
        baseScreen = new BaseScreen();
    }

    @Entao("valido que a tela de opcoes de parcelamento foi carregada com sucesso")
    public void validoQueATelaDeOpcoesDeParcelamentoFoiCarregadaComSucesso() {
        // Necessita verificar se e Android ou iOS pois os sel. elementos sao diferentes nas duas plataformas
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isScreenTitleDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isDownPaymentTextDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isInstallmentValueDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isTxtOriginalValueTitleDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isOriginalValueDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isTxtOriginalValueDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isTotalValueDisplayed());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListInstallmentPlansEmpty());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListDownValueWithInstallPlanValueEmpty());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListTotalValueWithInstallmentPlanValueEmpty());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isBtnGenerateBilletDisplayed());
        } else {
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isScreenTitleDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isInstallmentValueDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isOriginalValueDisplayed());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isTotalValueDisplayed());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListInstallmentPlansEmpty());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListDownValueWithInstallPlanValueEmpty());
            Assert.assertFalse(invoiceInstallmentPlansPaymentsScreen.isListTotalValueWithInstallmentPlanValueEmpty());
            Assert.assertTrue(invoiceInstallmentPlansPaymentsScreen.isBtnGenerateBilletDisplayed());
        }
    }

    @Entao("valido que o valor da entrada esta correto")
    public void validoQueOValorDaEntradaEstaCorreto() {
        String valorEntradaBack = "Entrada de " + bffUtil.getResponseMonetaryValue(INSTALLMENT_FIRST_VALUE);
        String valorEntradaFront = invoiceInstallmentPlansPaymentsScreen.getDownPayment();
        Assert.assertEquals(valorEntradaBack, baseScreen.formatMonetaryStringFromIos(valorEntradaFront));
    }

    @Entao("valido que o valor da parcela esta correto")
    public void validoQueOValorDaParcelaEstaCorreto() {
        String valorParcelaBack = "+ 1x de " + bffUtil.getResponseMonetaryValue(INSTALLMENT_FIRST_VALUE);
        String valorParcelaFront = invoiceInstallmentPlansPaymentsScreen.getInstallmentValue();
        Assert.assertEquals(valorParcelaBack, baseScreen.formatMonetaryStringFromIos(valorParcelaFront));
    }

    @Entao("valido que o valor da segunda parcela esta correto")
    public void validoQueOValorDaSegundaParcelaEstaCorreto() {
        String valorParcelaBack = "+ 2x de R$ " + bffUtil.getResponseMonetaryValue("installments.installmentValue[1]");
        String valorParcelaFront = invoiceInstallmentPlansPaymentsScreen.getInstallmentValue();
        Assert.assertEquals(valorParcelaBack.replace(".", ","), valorParcelaFront);
    }

    @Entao("valido que o valor original da fatura esta correto")
    public void validoQueOValorOriginalDaFaturaEstaCorreto() {
        String valorOriginalBack = bffUtil.getResponseMonetaryValue("installments.totalValue[0]").toString();
        String valorOriginalFront = invoiceInstallmentPlansPaymentsScreen.getOriginalValue()
                .replace("Valor original da fatura \n", "");
        Assert.assertEquals(valorOriginalBack, baseScreen.formatMonetaryStringFromIos(valorOriginalFront));
    }

    @Entao("valido que o valor total da fatura com juros esta correto")
    public void validoQueOValorTotalDaFaturaComJurosEstaCorreto() {
        String valorTotalFaturaBack = bffUtil.getResponseMonetaryValue(INSTALMENT_TOTAL_VALUE_WITH_INTEREST_FIRST)
                .toString();
        String valorTotalFaturaFront = invoiceInstallmentPlansPaymentsScreen.getTotalValue()
                .replace("Valor total da fatura com juros \n", "");
        Assert.assertEquals(valorTotalFaturaBack, baseScreen.formatMonetaryStringFromIos(valorTotalFaturaFront));
    }

    @Entao("valido na opcao de parcela que o valor da parcela esta correto")
    public void validoNaOpcaoDeParcelaQueOValorDaParcelaEstaCorreto() {
        String opcaoParcelValorParcelaBack = "Entrada + 1x de " + bffUtil
                .getResponseMonetaryValue(INSTALLMENT_FIRST_VALUE);
        String opcaoParcelValorParcelaFront = invoiceInstallmentPlansPaymentsScreen.getFirstInstallmentPlan();
        Assert.assertEquals(opcaoParcelValorParcelaBack,
                baseScreen.formatMonetaryStringFromIos(opcaoParcelValorParcelaFront));
    }

    @Entao("valido na opcao de parcela que o valor total da fatura com juros esta correto")
    public void validoNaOpcaoDeParcelaQueOValorTotalDaFaturaComJurosEstaCorreto() {
        String opcaoParcelaValorTotalBack = "Valor total: "
                + bffUtil.getResponseMonetaryValue(INSTALMENT_TOTAL_VALUE_WITH_INTEREST_FIRST);
        String opcaoParcelaValorTotalFront = invoiceInstallmentPlansPaymentsScreen.getFirstInstallmentPlanValue();
        Assert.assertEquals(opcaoParcelaValorTotalBack,
                baseScreen.formatMonetaryStringFromIos(opcaoParcelaValorTotalFront));
    }

    @Quando("clico na segunda opcao de parcela")
    public void clicoNaSegundaOpcaoDeParcela() {
        invoiceInstallmentPlansPaymentsScreen.clickInstallmentPlanByIndex(1);
    }

    @Quando("clico no botao Gerar Boleto")
    public void clicoNoBotaoGerarBoleto() {
        invoiceInstallmentPlansPaymentsScreen.clickBtnGeneratedBillet();
    }
}
