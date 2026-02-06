package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.ChoiceOfInstallmentScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.HomeOfLoansScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.ValueQuickWithDrawalScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import static org.openqa.selenium.remote.CapabilityType.PLATFORM_NAME;

public class ValueQuickWithDrawalSteps {

    private final ValueQuickWithDrawalScreen valueQuickWithDrawalScreen;
    private final HomeOfLoansScreen homeOfLoansScreen;
    private final ChoiceOfInstallmentScreen choiceOfInstallmentScreen;

    public ValueQuickWithDrawalSteps() {
        valueQuickWithDrawalScreen = new ValueQuickWithDrawalScreen();
        homeOfLoansScreen = new HomeOfLoansScreen();
        choiceOfInstallmentScreen = new ChoiceOfInstallmentScreen();
    }

    @Quando("estou na tela escolha do Valor do Saque")
    @Entao("a tela escolha do Valor do Saque e apresentada")
    public void aTelaEscolhaDoValorDoSaqueEApresentada() {
        valueQuickWithDrawalScreen.validateChoiceValueofLoan();
    }

    @E("informo no input o valor R$ {string}")
    public void informoNoInputOValor(String valor) {
        valueQuickWithDrawalScreen.inputValueQuickWithdrawal(valor);
    }

    @E("clico no botao Simular")
    public void clicoNoBotaoSimular() {
        homeOfLoansScreen.clickSimulate();
    }

    @Entao("valido que a tela de escolha das parcelas foi carregada com sucesso")
    public void validoQueATelaDeEscolhaDasParcelasFoiCarregadaComSucesso() {
        Assert.assertTrue(choiceOfInstallmentScreen.isButtonSimulateAgainDisplayed());
    }

    @E("avanco no fluxo de Simulacao")
    public void avancoNoFluxoDeSimulacao() {
        valueQuickWithDrawalScreen.clickNext();
    }

    @Entao("valido que o botao avancar permanece {string}")
    public void validoQueOBotaoAvancarPermaneceDesabilitado(String status) {
        if (System.getProperty(PLATFORM_NAME).equals("Android")) {
            if ("desabilitado".equals(status)) {
                Assert.assertFalse(valueQuickWithDrawalScreen.isButtonNextEnabled());
            } else {
                Assert.assertTrue(valueQuickWithDrawalScreen.isButtonNextEnabled());
            }
        }
    }
}
