package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.HiringReasonScreen;
import br.com.realizecfi.orbi.screens.quickWithDrawal.ResultOfHiringScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class HiringReasonSteps {
    private HiringReasonScreen hiringReasonScreen;
    private ResultOfHiringScreen resultOfHiringScreen;

    public HiringReasonSteps() {
        hiringReasonScreen = new HiringReasonScreen();
        resultOfHiringScreen = new ResultOfHiringScreen();
    }

    @E("avanco no fluxo de Contratacao")
    public void avancoNoFluxoDeContratacao() {
        resultOfHiringScreen.swipeToDownCetDetails();
        Assert.assertTrue(resultOfHiringScreen.isReadAndAcceptedDisplayed());
        resultOfHiringScreen.clickAccepted();
        resultOfHiringScreen.clickBtnConclude();
    }

    @E("clico em Outros na tela motivo do saque")
    public void clicoEmOutrosNaTelaMotivoDoSaque() {
        hiringReasonScreen.clickAnotherReason();
    }

    @Entao("valido que o campo para inserir Motivo do Saque e exibido")
    public void validoQueOCampoParaInserirMotivoDoSaqueEExibido() {
        Assert.assertTrue(hiringReasonScreen.isEditiText());
    }

    @E("clico em Pular na tela Motivo do Saque")
    public void clicoEmPularNaTelaMotivoDoSaque() {
        Assert.assertTrue(hiringReasonScreen.isKnowYouBetter());
        Assert.assertTrue(hiringReasonScreen.isPayTheCreditCard());
        hiringReasonScreen.clickSkip();
    }

    @E("clico em Solucionar Dividas")
    public void clicoEmSolucionarDividas() {
        hiringReasonScreen.clickoptionSettleDebts();
    }

    @E("clico em Sair")
    public void clicoEmSair() {
        hiringReasonScreen.clickBtnButton();
    }

    @Entao("valido que a mensagem {string} e exibida na tela")
    public void validoQueAMensagemEExibidaNaTela(String text) {
        Assert.assertTrue(hiringReasonScreen.textApprovedMessage().contains(text));
    }
}
