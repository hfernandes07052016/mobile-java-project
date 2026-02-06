package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.RetryRule;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.account.AssistantVirtualAccountScreen;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import org.junit.Rule;

public class AssistantVirtualAccountSteps {
    private static final String ATENDIMENTO_ANDROID = "Assistente virtual";

    @Rule
    public RetryRule retryRule = new RetryRule(MathUtil.THREE);

    private final AssistantVirtualAccountScreen assistantVirtualAccountScreen;
    private final GenericScreen genericScreen;

    public AssistantVirtualAccountSteps() {
        assistantVirtualAccountScreen = new AssistantVirtualAccountScreen();
        genericScreen = new GenericScreen();
    }

    @Quando("clico no botao Ajuda na Home da Conta")
    public void clicoNoBotaoAjudaNaHomeDaConta() {
        assistantVirtualAccountScreen.clickOnBtnHelp();
    }

    @Quando("clico no botao Abrir assistente virtual na Ajuda da Conta")
    public void clicoNoBotaoAbrirAssistenteVirtualNaAjudaDaConta() {
        assistantVirtualAccountScreen.openVirtualAssistant();
    }

    @Entao("a cliente e direcionada para a tela de atendimento")
    public void clienteDirecionadaParaTelaDeAtendimento() {
        if (genericScreen.platformNameIsAndroid()) {
            Assert.assertTrue(genericScreen.validateScreenTitle(ATENDIMENTO_ANDROID));
        } else {
            Assert.assertTrue(assistantVirtualAccountScreen.isInputEnterYourMessageVisible());
        }
    }

    @Quando("clico em voltar na tela Assistente Virtual")
    public void clicoEmVoltarNaTelaAssistenteVirtual() {
        assistantVirtualAccountScreen.clickInComeBack();
    }

    @E("clico em voltar na tela Ajuda da Home da Conta")
    public void clicoEmVoltarNaTelaAjuda() {
        assistantVirtualAccountScreen.clickInComeBackAccount();
    }
}
