package br.com.realizecfi.orbi.steps.onboarding;

import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import br.com.realizecfi.orbi.screens.identity.CpfScreen;
import br.com.realizecfi.orbi.screens.identity.LoggedOutWelcomeScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.io.IOException;

public class TelaInicialOrbiCPFSteps {

    private static final String FIRST_DESCRIPTION = "MESSAGE_FIRST_DESCRIPTION_WELCOME_SCREEN";
    private static final String SECOND_DESCRIPTION = "MESSAGE_SECOND_DESCRIPTION_WELCOME_SCREEN";
    private static final String THIRD_DESCRIPTION = "MESSAGE_THIRD_DESCRIPTION_WELCOME_SCREEN";
    private CpfScreen cpfScreen;
    private LoggedOutWelcomeScreen loggedOutWelcomeScreen;
    private final PropertiesUtil propertiesUtil;
    private GenericScreen genericScreen;

    public TelaInicialOrbiCPFSteps() {
        propertiesUtil = new PropertiesUtil();
        cpfScreen = new CpfScreen();
        loggedOutWelcomeScreen = new LoggedOutWelcomeScreen();
        genericScreen = new GenericScreen();
    }

    @Dado("a cliente esteja na tela inicial de boas vindas do App e clique em Oba Legal")
    public void queClientePasseTelaBoasVindas() throws IOException {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(loggedOutWelcomeScreen.validateWelcomeScreen());
            genericScreen.comparePartOfTextsWithJson(FIRST_DESCRIPTION);
            loggedOutWelcomeScreen.setBtnObaLegal();
        }
    }

    @Dado("a cliente esteja a primeira tela de boas vindas do App e clique em Pular")
    public void queClientePasseTelaBoasVindasClickPular() throws IOException {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(loggedOutWelcomeScreen.validateWelcomeScreen());
            genericScreen.comparePartOfTextsWithJson(FIRST_DESCRIPTION);
            loggedOutWelcomeScreen.setBtnSkip();
        } else {
            loggedOutWelcomeScreen.setBtnSkip();
        }
    }

    @Dado("a cliente esteja na Segunda tela de boas vindas do App")
    public void queClientePasseSegundaTelaBoasVindas() throws IOException {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(loggedOutWelcomeScreen.validateWelcomeTitleScreen());
            genericScreen.comparePartOfTextsWithJson(SECOND_DESCRIPTION);
            loggedOutWelcomeScreen.setBtnAdoreiContaMais();
        }
    }

    @Dado("que seja o primeiro acesso do cliente")
    public void queSejaOPrimeiroAcessoDaCliente() throws IOException {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(loggedOutWelcomeScreen.validateWelcomeTitleScreen());
            genericScreen.comparePartOfTextsWithJson(THIRD_DESCRIPTION);
        }

        loggedOutWelcomeScreen.setBtnCreatAccount();
        loggedOutWelcomeScreen.verifyInviteScreen();
    }

    @Dado("que possuo conta e passo pela tela de boas vindas")
    @Dado("que o cliente que possui conta passe pela tela de boas vindas do app")
    public void queAClientePossuoPassePelaTelaBoasVindas() throws IOException {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(loggedOutWelcomeScreen.validateWelcomeTitleScreen());
            genericScreen.comparePartOfTextsWithJson(THIRD_DESCRIPTION);
        }

        loggedOutWelcomeScreen.setBtnHaveAccount();
    }

    @Dado("que a cliente esteja na tela inicial do App")
    @Entao("a cliente e direcionada para a tela inicial do App")
    public void queAClienteEstejaNaTelaInicialDoApp() {
        Assert.assertTrue(cpfScreen.validateCpfScreen());
    }

    @Quando("a cliente insere o cpf {string}")
    public void aClienteInsiOCpf(String cpf) {
        cpfScreen.inputCPF(cpf);
    }

    @Quando("clico em continuar na tela de login")
    public void clicoEmContinuarLogin() {
        cpfScreen.clickTheContinueButton();
    }

    @Quando("clico em continuar na tela de login {string}")
    public void clicoEmContinuarLogin(String cpf) {
        if (cpfScreen.platformNameIsAndroid()) {
            cpfScreen.inputCPF(propertiesUtil.getPropertyByName(cpf));
        }

        cpfScreen.clickTheContinueButton();
    }

    @Dado("valida que o botao Continuar esta {string}")
    @Entao("o botao Continuar deve ficar {string}")
    public void oBotaoContinuarDeveFicar(String statusBotao) {
        Assert.assertTrue(cpfScreen.validateStatusContinueButton(statusBotao));
    }

    @Entao("o botao Continuar deve ficar {string} no fluxo de primeiro acesso")
    public void oBotaoContinuarPrimeiroAcessoDeveFicar(String statusBotao) {
        Assert.assertTrue(cpfScreen.validateStatusContinueButtonFirstAccess(statusBotao));
    }

    @Entao("visualiza a mensagem de erro {string}")
    public void visualizaAMensagemDeErro(String msg) {
        Assert.assertTrue(cpfScreen.validatesErrorMessage(msg));
    }
}
