package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.SecurityTokenScreen;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class SecurityTokenSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    private SecurityTokenScreen securityTokenScreen;

    public SecurityTokenSteps() {
        securityTokenScreen = new SecurityTokenScreen();
    }

    @Quando("clico em Continuar")
    public void clicoEmContinuar() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(securityTokenScreen.isBtnContinueDisplayed());
            Assert.assertTrue(securityTokenScreen.isTxtSecurityTokenDisplayed());
            Assert.assertTrue(securityTokenScreen.isDescriptionSecurityTokenDisplayed());
            securityTokenScreen.clickBtnContinue();
        }
    }
}
