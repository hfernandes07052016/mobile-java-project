package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.screens.home.HomeMyAccountScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class HomeMyAccountSteps {
    private HomeMyAccountScreen homeMyAccountScreen;

    public HomeMyAccountSteps() {
        homeMyAccountScreen = new HomeMyAccountScreen();
    }

    @E("valido os dados do usuario {string} agencia {string} conta {string} e banco {string}")
    public void validoOsDadosDoUsuarioAgenciaContaEBanco(String name, String branch, String account, String bank) {
        if (homeMyAccountScreen.platformNameIsIos()) {
            homeMyAccountScreen.validatePersonAccountHomeData(name,
                    "Agência 0001", "Conta 058640935-8", bank);
        } else {
            homeMyAccountScreen.validatePersonAccountHomeData(name, branch, account, bank);
        }
    }

    @Quando("clico no botao de informe de rendimentos")
    public void clicoNoBotaoInformeDeRendimentos() {
        homeMyAccountScreen.clickOnInformeDeRendimentos();
    }

    @E("estou na tela de Meu Orbi da Home")
    public void estouNaTelaDeMeuOrbiDaHome() {
        Assert.assertEquals("Meu Orbi", homeMyAccountScreen.validateTitleMyAccountHome());
    }

    @E("clico no botao Compartilhar dados da conta")
    public void clicoNoBotaoCompartilharDadosDaConta() {
        homeMyAccountScreen.clickOnBtnShare();
    }

    @E("valido texto do botao compartilhar na screen {string}")
    public void validoTextoDoBotaoCompartilharNaScreen(String text) {
        homeMyAccountScreen.validateTextShare(text);
    }

    @Entao("clico no botao Sair do App")
    public void clicoNoBotaoSairDoApp() {
        homeMyAccountScreen.clickOnLogout();
    }

    @E("confirmo o logout do Orbi a mensagem {string}")
    public void confirmoOLogoutDoOrbiAMensagem(String message) {
        Assert.assertEquals(message, homeMyAccountScreen.validateMessageLogout());
        homeMyAccountScreen.clickOnLogoutConfirm();
    }

    @E("estou em Minha conta retorno para a tela Home")
    public void estouEmMinhaContaRetornoParaATelaHome() {
        homeMyAccountScreen.clickOnReturn();
    }
}
