package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.home.OrbiHomeService;
import br.com.realizecfi.orbi.base.util.DateTimeUtil;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.home.HomeMyAccountScreen;
import br.com.realizecfi.orbi.screens.home.HomeNotificationsScreen;
import br.com.realizecfi.orbi.screens.home.HomeScreen;
import br.com.realizecfi.orbi.screens.identity.LoginScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.io.IOException;
import java.text.ParseException;

public class HomeMessageMenageSteps {

    private static final String TITLE = "Nova Mensagem";
    private final OrbiHomeService orbiHomeService;
    private final HomeScreen homeScreen;
    private final LoginScreen loginScreen;
    private final HomeMyAccountScreen homeMyAccountScreen;
    private final HomeNotificationsScreen homeNotificationsScreen;
    private final String accountID = "4666dde5-51bb-4d16-9217-dfe2c2bae2e6";
    private final String personID = "735f34f5-bf3c-4a6d-b64c-5cd6147c37db";
    private String message;
    private String messageDateTime;

    public HomeMessageMenageSteps() throws IOException {
        orbiHomeService = new OrbiHomeService();
        homeScreen = new HomeScreen();
        loginScreen = new LoginScreen();
        homeMyAccountScreen = new HomeMyAccountScreen();
        homeNotificationsScreen = new HomeNotificationsScreen();
    }

    @Dado("que possuo uma mensagem no mural de notificacoes")
    public void verificarSePossuiMensagemNoMuralDeNotificacoesHome() {
        homeNotificationsScreen.refreshNotifications();
        Assert.assertTrue(homeScreen.notificationWarningIcon());
    }

    @Entao("que nao possuo uma mensagem no mural de notificacoes")
    public void verificarSeNaoPossuiMensagemNoMuralDeNotificacoesHome() throws InterruptedException {
        Assert.assertFalse(homeScreen.notificationWarningIcon());
    }

    @Dado("que aceite receber notificacoes mensagens no mural")
    public void aceitarReceberNotificacoesMensagensNoMural() {
        homeScreen.clickAllowNotificationPermission();
    }

    @Quando("clico no botao ok do banner de pix")
    public void clicarNoBotaoOkDoBannerDePix() {
        if (loginScreen.isVisibletxtToolBar()) {
            loginScreen.pixInformationScreen();
        }
    }

    @Quando("clico no botao ok do banner de redimento automatico da conta")
    public void clicarNoBotaoOkDoBannerDeRedimentoAutomatico() {
        if (loginScreen.platformNameIsAndroid() && loginScreen.isVisibletxtToolBar()) {
            loginScreen.automaticEarningsInformationScreen();
        }
    }

    @Quando("clico no botao de notificacoes")
    public void clicarNoBotaoDeNotificacoes() {
        homeMyAccountScreen.validateTitleMyAccountHome();
        homeMyAccountScreen.clickOnNotification();
    }

    @E("visualizo o horario da mensagem mais recente")
    public void visualizarHorarioDaMensagemMaisRecente() throws ParseException {
        Assert.assertEquals(homeNotificationsScreen.getHourNotification(),
                messageDateTime);
    }

    @Quando("clico na mensagem mais recente")
    public void clicarNaMensagemMaisRecente() {
        homeNotificationsScreen.selectMessageForList();
    }

    @E("envio uma mensagem para o mural de notificacoes")
    public void enviarPushDeMensagem() throws ParseException {
        message = "Notificação " + MathUtil.getRandomNumber(MathUtil.TEN_MILLION);
        AppiumDriverManager.shared().setRequest(new AuthenticationService().getAccessTokenBackEnd());
        AppiumDriverManager.shared().setResponse(
                orbiHomeService.sendPushNotification(accountID, personID, message, TITLE));
        messageDateTime = new DateTimeUtil().formatHourNotifications();
    }

    @E("valido a mensagem enviada")
    public void validarMensagemEnviada() {
        Assert.assertEquals(message, homeNotificationsScreen.getMessageNotification());
    }

    @E("retorno para a tela anterior de notificacoes")
    public void retornarParaATelaAnteriorDeNotificacoes() {
        homeNotificationsScreen.clickBackButton();
        Assert.assertTrue(homeNotificationsScreen.notificationLabel());
    }

    @Entao("entao deleto a mensagem mais recente do mural de notificacoes")
    public void deletarMensagemMaisRecenteMuralNotificacoes() {
        homeNotificationsScreen.deleteFirstMessageNotification();
    }

    @Entao("valido o texto de que nao possuo novas mensagens {string}")
    public void validarTextoDeQueNaoPossuoNovasMensagens(String text) {
        while (!homeNotificationsScreen.isDisplayedMessageListEmpty()) {
            homeNotificationsScreen.deleteFirstMessageNotification();
            homeNotificationsScreen.clickBackButton();
            homeMyAccountScreen.clickOnNotification();
        }

        Assert.assertTrue(homeNotificationsScreen.isDisplayedMessageListEmpty());
        Assert.assertEquals(text, homeNotificationsScreen.getTextFromEmptyMessageList());
    }
}
