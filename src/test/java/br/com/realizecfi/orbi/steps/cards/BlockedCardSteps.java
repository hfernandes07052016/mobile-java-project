package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.BlockedCardScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class BlockedCardSteps {

    private BlockedCardScreen blockedCardScreen;

    public BlockedCardSteps() {
        blockedCardScreen = new BlockedCardScreen();
    }

    @Entao("valido que a tela informando que o cartao foi bloqueado por tentativas de senha incorreta carregou com sucesso")
    public void validoQueATelaInformandoQueOCartaoFoiBloqueadoPorTentativasDeSenhaIncorretaCarregouComSucesso() {
        Assert.assertTrue(blockedCardScreen.isTitleScreenDisplayed());
        Assert.assertEquals("Seu cartão foi bloqueado", blockedCardScreen.getTextTitleScreen());

        Assert.assertTrue(blockedCardScreen.isLabelCardBlockedDisplayed());
        Assert.assertEquals("Cartão Bloqueado", blockedCardScreen.getTextLabelCardBlocked());

        Assert.assertTrue(blockedCardScreen.isDescriptionCardBlockedDisplayed());
        Assert.assertEquals("Para sua segurança, o seu cartão de crédito/débito foi temporariamente bloqueado. "
                + "Isso ocorreu devido a várias tentativas de senha incorretas em estabelecimentos. "
                + "Para desbloquear agora e redefinir ou recuperar sua senha, clique no botão abaixo.",
                blockedCardScreen.getTextDescriptionCardBlocked());

        Assert.assertTrue(blockedCardScreen.isLabelUnblockCodeDisplayed());
        Assert.assertEquals("Código para desbloqueio", blockedCardScreen.getTextLabelUnblockCode());

        Assert.assertTrue(blockedCardScreen.isDescriptionUnblockCodeDisplayed());
        Assert.assertEquals("Tocando no botão abaixo você inicia o processo de desbloqueio do seu cartão. "
                + "Na próxima tela, insira o código que será enviado para seu número de celular cadastrado conosco.",
                blockedCardScreen.getTextDescriptionUnblockCode());
    }

    @Quando("na tela informando bloqueio do cartao por senha invalida clico em desbloquear o cartao")
    public void naTelaInformandoBloqueioDoCartaoPorSenhaInvalidaClicoEmDesbloquearOCartao() {
        blockedCardScreen.clickBtnUnblockCard();
    }
}
