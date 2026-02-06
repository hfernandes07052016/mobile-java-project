package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.ForgotPasswordSMSTokenScreen;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class ForgotPasswordSMSTokenSteps {

    private ForgotPasswordSMSTokenScreen forgotPasswordSMSTokenScreen;

    public ForgotPasswordSMSTokenSteps() {
        forgotPasswordSMSTokenScreen = new ForgotPasswordSMSTokenScreen();
    }

    @Entao("valido que a tela para receber o codigo via sms foi carregada com sucesso")
    public void validoQueATelaParaReceberOCodigoViaSmsFoiCarregadaComSucesso() {
        Assert.assertTrue(forgotPasswordSMSTokenScreen.isImgDisplayed());
        Assert.assertTrue(forgotPasswordSMSTokenScreen.isLabelSubTitleDisplayed());
        Assert.assertEquals("Não se preocupe, vamos ajudar a recuperar a sua senha.",
                forgotPasswordSMSTokenScreen.getLabelSubTitleText());
        Assert.assertTrue(forgotPasswordSMSTokenScreen.isLabelDescriptionDisplayed());
    }

    @Quando("clico no botao para receber novo codigo via sms")
    public void clicoNoBotaoParaReceberNovoCodigoViaSms() {
        forgotPasswordSMSTokenScreen.clickButtonGetSmsToken();
    }
}
