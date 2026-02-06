package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.screens.cards.ForgotPasswordInfoScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class ForgotPasswordInfoSteps {

    private final ForgotPasswordInfoScreen forgotPasswordInfoScreen;

    public ForgotPasswordInfoSteps() {
        forgotPasswordInfoScreen = new ForgotPasswordInfoScreen();
    }

    @Entao("valido que a tela de informacao de visualizacao da senha do cartao foi carregada com sucesso")
    public void validoQueATelaDeInformacaoDeVisualizacaoDaSenhaDoCartaoFoiCarregadaComSucesso() {
        Assert.assertTrue(forgotPasswordInfoScreen.isLabelDescriptionDisplayed());
        Assert.assertEquals("Atenção, nós nunca solicitamos dados sensíveis por meio de mensagens ou ligações. "
                + "Como, por exemplo, número do cartão, código de segurança e senhas.\n"
                + "Nunca compartilhe suas senhas, combinado?", forgotPasswordInfoScreen.getLabelDescriptionText());
        Assert.assertTrue(forgotPasswordInfoScreen.isWarningLabelDescriptionDisplayed());
        Assert.assertEquals("Para alterar a senha, utilize um totem de autoatendimento em uma das Lojas "
                + "Renner.", forgotPasswordInfoScreen.getWarningLabelDescriptionText());
    }

    @Quando("clico em visualizar a senha do cartao")
    public void clicoEmVisualizarASenhaDoCartao() {
        forgotPasswordInfoScreen.clickToViewPassword();
    }
}
