package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.screens.cards.InstallmentPaymentByBilletViewScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class InstallmentPaymentByBilletViewSteps {

    private InstallmentPaymentByBilletViewScreen installmentDetailBilletViewScreen;
    private BFFUtil bffUtil;
    private BaseScreen baseScreen;

    public InstallmentPaymentByBilletViewSteps() {
        installmentDetailBilletViewScreen = new InstallmentPaymentByBilletViewScreen();
        bffUtil = new BFFUtil();
        baseScreen = new BaseScreen();
    }

    @Entao("valido que a tela de exibir boleto foi carregada com sucesso")
    public void validoQueaTelaDeExibirBoletoFoiCarregadaComSucesso() {
        Assert.assertTrue(installmentDetailBilletViewScreen.isScreenTitleDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isHeadAmountValueDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isBarCodeDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isInstalmentDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isValueOriginalDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isValueWithInterestsDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isIofDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isInterestMonthDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isCetYearDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isMessageDisplayed());
        Assert.assertEquals("No momento do pagamento será necessário digitar o valor exato da entrada.",
                installmentDetailBilletViewScreen.getMessageText());
        Assert.assertTrue(installmentDetailBilletViewScreen.isBtnGenerateDownloadAsPDFDisplayed());
        Assert.assertTrue(installmentDetailBilletViewScreen.isBtnCopyBilletCodeDisplayed());
    }

    @Entao("valido que o valor da entrada esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOValorDaEntradaEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String amountValueBack = bffUtil.getResponseStringValue("installments.downPaymentValue[0]");
        String amountValueFront = installmentDetailBilletViewScreen.getHeadAmountValue();
        Assert.assertEquals(amountValueBack, baseScreen.formatMonetaryStringFromIos(amountValueFront));
    }

    @Entao("valido que o codigo do boleto esta correta na tela de pagamento de fatura parcelada")
    public void validoQueOCodigoDoBoletoEstaCorretaNaTelaDePagamentoDeFaturaParcelada() {
        String barcCodeBack = AppiumDriverManager.shared().getResponse().getBody().jsonPath().getString("typableLine");
        String barCodeFront = installmentDetailBilletViewScreen.getTxtBarCode();
        Assert.assertEquals(barcCodeBack, barCodeFront);
    }

    @Entao("valido que o numero de parcelas selecionadas esta correto na tela de pagamento de fatura parcelada")
    public void validoQueONumeroDeParcelasSelecionadasEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String installmentBack = bffUtil.getResponseStringValue("installments.installmentValue[0]");
        String installmentFront = installmentDetailBilletViewScreen.getInstallmentValue();
        Assert.assertEquals("Entrada + 1x de " + installmentBack,
                baseScreen.formatMonetaryStringFromIos(installmentFront));
    }

    @Entao("valido que o valor original esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOValorOriginalEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String valueOriginalBack = bffUtil.getResponseStringValue("installments.totalValue[0]");
        String valueOriginalFront = installmentDetailBilletViewScreen.getValueOriginal();
        Assert.assertEquals(valueOriginalBack, baseScreen.formatMonetaryStringFromIos(valueOriginalFront));
    }

    @Entao("valido que o valor total com juros esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOValorTotalComJurosEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String valueWithInterestsBack = bffUtil.getResponseStringValue("installments.totalValueWithInterest[0]");
        String valueWithInterestsFront = installmentDetailBilletViewScreen.getValueWithInterests();
        Assert.assertEquals(valueWithInterestsBack, baseScreen.formatMonetaryStringFromIos(valueWithInterestsFront));
    }

    @Entao("valido que o IOF esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOIOFEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String valueIofback = bffUtil.getResponseStringValue("installments.iofValue[0]");
        String valueIofFront = installmentDetailBilletViewScreen.getValueIof();
        Assert.assertEquals(valueIofback, baseScreen.removePercentFromString(valueIofFront));
    }

    @Entao("valido que o Juros ao mes esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOJurosAoMesEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String valueInterestMonthBack = bffUtil.getResponseStringValue("installments.monthlyFees[0]");
        String valueInterestMonthFront = installmentDetailBilletViewScreen.getValueInterestMonth();
        Assert.assertEquals(valueInterestMonthBack, baseScreen.removePercentFromString(valueInterestMonthFront));
    }

    @Entao("valido que o CET ao ano esta correto na tela de pagamento de fatura parcelada")
    public void validoQueOCETAoAnoEstaCorretoNaTelaDePagamentoDeFaturaParcelada() {
        String valueCetYearBack = bffUtil.getResponseStringValue("installments.totalEffectiveCost[0]");
        String valueCetYearFront = installmentDetailBilletViewScreen.getValueCetYear();
        Assert.assertEquals(valueCetYearBack, baseScreen.removePercentFromString(valueCetYearFront));
    }
}
