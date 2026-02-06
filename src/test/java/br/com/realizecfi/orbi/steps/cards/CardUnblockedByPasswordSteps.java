package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.CardUnblockByPasswordScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CardUnblockedByPasswordSteps {

    private CardUnblockByPasswordScreen cardUnblockByPasswordScreen;

    public CardUnblockedByPasswordSteps() {
        cardUnblockByPasswordScreen = new CardUnblockByPasswordScreen();
    }

    @Entao("valido que a tela de cartao desbloqueado com sucesso carregou")
    public void validoQueATelaDeCartaoDesbloqueadoComSucessoCarregou() {
        Assert.assertTrue(cardUnblockByPasswordScreen.isTitleScreenDisplayed());
        Assert.assertTrue(cardUnblockByPasswordScreen.isImgViewDisplayed());
        Assert.assertTrue(cardUnblockByPasswordScreen.isDescriptionCardUnblockedDisplayed());
        Assert.assertEquals("Você já pode voltar a utilizar seu cartão utilizando a senha nova "
                + "que acabou criar, ok?", cardUnblockByPasswordScreen.getDescritpionCardUnblockedText());
    }

    @Quando("na tela de cartao desbloqueado com sucesso clico em ok")
    public void naTelaDeCartaoDesbloqueadoComSucessoClicoEmOk() {
        cardUnblockByPasswordScreen.clickOkBtn();
    }
}
