package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.InsertPasswordScreen;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class PasswordSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    private InsertPasswordScreen passwordScreen;

    public PasswordSteps() {
        passwordScreen = new InsertPasswordScreen();
    }

    @Quando("informo a senha do cartao")
    public void informoASenhaDoCartao() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(passwordScreen.isTxtPasswordDisplayed());
            passwordScreen.enterPassword();
        }
    }
}
