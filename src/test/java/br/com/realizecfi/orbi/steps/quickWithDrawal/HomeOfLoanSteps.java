package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.home.HomeScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.HomeOfLoansScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.HowDoesItWorkScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class HomeOfLoanSteps {

    private HomeScreen homeScreen;
    private HowDoesItWorkScreen howDoesItWorkScreen;
    private HomeOfLoansScreen homeOfLoansScreen;

    public HomeOfLoanSteps() {
        homeScreen = new HomeScreen();
        howDoesItWorkScreen = new HowDoesItWorkScreen();
        homeOfLoansScreen = new HomeOfLoansScreen();
    }

    @Entao("o limite de Saque e apresentado zerado")
    public void oLimiteDeSaqueEApresentadoZerado() {
        Assert.assertEquals("R$ 0,00", homeOfLoansScreen.availableQuickWithDrawalLimit());
    }

    @Entao("sou direcionado para a home de emprestimos")
    @Entao("a home de emprestimos e apresentada")
    public void aHomeDeEmprestimosEApresentada() {
        Assert.assertTrue(homeOfLoansScreen.isLimitApprovedVisible());
        Assert.assertTrue(homeOfLoansScreen.isTxtLimitApprovedVisible());
        Assert.assertTrue(homeOfLoansScreen.isBtnSimulateVisible());
        Assert.assertTrue(homeOfLoansScreen.isBtnHowItWorksVisible());
        Assert.assertTrue(homeOfLoansScreen.isTxtContactsVisible());
        Assert.assertTrue(homeOfLoansScreen.isTitleMenuLoanVisible());

        Assert.assertEquals("Crédito rápido e fácil, sempre que você precisar",
                homeOfLoansScreen.validateTextScreenHomeOfLoans());
    }

    @E("navego ate a home de emprestimos")
    public void navegoAteAHomeDeEmprestimos() {
        homeScreen.loanNavigate();
        homeScreen.clickCardLoad();
    }

    @E("clico no botao Como funciona?")
    @Quando("clico em Como funciona?")
    public void clickOnButtonHowItWorks() {
        homeOfLoansScreen.clickOnHowItWorks();
    }

    @Entao("sou direcionado para a tela com as dicas de como funciona o Saque Rapido")
    public void souDirecionadoParaATelaComAsDicasDeComoFuncionaOSaqueRapido() {
        howDoesItWorkScreen.showHowItWorksQuickwithDrawal();
    }

    @E("clico no botao avancar")
    public void clicoNoBotaoAvancar() {
        howDoesItWorkScreen.clickBtnNext();
    }

    @Entao("o botao simular esta desabilitado")
    public void oBotaoSimularEstaDesabilitado() {
        homeOfLoansScreen.validateSimulateButton();
    }
}
