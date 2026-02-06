package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.*;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import java.io.IOException;

import static org.openqa.selenium.remote.CapabilityType.PLATFORM_NAME;

public class ClosureAccountSteps {
    public static final String OPTION_CLOSE_ACCOUNT = "Encerrar conta";
    public static final String MY_ACCOUNT_SHORTCUT = "Minha conta";
    public static final String ACCOUNT_SCREEN = "Conta";
    public static final String TXT_BTN_CLOSE_ACCOUNT = "Ok, quero seguir";
    private final ClosureAccountScreen closureAccountScreen;
    private final ClosurePendingIssuesScreen closurePendingIssuesScreen;
    private final AccountReasonsForClosureScreen accountReasonsForClosureScreen;
    private final ClosureAccountTermsScreen closureAccountTermsScreen;
    private final GenericScreen genericScreen;
    private final MyAccountScreen myAccountScreen;
    private final AccountCancelCardScreen accountCancelCardScreen;

    public ClosureAccountSteps() {
        closureAccountScreen = new ClosureAccountScreen();
        closurePendingIssuesScreen = new ClosurePendingIssuesScreen();
        accountReasonsForClosureScreen = new AccountReasonsForClosureScreen();
        closureAccountTermsScreen = new ClosureAccountTermsScreen();
        accountCancelCardScreen = new AccountCancelCardScreen();
        genericScreen = new GenericScreen();
        myAccountScreen = new MyAccountScreen();
    }

    @E("estou na tela Encerrar conta")
    public void estouNaTelaEncerrarConta() {
        genericScreen.clickItemShortcut(MY_ACCOUNT_SHORTCUT, ACCOUNT_SCREEN);
        myAccountScreen.clickOnAccountList(OPTION_CLOSE_ACCOUNT);
    }

    @E("clico no botao de Continuar na tela de Aviso Cancelamento do Cartao")
    public void clicoNoBotaoContinuarNaTelaDeAvisoDeCancelamentoDoCartao() {
        accountCancelCardScreen.clickOnContinue();
    }

    @E("estou na tela de aviso de cancelamento do cartao")
    public void estouNaTelaAvisoDeCancelamentoDeCartao() {
        accountCancelCardScreen.isTitleCardCancelVisible();
        accountCancelCardScreen.isSubTitleInvoiceCard();
        accountCancelCardScreen.isDescriptionInvoice();
    }

    @Entao("sera redirecionado para a tela Encerrar Conta Pendencias")
    public void seraRedirecionadoParaTelaEncerrarContaPendencias() {
        Assert.assertTrue(closurePendingIssuesScreen.isTxtCancelPendingIssuesVisible());
    }

    @Entao("valido a mensagem {string} no fluxo de encerramento")
    public void verificoOTexto(String message) throws IOException {
        if (closurePendingIssuesScreen.platformNameIsAndroid()) {
            Assert.assertTrue(closurePendingIssuesScreen.isTxtCancelPendingIssuesVisible());
        } else {
            genericScreen.compareScreenTextsWithJson(message);
        }
    }

    @E("e exibida a opcao quero encerrar minha conta")
    public void eExibidaOpcaoQueroEncerrarMinhaConta() {
        Assert.assertTrue(closureAccountScreen.btnIsEnable());
    }

    @Quando("clico no botao Quero encerrar minha conta")
    public void clicoNoBotaoQueroEncerrarMinhaConta() {
        closureAccountScreen.clickOnCloseMyAccount(TXT_BTN_CLOSE_ACCOUNT);
    }

    @Entao("sera redirecionado para a tela Qual o motivo do cancelamento")
    public void seraRedirecionadoParaTelaQualMotivoDoCancelamento() {
        Assert.assertTrue(accountReasonsForClosureScreen.isTextReasonCancellationVisible());
    }

    @Quando("seleciono o primeiro motivo")
    public void selecionoOPrimeiroMotivo() {
        accountReasonsForClosureScreen.clickOnFirstReason();
    }

    @Quando("seleciono outro motivo")
    public void selecionoOutroMotivo() {
        accountReasonsForClosureScreen.clickOnReasonOther();
    }

    @Entao("informo a descricao do motivo {string}")
    public void informoDescricaoDoMotivo(String descMotivo) {
        accountReasonsForClosureScreen.inputReasonOther(descMotivo);
    }

    @Quando("clico no botao Encerrar Conta na tela de pendencias")
    public void clicoNoBotaoEncerrarContaNaTelaDePendencias() {
        closurePendingIssuesScreen.clickOnCancelAccount(OPTION_CLOSE_ACCOUNT);
    }

    @Entao("sera redirecionado para a tela Termos de cancelamento da conta")
    public void seraRedirecionadoParaTelaTermosDeCancelamentoDeConta() {
        Assert.assertTrue(closureAccountTermsScreen.isTxtClosureTermsDisplayed());
    }

    @E("a checkbox dos termos esta desmarcada")
    public void aCheckboxDosTermosEstaDesmarcada() {
        Assert.assertFalse(closureAccountTermsScreen.isCheckboxChecked());
    }

    @Quando("clico no botao Continuar da tela de motivos")
    public void clicoNoBotaoContinuarDaTelaDeMotivos() {
        accountReasonsForClosureScreen.clickOnContinue();
    }

    @Quando("clico em aceitar os termos de cancelamento")
    public void clicoEmAceitarOsTermosDeCancelamento() {
        closureAccountTermsScreen.setCheckboxEncerramento();
    }

    @E("o botao Encerrar Conta esta desabilitado na tela de pendencias")
    public void oBotaoEncerrarContaEstaDesabilitadoNaTelaDePendencias() {
        if (System.getProperty(PLATFORM_NAME).equals("Android")) {
            Assert.assertFalse(closurePendingIssuesScreen.btnCancelIsEnabled());
        }
    }

    @E("estou na tela de Termos de cancelamento da conta")
    public void estouNaTelaDeTermosDeCancelamentoDaConta() {
        // Access account closure and proceed
        estouNaTelaEncerrarConta();
        closureAccountScreen.clickOnCloseMyAccount(TXT_BTN_CLOSE_ACCOUNT);

        // Selecting the first account closure reason
        selecionoOPrimeiroMotivo();
        clicoNoBotaoContinuarDaTelaDeMotivos();

        // Checking if you are in the account closure terms step
        Assert.assertTrue(closureAccountTermsScreen.isTxtClosureTermsDisplayed());
    }

    @E("estou na tela de Termos de cancelamento da conta com cartao multiplo")
    public void estouNaTelaDeTermosDeCancelamentoDaContaComCartaoMultiplo() {
        // Access account closure and proceed to card cancellation notice
        estouNaTelaEncerrarConta();
        closureAccountScreen.clickOnCloseMyAccount(TXT_BTN_CLOSE_ACCOUNT);
        clicoNoBotaoContinuarNaTelaDeAvisoDeCancelamentoDoCartao();

        // Selecting the first account closure reason
        selecionoOPrimeiroMotivo();
        clicoNoBotaoContinuarDaTelaDeMotivos();

        // Checking if you are in the account closure terms step
        Assert.assertTrue(closureAccountTermsScreen.isTxtClosureTermsDisplayed());
    }
}
