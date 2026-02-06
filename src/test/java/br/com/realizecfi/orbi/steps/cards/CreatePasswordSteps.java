package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.CreatePasswordScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class CreatePasswordSteps {

    private CreatePasswordScreen createPasswordScreen;

    public CreatePasswordSteps() {
        createPasswordScreen = new CreatePasswordScreen();
    }

    @Entao("na tela para cadastrar nova senha clico em continuar")
    public void naTelaParaCadastrarNovaSenhaClicoEmContinuar() {
        Assert.assertTrue(createPasswordScreen.isTitleScreenDisplayed());
        Assert.assertTrue(createPasswordScreen.isDescriptionPasswordDisplayed());
        Assert.assertEquals("Caso você digite a mesma senha que já tinha cadastrada, não tem problema. "
                + "Vamos considerar que você agora lembrou e deseja seguir com ela.",
                createPasswordScreen.getDescriptionPasswordText());
        createPasswordScreen.clickCreatePassword();
    }
}
