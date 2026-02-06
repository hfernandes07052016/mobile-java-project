package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.CardNewPasswordConfirmationScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class CardNewPasswordConfirmationSteps {

    private CardNewPasswordConfirmationScreen cardNewPasswordConfirmationScreen;

    public CardNewPasswordConfirmationSteps() {
        cardNewPasswordConfirmationScreen = new CardNewPasswordConfirmationScreen();
    }

    @Entao("estou na tela de confirmar a senha do novo cartao")
    public void estouNaTelaDeConfirmarASenhaDoNovoCartao() {
        Assert.assertTrue(cardNewPasswordConfirmationScreen.btnBackIsDisplayed());
        Assert.assertTrue(cardNewPasswordConfirmationScreen.txtCardNewPasswordConfirmationTitleIsDisplayed());
        Assert.assertTrue(cardNewPasswordConfirmationScreen.txtCardNewPasswordConfirmationDescriptionIsDisplayed());
        Assert.assertTrue(cardNewPasswordConfirmationScreen.txtFieldNewPasswordConfirmationIsDisplayed());
    }

    @E("valido que o titulo da tela de confirmar senha esta correto")
    public void validoQueOTituloDaTelaDeConfirmarSenhaEstaCorreto() {
        Assert.assertEquals("Digite novamente a senha criada",
            cardNewPasswordConfirmationScreen.getTxtCardNewPasswordConfirmationTitle());
    }

    @E("valido que a descricao da tela de confirmar senha esta correta")
    public void validoQueADescricaoDaTelaDeConfirmarSenhaEstaCorreta() {
        Assert.assertEquals("Repita os dígitos da senha que acabou de criar e pronto... já pode usar seu cartão novo!",
            cardNewPasswordConfirmationScreen.getTxtCardNewPasswordConfirmationDescription());
    }
}
