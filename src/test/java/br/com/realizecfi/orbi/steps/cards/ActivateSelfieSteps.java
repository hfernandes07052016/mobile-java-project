package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.ActivateSelfieScreen;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class ActivateSelfieSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    private ActivateSelfieScreen activateSelfieScreen;

    public ActivateSelfieSteps() {
        activateSelfieScreen = new ActivateSelfieScreen(); }

    @Quando("clico em autenticar minha senha")
    public void clicoEmAutenticarMinhaSenha() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(activateSelfieScreen.isTxtActivateSelfieDisplayed());
            Assert.assertTrue(activateSelfieScreen.isTxtDescriptionSelfieDisplayed());
            Assert.assertTrue(activateSelfieScreen.isBtnCancelDisplayed());
            activateSelfieScreen.clickAuthPassword();
        }
    }
}
