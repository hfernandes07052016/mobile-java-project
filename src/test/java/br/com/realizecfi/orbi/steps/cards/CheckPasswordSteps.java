package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BffAuthenticationService;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.cards.CheckPasswordScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CheckPasswordSteps {

    private static final Integer STATUS_CODE_200 = 200;

    private final CheckPasswordScreen checkPasswordScreen;
    private PropertiesUtil propertiesUtil;

    private CardsService cardsService;

    public CheckPasswordSteps() {
        checkPasswordScreen = new CheckPasswordScreen();
        propertiesUtil = new PropertiesUtil();
        cardsService = new CardsService();
    }

    @Entao("valido que a tela mostrando a senha do cartao do cliente foi carregada com sucesso")
    public void validoQueATelaMostrandoASenhaDoCartaoDoClienteFoiCarregadaComSucesso() {
        Assert.assertTrue(checkPasswordScreen.isPasswordLabelSubtitleDisplayed());
        Assert.assertEquals("Sua senha transacional é:", checkPasswordScreen.getPasswordLabelSubtitlText());
        Assert.assertTrue(checkPasswordScreen.isTxtPasswordDisplayed());

        propertiesUtil = new PropertiesUtil();
        String deviceId = "2137645387";
        String username = propertiesUtil.getPropertyByName("default_user_cards");
        String password = propertiesUtil.getPropertyByName("default_password_cards");
        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
        // Consulta Id do Cartao
        cardsService = new CardsService();
        AppiumDriverManager.shared().setResponse(cardsService.getCardByCardType("PHYSICAL_CREDIT"));
        AppiumDriverManager.shared().getResponse().then().statusCode(STATUS_CODE_200);
        String cardId = AppiumDriverManager.shared().getResponse().jsonPath().getString("content.id[0]");
        // Consulta Password do Cartao no BFF
        AppiumDriverManager.shared().setResponse(cardsService.checkPassword(cardId));
        AppiumDriverManager.shared().getResponse().then().statusCode(STATUS_CODE_200);
        String cardPassword = AppiumDriverManager.shared().getResponse().jsonPath().getString("password");
        // Valida password
        Assert.assertEquals(cardPassword, checkPasswordScreen.getPasswordText());

        Assert.assertTrue(checkPasswordScreen.isLabelTimeDescriptioDisplayed());
        Assert.assertTrue(checkPasswordScreen.getLabelTimetext().contains("A visualização expira em"));
    }

    @Quando("clico no botao voltar ao inicio na tela de visualizacao da senha")
    public void clicoNoBotaoVoltarAoInicioNaTelaDeVisualizacaoDaSenha() {
        checkPasswordScreen.clickBackToHome();
    }
}
