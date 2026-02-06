package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.CardNewPasswordScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CardNewPasswordSteps {

    private CardNewPasswordScreen cardNewPasswordScreen;

    public CardNewPasswordSteps() {
        cardNewPasswordScreen = new CardNewPasswordScreen();
    }

    @Entao("estou na tela de definir a senha do novo cartao")
    public void estouNaTelaDeDefinirASenhaDoNovoCartao() {
        Assert.assertTrue(cardNewPasswordScreen.txtCardNewPasswordTitleIsDisplayed());
        Assert.assertTrue(cardNewPasswordScreen.txtCardNewPasswordDescriptionIsDisplayed());
        Assert.assertTrue(cardNewPasswordScreen.btnBackIsDisplayed());
        Assert.assertTrue(cardNewPasswordScreen.txtFieldNewPasswordIsDisplayed());
        Assert.assertTrue(cardNewPasswordScreen.txtPasswordTipsIsDisplayed());
    }

    @E("valido que o titulo da tela de nova senha esta correto")
    public void validoQueOTituloDaTelaEstaCorreto() {
        Assert.assertEquals("Agora crie uma senha de 4 dígitos", cardNewPasswordScreen.getTxtCardNewPasswordTitle());
    }

    @E("valido que a descricao da tela de nova senha esta correta")
    public void validoQueADescricaoDaTelaEstaCorreta() {
        Assert.assertEquals("Não vale digitar o mês e ano do seu nascimento, certo?",
            cardNewPasswordScreen.getTxtCardNewPasswordDescription());
    }

    @E("valido que o botao de dicas de senha esta correto")
    public void validoQueOBotaoDeDicasDeSenhaEstaCorreto() {
        Assert.assertEquals("Como criar uma senha válida e segura", cardNewPasswordScreen.getTxtPasswordTips());
    }

    @Quando("informo uma senha valida para o novo cartao")
    @Quando("informo uma nova senha valida")
    @Quando("confirmo a nova senha valida cadastrada para o cartao")
    public void informoUmaSenhaValidaParaONovoCartao() {
        cardNewPasswordScreen.inputCardNewPassword();
    }
}
