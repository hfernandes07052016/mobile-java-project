package br.com.realizecfi.orbi.steps.onboarding;

import br.com.realizecfi.orbi.screens.identity.CpfScreen;
import br.com.realizecfi.orbi.screens.onboarding.OrbiTermsAndConditionsScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class VisualizarAceitarTermosCondicoesSteps {
    private final OrbiTermsAndConditionsScreen orbiTermsAndConditionsScreen;
    private final CpfScreen cpfScreen;

    public VisualizarAceitarTermosCondicoesSteps() {
        orbiTermsAndConditionsScreen = new OrbiTermsAndConditionsScreen();
        cpfScreen = new CpfScreen();
    }

    @Quando("selecionar a opcao Voltar")
    public void selecionarAOpcaoVoltar() {
        orbiTermsAndConditionsScreen.backToCpfScreen();
    }

    @Entao("visualizo as opcoes Voltar e Continuar")
    public void asOpcoesVoltarEContinuar() {
        orbiTermsAndConditionsScreen.validateBackAndContinueButton();
    }

    @Entao("valido o termo de uso cliente MC")
    @Dado("realize o aceite do termo de uso cliente MC")
    public void realizeAceiteDoTermoDeUsoClienteMC() throws InterruptedException {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTerms());
        orbiTermsAndConditionsScreen.switchBtnTerms();
        orbiTermsAndConditionsScreen.clickOnTheBtnContinue();
    }

    @Dado("acesso o texto completo do termo {string}")
    public void acessarTermoCompleto(String termo) throws InterruptedException {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        orbiTermsAndConditionsScreen.clickOnTerm(termo);
    }

    @Dado("deve ser exibido o termo do trecho {string}")
    public void validarTrechoTermo(String termo) {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateStretchTerm(termo));
    }

    @Entao("valido o termo de uso cliente Migration")
    @Dado("realize o aceite do termo de uso cliente Migration")
    public void realizeAceiteDoTermoClienteMigration() throws InterruptedException {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        orbiTermsAndConditionsScreen.checkAllTermsAbove();
        orbiTermsAndConditionsScreen.clickOnTheBtnContinue();
    }

    @Dado("nao realize o aceite do termo de uso")
    public void naoRealizeAceiteDoTermoClienteMigration() throws InterruptedException {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        orbiTermsAndConditionsScreen.validateTheBtnContinueIsDisabled();
    }

    @Entao("verifico a obrigatoriedade do aceite do termo")
    public void verificoAObrigatoriedadeDoAceiteDoTermo() {
        orbiTermsAndConditionsScreen.clickOnTheBtnContinue();
    }

    @Entao("retorno para a tela anterior de termos")
    public void retornoParaTelaAnteriorTermos() throws InterruptedException {
        if (orbiTermsAndConditionsScreen.platformNameIsIos()) {
            Assert.assertTrue(cpfScreen.validateCpfScreen());
            cpfScreen.clickTheContinueButton();
        }

        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTerms());
    }

    @Entao("valido que os botoes estao desabilitados")
    public void validoBotoesDesabilitados() {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateSwitchBtnTermsNotSelected());
        orbiTermsAndConditionsScreen.validateTheBtnContinueIsDisabled();
    }

    @Entao("retorno para a tela anterior de termos Migration")
    public void retornoParaTelaAnteriorTermosMigration() throws InterruptedException {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateTermsScreen());
        orbiTermsAndConditionsScreen.validateNextTermsAndClickEndOfTerm();
    }

    @Entao("valido que os botoes estao desabilitados para cliente migration")
    public void validoBotoesDesabilitadosMigration() {
        Assert.assertTrue(orbiTermsAndConditionsScreen.validateSwitchBtnTermsNotSelected());
        orbiTermsAndConditionsScreen.validateTheBtnContinueIsDisabled();
    }
}
