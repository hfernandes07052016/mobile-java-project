
package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.home.HomeScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.*;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import static br.com.realizecfi.orbi.steps.cards.FutureInvoiceSteps.PLATFORM;
import static io.appium.java_client.remote.MobilePlatform.IOS;

public class SimulationResultSteps {
    private final SimulationResultScreen simulationResultScreen;
    private final ChoiceOfInstallmentScreen choiceOfInstallmentScreen;
    private final HomeScreen homeScreen;
    private final ResultOfHiringScreen resultOfHiringScreen;
    private final ValueQuickWithDrawalScreen valueQuickWithDrawalScreen;

    public SimulationResultSteps() {
        simulationResultScreen = new SimulationResultScreen();
        homeScreen = new HomeScreen();
        choiceOfInstallmentScreen = new ChoiceOfInstallmentScreen();
        resultOfHiringScreen = new ResultOfHiringScreen();
        valueQuickWithDrawalScreen = new ValueQuickWithDrawalScreen();
    }

    @Quando("estou na tela Resultado da Simulacao")
    public void estouNaTelaResultadoDaSimulacao() {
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
    }

    @E("clico em cancelar")
    public void clicoEmCancelar() {
        simulationResultScreen.swipeToDownbtnCancel();
        simulationResultScreen.clickCancel();
    }

    @E("clico em Sim")
    public void clicoEmSim() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            simulationResultScreen.clickBtnYes();
        } else {
            simulationResultScreen.clickYes();
        }
    }

    @E("clico em Nao")
    public void clicoEmNao() {
        simulationResultScreen.clickNo();
    }

    @Entao("valido que permanco na tela Resultado da Simulacao")
    public void validoQuePermancoNaTelaResultadoDaSimulacao() {
        simulationResultScreen.swipeToDownbtnCancel();

        if (System.getProperty("platformName").equals("iOS")) {
            Assert.assertTrue(simulationResultScreen.isIofDisplayed());
            Assert.assertTrue(simulationResultScreen.isInstallmentsDisplayed());
            Assert.assertTrue(simulationResultScreen.isInterestRateDisplayed());
            Assert.assertTrue(simulationResultScreen.isTotalInterestDisplayed());
            Assert.assertTrue(simulationResultScreen.isFirstInstallmentDueDateDisplayed());
        } else {
            Assert.assertTrue(simulationResultScreen.isWithdrawValueDisplayed());
        }
    }

    @E("avanco no fluxo escolha das parcelas")
    public void avancoNoFluxoEscolhaDasParcelas() {
        Assert.assertTrue(choiceOfInstallmentScreen.isFisrtInstallmentisDisplayed());
        Assert.assertTrue(choiceOfInstallmentScreen.isAlertMessageDisplayed());
        Assert.assertTrue(choiceOfInstallmentScreen.isButtonSimulateAgainDisplayed());

        choiceOfInstallmentScreen.clickNext();
        valueQuickWithDrawalScreen.clickBottomSheet();
    }

    @Entao("valido que a Tela Condicoes do Saque foi carregada com sucesso")
    public void validoQueATelaCondicoesDoSaqueFoiCarregadaComSucesso() {
        Assert.assertTrue(resultOfHiringScreen.isCetDetailsDisplayed());
        homeScreen.swipeToDownHome();
        Assert.assertTrue(resultOfHiringScreen.isReadAndAcceptedDisplayed());
    }

    @Entao("valido que e exibida uma bottom sheet com o texto {string}")
    public void validoQueEExibidaUmaBottomSheetComOTexto(String text) {
        Assert.assertTrue(simulationResultScreen.textBottomSheet().contains(text));
    }
}
