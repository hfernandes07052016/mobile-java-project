package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.TrackingDuplicateCardScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;

public class TrackingDuplicateCardSteps {

    private TrackingDuplicateCardScreen trackingDuplicateCardScreen;

    public TrackingDuplicateCardSteps() {
        trackingDuplicateCardScreen = new TrackingDuplicateCardScreen();
    }

    @Entao("estou na tela de Rastreio de Segunda via de Cartao Orbi")
    public void estouNaTelaDeRastreioDeSegundaViaDeCartaoOrbi() {
        Assert.assertTrue(trackingDuplicateCardScreen.txtTrackingDuplicateCardTitleIsDisplayed());
        Assert.assertTrue(trackingDuplicateCardScreen.txtTrackingDuplicateCardDescriptionIsDisplayed());
        Assert.assertTrue(trackingDuplicateCardScreen.txtTrackingDuplicateCardStepsIsDisplayed());
        Assert.assertTrue(trackingDuplicateCardScreen.btnUnblockDuplicateCardIsDisplayed());
        Assert.assertTrue(trackingDuplicateCardScreen.btnUnblockDuplicateCardDisplayed());
    }

    @Quando("clico no botao para Desbloquear o cartao")
    public void clicoNoBotaoParaDesbloquearOCartao() {
        trackingDuplicateCardScreen.clickBtnUnblockDuplicateCard();
    }

    @E("valido que o titulo da tela de rastreio esta correto")
    public void validoQueOTituloDaTelaDeRastreioEstaCorreto() {
        Assert.assertEquals("Segunda via do cartão", trackingDuplicateCardScreen.getTxtTrackingDuplicateCardTitle());
    }

    @E("valido que a descricao da tela de rastreio esta correta")
    public void validoQueADescricaoDaTelaDeRastreioEstaCorreta() {
        Assert.assertEquals("Acompanhe o progresso da chegada do seu cartão. Lembre-se que você precisa ter o cartão "
            + "em mãos para desbloqueá-lo.", trackingDuplicateCardScreen.getTxtTrackingDuplicateCardDescription());
    }

    @E("valido que a lista de etapas do cartao esta correta")
    public void validoQueAListaDeEtapasDoCartaoEstaCorreta() {
        List<String> expectedSteps = new ArrayList<>();
        expectedSteps.add("1. Cartão solicitado");
        expectedSteps.add("2. Cartão gravado");
        expectedSteps.add("3. Cartão pronto");
        expectedSteps.add("4. Cartão enviado");

        Assert.assertEquals(expectedSteps, trackingDuplicateCardScreen.getTrackingDuplicateCardSteps());
    }

    @E("valido que o texto do botao de desbloquear cartao esta correto")
    public void validoQueOTextoDoBotaoDeDesbloquearCartaoEstaCorreto() {
        Assert.assertEquals(trackingDuplicateCardScreen.getbtnUnblockDuplicateCardTxt(), "Desbloquear cartão");
    }
}
