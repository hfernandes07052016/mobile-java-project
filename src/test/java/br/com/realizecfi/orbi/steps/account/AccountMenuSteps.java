package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.AccountMenuScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AccountMenuSteps {
    private final AccountMenuScreen accountMenuScreen;

    public AccountMenuSteps() {
        accountMenuScreen = new AccountMenuScreen();
    }

    @Quando("clico em Ver mais na home da conta")
    public void clicoEmVerMaisNaHomeDaConta() {
        assertTrue(accountMenuScreen.checkLastTransactionsList());
        accountMenuScreen.clickOnBtnViewMore();
    }

    @Quando("clico no recibo de comprovante na home da conta")
    public void clicoNoReciboDeComprovanteNaHomeDaConta() {
        accountMenuScreen.waitLabelYourLastTransactions();
        assertTrue(accountMenuScreen.checkLastTransactionsList());
        accountMenuScreen.clickInLastReceipt();
    }

    @Quando("visualizo o saldo no menu Conta")
    public void visualizoOSaldoNoMenuConta() {
        assertTrue(accountMenuScreen.accountBalanceIsDisplayed());
    }

    @Entao("valido que a remuracao do mes corrente esta sendo apresentada no menu Conta")
    public void validoQueARemuracaoDoMesCorrenteEstaSendoApresentadaNoMenuConta() {
        assertTrue(accountMenuScreen.currentMonthRemunerationIsDisplayed());
    }

    @Entao("valido que o saldo em conta na home da Conta e de {string} reais")
    public void validoSaldoEmContaNaHomeDaConta(String balanceValue) {
        assertEquals(balanceValue, accountMenuScreen.getAccountBalanceValue());
    }

    @E("valido o texto {string} para saldo na home da Conta")
    public void validoOTextoParaSaldoNaHomeDaConta(String txtBalance) {
        assertEquals(txtBalance.toUpperCase(), accountMenuScreen.getTxtLabelBalance().toUpperCase());
    }

    @E("valido o texto {string} para remuneracao na home da Conta")
    public void validoOTextoParaRemuneracaoNaHomeDaConta(String txtRemuneration) {
        assertEquals(txtRemuneration.toUpperCase(), accountMenuScreen.getTxtLabelRemuneration().toUpperCase());
    }
}
