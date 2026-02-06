package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.HomeMenuScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import static org.junit.Assert.*;

public class HomeMenuSteps {
    private final HomeMenuScreen homeMenuScreen;

    public HomeMenuSteps() {
        homeMenuScreen = new HomeMenuScreen();
    }

    @Quando("visualizo o saldo em conta na Home do app")
    public void visualizoOSaldoEmContaNaHomeDoApp() {
        assertTrue(homeMenuScreen.accountBalanceIsDisplayed());
    }

    @Entao("valido que o saldo em conta na Home e de {string} reais")
    public void validoSaldoEmContaNaHome(String balanceValue) {
        assertEquals(balanceValue, homeMenuScreen.getAccountBalance());
    }

    @Quando("clico na opcao Ver extrato na Home do app")
    public void clicoNaOpcaoVerExtratoNaHomeDoApp() {
        homeMenuScreen.clickOnBtnSeeStatement();
    }

    @Entao("valido que a remuracao do mes corrente esta sendo apresentada na Home do app")
    public void validoQueARemuracaoDoMesCorrenteEstaSendoApresentadaNaHomeDoApp() {
        assertTrue(homeMenuScreen.currentMonthRemunerationIsDisplayed());
    }

    @E("valido o texto {string} para saldo na home do app")
    public void validoOTextoParaSaldoNaHomeDoApp(String txtBalance) {
        assertEquals(txtBalance.toUpperCase(), homeMenuScreen.getTxtLabelBalance().toUpperCase());
    }

    @E("valido o texto {string} para remuneracao na home do app")
    public void validoOTextoParaRemuneracaoNaHomeDoApp(String txtRemuneration) {
        assertEquals(txtRemuneration.toUpperCase(), homeMenuScreen.getTxtLabelRemuneration().toUpperCase());
    }
}
