package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.HiringReasonScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.ResultOfHiringScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.SimulationResultScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import static br.com.realizecfi.orbi.steps.cards.FutureInvoiceSteps.PLATFORM;
import static io.appium.java_client.remote.MobilePlatform.IOS;

public class ResultOfHiringSteps {

    private ResultOfHiringScreen resultOfHiringScreen;
    private SimulationResultScreen simulationResultScreen;
    private HiringReasonScreen hiringReasonScreen;

    public ResultOfHiringSteps() {
        resultOfHiringScreen = new ResultOfHiringScreen();
        simulationResultScreen = new SimulationResultScreen();
        hiringReasonScreen = new HiringReasonScreen();
    }

    @Quando("estou na tela condicoes do saque")
    public void estouNaTelaCondicoesDoSaque() {
        resultOfHiringScreen.swipeToDownCetDetails();
        Assert.assertTrue(resultOfHiringScreen.isReadAndAcceptedDisplayed());
        Assert.assertTrue(resultOfHiringScreen.isCetDetailsDisplayed());
    }

    @E("clico no botao Simular Novamente")
    public void clicoNoBotaoSimularNovamente() {
        resultOfHiringScreen.clickSimulateAgain();
    }

    @E("clico em Detalhes do custo Efetivo Total")
    public void clicoEmDetalhesDoCustoEfetivoTotal() {
        resultOfHiringScreen.clickCetDetails();
    }

    @Entao("deve ser exibido")
    public void deveSerExibido() {
    }

    @E("clico em Li e Aceito as Condicoes e Valores Apresentados")
    public void clicoEmLiEAceitoAsCondicoesEValoresApresentados() {
        Assert.assertTrue(resultOfHiringScreen.isCetDetailsDisplayed());

        simulationResultScreen.swipeToDownbtnCancel();
        resultOfHiringScreen.clickAccepted();
    }

    @E("clico em Finalizar a Contratacao")
    public void clicoEmFinalizarAContratacao() {
        resultOfHiringScreen.clickBtnConclude();
    }

    @Entao("valido que deve ser exibido os detalhes do CET")
    public void validoQueDeveSerExibidoOsDetalhesDoCET() {
        if (System.getProperty("platformName").equals("iOS")) {
            resultOfHiringScreen.swipeToDownCetDetails();
            Assert.assertTrue(resultOfHiringScreen.isLabelTotalInterestDisplayed());
            Assert.assertTrue(resultOfHiringScreen.isLabelTotalPayDisplayed());
            Assert.assertTrue(resultOfHiringScreen.isLabelTariffisDisplayed());
            Assert.assertTrue(resultOfHiringScreen.isLabelDebtConcessionDisplayed());
        } else {
            Assert.assertTrue(resultOfHiringScreen.isDetailsCetDisplayed());
        }
    }

    @Entao("valido que e exibido uma bottom sheet com texto {string}")
    public void validoQueEExibidoUmaBottomSheetComTexto(String text) {
        resultOfHiringScreen.validateTextPassaword(text);
    }

    @Entao("valido que sou direcionado para tela resultado da simulacao")
    public void validoQueSouDirecionadoParaTelaResultadoDaSimulacao() {
        Assert.assertTrue(simulationResultScreen.isPaymentConditionDisplayed());
        simulationResultScreen.swipeToDownbtnCancel();
        Assert.assertTrue(simulationResultScreen.isWithdrawValueDisplayed());
    }

    @Entao("valido que permaneco na tela condicoes do saque")
    public void validoQuePermanecoNaTelaCondicoesDoSaque() {
        Assert.assertTrue(resultOfHiringScreen.isReadAndAcceptedDisplayed());
        Assert.assertTrue(resultOfHiringScreen.isCetDetailsDisplayed());
    }

    @Entao("valido que a tela motivo do Saque e exibida")
    public void validoQueATelaMotivoDoSaqueEExibida() {
        Assert.assertTrue(hiringReasonScreen.isPayTheCreditCard());
        Assert.assertTrue(hiringReasonScreen.isReformTheHouse());
    }

    @E("avanco no fluxo Resultado da Simulacao")
    public void avancoNoFluxoResultadoDaSimulacao() {
        Assert.assertTrue(simulationResultScreen.isPaymentConditionDisplayed());
        simulationResultScreen.swipeToDownbtnCancel();

        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(simulationResultScreen.isIofDisplayed());
            Assert.assertTrue(simulationResultScreen.isInstallmentsDisplayed());
            Assert.assertTrue(simulationResultScreen.isInterestRateDisplayed());
            Assert.assertTrue(simulationResultScreen.isTotalInterestDisplayed());
            Assert.assertTrue(simulationResultScreen.isFirstInstallmentDueDateDisplayed());
        } else {
            Assert.assertTrue(simulationResultScreen.isWithdrawValueDisplayed());
        }

        simulationResultScreen.swipeToDownbtnCancel();
        simulationResultScreen.clickNext();
    }
}
