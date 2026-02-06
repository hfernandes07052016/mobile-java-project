package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.RetryRule;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.home.HomeMyAccountScreen;
import br.com.realizecfi.orbi.screens.home.HomeProfileScreen;
import br.com.realizecfi.orbi.screens.home.HomeScreen;
import br.com.realizecfi.orbi.screens.identity.LoginScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import org.junit.Rule;

public class HomeSteps {
    private static final String PIX = "Pix";
    @Rule
    public RetryRule retryRule = new RetryRule(MathUtil.THREE);
    private HomeScreen homeScreen;
    private LoginScreen loginScreen;
    private HomeMyAccountScreen homeMyAccountScreen;

    public HomeSteps() {
        homeScreen = new HomeScreen();
        loginScreen = new LoginScreen();
        homeMyAccountScreen = new HomeMyAccountScreen();
    }

    @Quando("estou na tela Home e valido todos elementos")
    public void estouNaTelaHomeEValidoTodosElementos() {
        homeScreen.validateAllScreenHome();
    }

    @Quando("estou na tela de Home do Orbi")
    public void estouNaTelaDeHomeDoOrbi() {
        Assert.assertTrue(homeScreen.isHomeScreenBtnMenuAccount());
        Assert.assertTrue(homeScreen.isHomeScreenBtnMenuCard());
        Assert.assertTrue(homeScreen.isHomeScreenBtnMenuHome());
        Assert.assertTrue(homeScreen.isHomeScreenLabelMeuCartao());
        Assert.assertTrue(homeScreen.isHomeScreenLabelSaldo());
    }

    @Entao("clico no botao Perfil do Usuario na Home")
    public void clicoNoBotaoPerfilDoUsuarioNaHome() {
        homeScreen.clickOnBtnHomeAccount();
    }

    @Entao("clico no botao Ajuda na Home")
    public void clicoNoBotaoAjudaNaHome() {
        homeScreen.clickOnBtnHelp();
    }

    @Entao("clico no botao do menu Home")
    public void clicoNoBotaoDoMenuHome() {
        homeScreen.clickOnMenuHome();
    }

    @Quando("clico no botao do menu Cartoes")
    public void clicoNoBotaoDoMenuCartoes() {
        homeScreen.clickOnMenuCard();
    }

    @Quando("clico no botao do menu Limite")
    public void clicoNoBotaoDoMenuLimite() {
        homeScreen.clickOnMenuLimit();
    }

    @E("clico para habilitar o ajuste automatico de limite")
    public void clicoParaHabilitarOAjusteAutomaticoDeLimite() {
        homeScreen.clickOnAutomaticLimitAdjustment();
    }

    @Entao("clico no botao do menu Conta")
    public void clicoNoBotaoDoMenuConta() {
        homeScreen.clickOnMenuAccount();
    }

    @Entao("estou na Home com a saudacao do usuario {string}")
    public void estouNaHomeComASaudacaoDoUsuario(String name) {
        homeScreen.validateNameHome(name);
    }

    @E("visualizo o saldo {string} do usuario na Home")
    public void clicoNoOlhoParaVisualizarOSaldoDoUsuario(String balanceValue) {
        homeScreen.validateBalanceValue(balanceValue);
    }

    @Entao("valido o anuncio {string} com texto {string}")
    public void validoOAnuncioComTexto(String lbTitleAnnouncements, String lbTextAnnouncements) {
        homeScreen.validateAnnouncementHome(lbTitleAnnouncements, lbTextAnnouncements);
    }

    @Entao("realizo o swipe no componente de anuncios da home")
    public void realizoOSwipeNoComponenteDeAnunciosDaHome() {
        homeScreen.swipeToAnnouncementHome();
    }

    @Entao("valido o componente de cartoes na Home")
    public void validoOComponenteDeCartoesNaHome() {
        homeScreen.validateCardComponent();
    }

    @E("valido que tem um valor de limite disponivel no cartao na Home")
    public void validoOLimiteDisponivelDeDoCartaoNaHome() {
        homeScreen.validateAvailableLimitValue();
    }

    @E("valido que tem um valor de fatura aberta no cartao na Home")
    public void validoOValorDaFaturaAbertaNoCartaoNaHome() {
        homeScreen.validateOpenBilletValue();
    }

    @E("valido o final do cartao {string} na Home")
    public void validoOFinalDoCartaoNaHome(String cardNumber) {
        homeScreen.validateCardNumber(cardNumber);
    }

    @Entao("realizo o swipe para baixo da home")
    public void realizoOSwipeParaBaixoDaHome() {
        homeScreen.swipeToDownHome();
    }

    @Entao("valido o atalho {string} na home")
    public void validoOAtalhoNaHome(String shortcut) {
        homeScreen.validateItemShortcutHome(shortcut);
    }

    @Entao("valido o componente de atalhos na home")
    public void validoOComponenteDeAtalhosNaHome() {
        homeScreen.validateShortcutHome();
    }

    @E("valido a tela de edicao de atalho da home")
    public void validoATelaDeEdicaoDeAtalhoDaHome() {
        homeScreen.validateScreenShortcutHome();
    }

    @E("me posiciono na Home e deslogo o usuario")
    public void mePosicionoNaHomeEDeslogoOUsuario() {
        homeScreen.clickOnMenuHome();
        homeScreen.validateScreenHome();
        homeScreen.clickOnBtnHomeAccount();
        homeMyAccountScreen.validateTitleMyAccountHome();
        homeMyAccountScreen.clickOnLogout();
        Assert.assertEquals("Você sempre poderá entrar novamente.", homeMyAccountScreen.validateMessageLogout());
        homeMyAccountScreen.clickOnLogoutConfirm();
        Assert.assertTrue(loginScreen.checkLoginScreen());
    }

    @Entao("a cliente e direcionada para a Home")
    public void validarDirecionamentoParaAHome() {
        homeScreen.validateScreenHome();
    }

    @Entao("valido mensagem de boas vindas na home")
    public void validarMensagemBoasVindas() {
        homeScreen.validateScreenHome();

        // TODO descomentar essas duas linha após correção no bug de nome da home
        //String expectedName = "Olá, " + StringUtils.substringBefore(ConductorService.personUtil.getName(), " ");
        //Assert.assertEquals(expectedName, homeScreen.getTextOlaName());
    }

    @Entao("valido que estou em home")
    public void validarEstouEmHome() {
        Assert.assertTrue(homeScreen.validateIsHomeScreenOnboarding());
    }

    @Entao("valido o aviso na home do app informando que o cartao esta bloqueado por tentativas incorretas de senha")
    public void validoOAvisoNaHomeDoAppInformandoQueOCartaoEstaBloqueadoPorTentativasIncorretasDeSenha() {
        Assert.assertTrue(homeScreen.isCardBlockedMessageDisplayed());
        Assert.assertEquals("Seu cartão está bloqueado. Toque no botão abaixo para desbloquear.",
                homeScreen.getTextCardBlocked());
    }

    @Quando("clico no botao para desbloquear o cartao bloqueado por senha invalida")
    public void clicoNoBotaoParaDesbloquearOCartaoBloqueadoPorSenha() {
        homeScreen.clickToUnblockCardBlockedByWrongPassword();
    }

    @E("visualizo o menu Orbi serviços")
    public void visualizoOMenuOrbiServicos() {
        Assert.assertTrue(homeScreen.validateMenuOrbiServices());
    }

    @Quando("clico no botao Veloe")
    public void clicoNoBotaoVeloe() {
        homeScreen.clickOnVeloeButton();
    }

    @Quando("clico no botao Orbi Bank Shopping")
    public void clicoNoBotaoObriBankShopping() {
        homeScreen.clickOnObriShoppingButton();
    }

    @E("valido o texto da veloe {string}")
    public void validoOTextoDaVeloe(String text) {
        Assert.assertEquals(text, homeScreen.getTitleVeloeScreen());
    }

    @E("valido o texto do Orbi Shopping {string}")
    public void validoOTextoDoOrbiShopping(String text) {
        Assert.assertEquals(text, homeScreen.getTitleOrbiShoppingScreen());
    }

    @Quando("navego ate o card de emprestimos")
    public void navegoAteOCardDeEmprestimos() {
        homeScreen.loanNavigate();
    }

    @E("clico no card de emprestimos")
    public void clicoNoCardDeEmprestimos() {
        homeScreen.clickCardLoad();
    }

    @Entao("o card de emprestimos e apresentado")
    public void oCardDeEmprestimosEApresentado() {
        homeScreen.swipeToLoanCard();
        homeScreen.validateCardLoan();
    }

    @Entao("verifico se pix e o primeiro atalho")
    public void verificarPrimeiroAtalho() {
        Assert.assertEquals(homeScreen.validatePixFirstShortcut(), PIX);
    }

    @Entao("tento mover segundo atalho para primeira posicao")
    public void moverSegundoAtalhoParaPrimeiraPosicao() {
        homeScreen.moveSecondShortcutToFirstPosition();
    }

    @Entao("verifico se pix e o primeiro atalho na home")
    public void verificarPrimeiroAtalhoHome() {
        new HomeProfileScreen().clickOnBackButton();
        Assert.assertEquals(homeScreen.validateTheFirstShortcutInHome(), PIX);
    }
}
