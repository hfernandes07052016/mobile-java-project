package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.MyAccountScreen;
import io.cucumber.java.pt.E;
import org.junit.Assert;

public class MyAccountSteps {
    private final MyAccountScreen myAccountScreen;

    public MyAccountSteps() {
        myAccountScreen = new MyAccountScreen();
    }

    @E("valido que constam os dados de usuario em Minha Conta do menu Conta")
    public void validoOsDadosDeUsuarioDeMinhaContaDoMenuConta() {
        Assert.assertTrue(myAccountScreen.isAccountNameVisible());
        Assert.assertTrue(myAccountScreen.isAccountAgencyVisible());
        Assert.assertTrue(myAccountScreen.isAccountNumberVisible());
        Assert.assertTrue(myAccountScreen.isAccountBankVisible());
    }

    @E("verifico que e possivel Compartilhar dados da conta")
    public void verificoQueEPossivelCompartilharDadosDaConta() {
        Assert.assertTrue(myAccountScreen.isBtnShareEnabled());
        myAccountScreen.clickOnBtnShare();
    }

    @E("clico na opcao {string} na lista da tela Minha Conta")
    public void clicoNaOpcaoNaListaDaTelaMinhaConta(String listAccount) {
        myAccountScreen.clickOnAccountList(listAccount);
    }
}
