package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.ActivateTokenScreen;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class ActivateTokenSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    private ActivateTokenScreen activateTokenScreen;

    public ActivateTokenSteps() {
        activateTokenScreen = new ActivateTokenScreen();
    }

    @Quando("clico em ativar token")
    public void clicoEmAtivarToken() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(activateTokenScreen.isTitleActivateTokenDisplayed());
            Assert.assertTrue(activateTokenScreen.isDescriptionTokenDisplayed());
            Assert.assertTrue(activateTokenScreen.isBtnWhatIsTokenDisplayed());
            activateTokenScreen.clickActivateToken();
        }
    }
}
