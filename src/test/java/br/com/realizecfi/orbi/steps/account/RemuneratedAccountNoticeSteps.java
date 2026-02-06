package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.RemuneratedAccountNoticeScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class RemuneratedAccountNoticeSteps {

    private static final String CONTENT_1 = "É seguro e gratuito";
    private static final String CONTENT_2 = "Melhor que a poupança";
    private static final String CONTENT_3 = "Sempre disponível";
    private final RemuneratedAccountNoticeScreen remuneratedAccountNoticeScreen;

    public RemuneratedAccountNoticeSteps() {
        remuneratedAccountNoticeScreen = new RemuneratedAccountNoticeScreen();
    }

    @Entao("valido que estou na tela informativa de rendimento da conta")
    public void validoQueEstouNaTelaInformativaDeRendimentoDaConta() {
        Assert.assertTrue(remuneratedAccountNoticeScreen.findElementByText(CONTENT_1).isDisplayed());
        Assert.assertTrue(remuneratedAccountNoticeScreen.findElementByText(CONTENT_2).isDisplayed());
        Assert.assertTrue(remuneratedAccountNoticeScreen.findElementByText(CONTENT_3).isDisplayed());
    }
}
