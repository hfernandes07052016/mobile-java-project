package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.OrbiBankCardConfigForgotPasswordScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class OrbiBankCardConfigForgotPasswordSteps {

    OrbiBankCardConfigForgotPasswordScreen orbiBankCardConfigForgotPasswordScreen;

    public OrbiBankCardConfigForgotPasswordSteps() {
        orbiBankCardConfigForgotPasswordScreen = new OrbiBankCardConfigForgotPasswordScreen();
    }

    @Entao("valido que a tela de Esqueci minha Senha foi carregada com sucesso")
    public void validoQueATelaDeEsqueciMinhaSenhaFoiCarregadaComSucesso() {
        Assert.assertTrue(orbiBankCardConfigForgotPasswordScreen.isImageViewDisplayed());
        Assert.assertTrue(orbiBankCardConfigForgotPasswordScreen.isScreenDescriptionDisplayed());
        Assert.assertTrue(orbiBankCardConfigForgotPasswordScreen.isBtnCreateNewPasswordDisplayed());
    }

    @Quando("clico no botao Criar nova Senha")
    @Quando("clico no botao para receber um codigo SMS")
    public void clicoNoBotaoCriarNovaSenha() {
        orbiBankCardConfigForgotPasswordScreen.clickCreateNewPassword();
    }
}
