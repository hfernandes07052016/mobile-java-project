package br.com.realizecfi.orbi.steps.beneficios;

import br.com.realizecfi.orbi.screens.beneficios.CashbackDaContaScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class CashbackDaContaSteps {
    private final CashbackDaContaScreen cashbackDaContaScreen;

    public CashbackDaContaSteps() {
        cashbackDaContaScreen = new CashbackDaContaScreen();
    }

    @Entao("valido que as informacoes de cashback da conta sao exibidas")
    public void validoQueAsInformacoesDeCashbackDaContaSaoExibidas() {
        Assert.assertTrue(cashbackDaContaScreen.isTxtHeaderCashbackometroDisplayed());
        Assert.assertTrue(cashbackDaContaScreen.isTxtTotalSumCashbackometroDisplayed());
        Assert.assertTrue(cashbackDaContaScreen.isTxtTotalSumLabelDisplayed());
    }

    @E("clico no botao ver todos")
    public void clicoNoBotaoVerTodos() {
        cashbackDaContaScreen.clickOnSeeAll();
    }

    @Entao("valido que os cashbacks pendentes sao exibidos")
    public void validoQueOsCashbacksPendentesSaoExibidos() {
        Assert.assertTrue(cashbackDaContaScreen.isTxtHeaderWaitingCashbackDisplayed());
        Assert.assertTrue(cashbackDaContaScreen.isTxtCashbackPartnerWaiting());
    }

    @E("clico no extrato de cashbacks")
    public void clicoNoExtratoDeCashbacks() {
        cashbackDaContaScreen.clickOnCashbackExtract();
    }

    @Entao("valido que o extrato e exibido")
    public void validoQueOExtratoEExibido() {
        Assert.assertTrue(cashbackDaContaScreen.isTxtReceivedExtractCashback());
        Assert.assertTrue(cashbackDaContaScreen.isTxtExtractPartner());
    }
}
