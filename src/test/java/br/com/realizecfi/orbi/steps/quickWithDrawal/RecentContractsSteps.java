package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.RecentContractsScreen;
import io.cucumber.java.pt.E;
import org.junit.Assert;

public class RecentContractsSteps {

    private RecentContractsScreen recentContractsScreen;

    public RecentContractsSteps() {
        recentContractsScreen = new RecentContractsScreen();
    }

    @E("valido que a data do contrato esta presente na tela")
    public void validoQueADataDoContratoEstaPresenteNaTela() {
        Assert.assertTrue(recentContractsScreen.isWithdrawDate());
    }

    @E("valido que o valor do saque contatado esta presente na tela")
    public void validoQueOValorDoSaqueContatadoEstaPresenteNaTela() {
        Assert.assertTrue(recentContractsScreen.isWithdrawValue());
    }

    @E("valido o status do contrato esta presente na tela")
    public void validoOStatusDoContratoEstaPresenteNaTela() {
        Assert.assertTrue(recentContractsScreen.isDateAndStatus());
    }
}
