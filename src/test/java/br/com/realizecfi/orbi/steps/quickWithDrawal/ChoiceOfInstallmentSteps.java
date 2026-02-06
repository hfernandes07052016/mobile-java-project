package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.ChoiceOfInstallmentScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.SimulationResultScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.ValueQuickWithDrawalScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class ChoiceOfInstallmentSteps {

    private ValueQuickWithDrawalScreen valueQuickWithDrawalScreen;
    private ChoiceOfInstallmentScreen choiceOfInstallmentScreen;
    private SimulationResultScreen simulationResultScreen;

    public ChoiceOfInstallmentSteps() {
        valueQuickWithDrawalScreen = new ValueQuickWithDrawalScreen();
        choiceOfInstallmentScreen = new ChoiceOfInstallmentScreen();
        simulationResultScreen = new SimulationResultScreen();
    }

    @Quando("estou na tela de escolha das parcelas")
    public void estouNaTelaDeEscolhaDasParcelas() {
        Assert.assertTrue(choiceOfInstallmentScreen.isFisrtInstallmentisDisplayed());
        Assert.assertTrue(choiceOfInstallmentScreen.isAlertMessageDisplayed());
        Assert.assertTrue(choiceOfInstallmentScreen.isButtonSimulateAgainDisplayed());
    }

    @E("clico Avancar")
    public void clicoAvancar() {
        simulationResultScreen.swipeToDownbtnCancel();
        simulationResultScreen.clickNext();
    }

    @E("clico em Simular novamente")
    public void clicoEmSimularNovamente() {
        choiceOfInstallmentScreen.clickSimulateAgain();
    }

    @Entao("valido que a tela Resultado da Simulacao foi carregada com sucesso")
    public void validoQueATelaResultadoDaSimulacaoFoiCarregadaComSucesso() {
        Assert.assertTrue(simulationResultScreen.isPaymentConditionDisplayed());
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

    @Entao("valido que sou direcionado para tela de Valor do Saque")
    public void validoQueSouDirecionadoParaTelaDeValorDoSaque() {
        Assert.assertTrue(valueQuickWithDrawalScreen.isCustomEditTextDisplayed());
    }

    @Entao("valido que e exibido uma lista com opcoes de parcelamento")
    public void validoQueEExibidoUmaListaComOpcoesDeParcelamento() {
        Assert.assertTrue(choiceOfInstallmentScreen.isSelectNumberOfInstallmentsDisplayed());
    }

    @E("informo no input o valor R$ {string} na tela Valor do Saque")
    public void informoNoInputOValorRNaTelaValorDoSaque(String valor) {
        valueQuickWithDrawalScreen.inputValueQuickWithdrawal(valor);
    }

    @E("avanco no fluxo de Simulacao do Saque")
    public void avancoNoFluxoDeSimulacooDoSaque() {
        valueQuickWithDrawalScreen.clickNext();
    }

    @E("clico em Selecione o Numero de Parcelas")
    public void clicoEmSelecioneONumeroDeParcelas() {
        choiceOfInstallmentScreen.clickSelectinstallments();
    }

    @E("clico em avancar")
    public void clicoEmAvancar() {
        choiceOfInstallmentScreen.clickNext();
    }

    @E("clico em OK, entendi")
    public void clicoEmOkEntendi() {
        valueQuickWithDrawalScreen.clickBottomSheet();
    }
}
