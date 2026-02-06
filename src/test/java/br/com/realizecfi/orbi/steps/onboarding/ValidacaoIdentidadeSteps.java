package br.com.realizecfi.orbi.steps.onboarding;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.onboarding.ConductorService;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import br.com.realizecfi.orbi.screens.identity.RecoveryPasswordScreen;
import br.com.realizecfi.orbi.screens.onboarding.CreateYourAccessPasswordScreen;
import br.com.realizecfi.orbi.screens.onboarding.FirstAccessScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;

import java.io.IOException;

public class ValidacaoIdentidadeSteps {
    private static final String PAYLOAD = "payload";
    private static final String PHONE = "phone";
    private static final String MESSAGE = "message";
    private static final String DIGIT = "\\D";
    private String token;
    private String email;
    private String cellPhoneNumber;
    private String messageToken;
    private final String wrongCode = "123456";
    private FirstAccessScreen firstAccessScreen;
    private GenericScreen genericScreen;
    private RecoveryPasswordScreen recoveryPasswordScreen;
    private BaseScreen baseScreen;
    private AuthenticationService authenticationService;
    private CreateYourAccessPasswordScreen createYourAccessPasswordScreen;

    public ValidacaoIdentidadeSteps() {
        firstAccessScreen = new FirstAccessScreen();
        genericScreen = new GenericScreen();
        recoveryPasswordScreen = new RecoveryPasswordScreen();
        baseScreen = new BaseScreen();
        authenticationService = new AuthenticationService();
        createYourAccessPasswordScreen = new CreateYourAccessPasswordScreen();
    }

    @E("clico botao Primeiro acesso")
    public void clicarBotaoPrimeiroAcesso() {
        firstAccessScreen.clickFirstAccess();
    }

    @Quando("solicito o envio do código via {string}")
    public void solicitaEnvioTokenPorEmail(String type) {
        firstAccessScreen.clickSendCode(type);
    }

    @E("extraio o token da mensagem do kafka para email")
    public void extraioUmTokenDoKafkaEmail() {
        JSONArray json = new JSONArray(AppiumDriverManager.shared().getResponse().getBody().asString());

        for (int i = 0; i < json.length(); i++) {
            JSONObject obj = new JSONObject(json.getString(i));
            JSONObject payload = obj.getJSONObject(PAYLOAD);
            JSONObject bodyParams = payload.getJSONObject("bodyParams");
            JSONArray recipients = payload.getJSONArray("recipients");
            email = recipients.toString();

            if (email.contains(ConductorService.personUtil.getEmail())) {
                token = bodyParams.getString("token");
            }
        }
    }

    @E("extraio o token da mensagem do kafka para sms")
    public void extraioUmTokenDoKafkaSms() {
        JSONArray json = new JSONArray(AppiumDriverManager.shared().getResponse().getBody().asString());

        for (int i = 0; i < json.length(); i++) {
            JSONObject obj = new JSONObject(json.getString(i));
            JSONObject payload = obj.getJSONObject(PAYLOAD);
            cellPhoneNumber = payload.getString(PHONE);
            messageToken = payload.getString(MESSAGE);

            if (cellPhoneNumber.contains(ConductorService.personUtil.getCellPhone())) {
                token = messageToken.replaceAll(DIGIT, "");
            }
        }
    }

    @E("extraio o token da mensagem do kafka para sms do contato default")
    public void extraioUmTokenDoKafkaSmsDefault() {
        JSONArray json = new JSONArray(AppiumDriverManager.shared().getResponse().getBody().asString());

        for (int i = 0; i < json.length(); i++) {
            JSONObject obj = new JSONObject(json.getString(i));
            JSONObject payload = obj.getJSONObject(PAYLOAD);
            cellPhoneNumber = payload.getString(PHONE);
            messageToken = payload.getString(MESSAGE);
            String cellphoneDefault = "51999996666";

            if (cellPhoneNumber.contains(cellphoneDefault)) {
                token = messageToken.replaceAll(DIGIT, "");
            }
        }
    }

    @E("extraio o token da mensagem do kafka para sms com usuario nao cadastrado")
    public void extraioUmTokenDoKafkaSmsUsuarioNaoCadastrado() {
        JSONArray json = new JSONArray(AppiumDriverManager.shared().getResponse().getBody().asString());

        for (int i = 0; i < json.length(); i++) {
            JSONObject obj = new JSONObject(json.getString(i));
            JSONObject payload = obj.getJSONObject(PAYLOAD);
            cellPhoneNumber = payload.getString(PHONE);
            messageToken = payload.getString(MESSAGE);

            if (cellPhoneNumber.contains(ConductorService.personUtil.getCellPhone())) {
                token = messageToken.replaceAll(DIGIT, "");
            }
        }
    }

    @Entao("deve ser apresentada a mensagem {string}")
    public void deveVerAMensagem(String message) {
        Assert.assertTrue(baseScreen.findElementByText(message).isDisplayed());
    }

    @Quando("insiro o codigo enviado para o usuario")
    public void insiroCodigoEnviadoParaUsuario() {
        if (baseScreen.platformNameIsIos()) {
            createYourAccessPasswordScreen.writeAndContinueIOS(token);
        } else {
            createYourAccessPasswordScreen.writeAndContinueAndroid(token);
        }
    }

    @Quando("insiro o token para validacao incorreto")
    public void inserirToken() {
        if (baseScreen.platformNameIsIos()) {
            createYourAccessPasswordScreen.writeAndContinueIOS(wrongCode);
        } else {
            createYourAccessPasswordScreen.writeAndContinueAndroid(wrongCode);
        }
    }

    @Entao("verifico a mensagem informando que o cliente ja tem cadastro {string}")
    public void verificaMensagemJaCadastrado(String message) throws IOException {
        genericScreen.comparePartOfTextsWithJson(message);
    }

    @Entao("verifico a mensagem informando que o cliente nao tem cadastro {string}")
    public void verificaMensagemNaoCadastrado(String message) throws IOException {
        genericScreen.comparePartOfTextsWithJson(message);
    }

    @E("que me autentico na API de BackEnd")
    public void autenticacaoBackend() {
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());
    }
}
