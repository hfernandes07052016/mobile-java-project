package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.TransactionalPasswordScreen;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class TransactionalPasswordSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    private TransactionalPasswordScreen transactionalPasswordScreen;

    public TransactionalPasswordSteps() {
        transactionalPasswordScreen = new TransactionalPasswordScreen();
    }

    @Quando("informo a senha transacional")
    public void informoSenhaTransacional() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(transactionalPasswordScreen.isTxtPasswordDisplayed());
            transactionalPasswordScreen.enterPassword();
        }
    }
}
