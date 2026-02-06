package br.com.realizecfi.orbi.steps.identity;

import br.com.realizecfi.orbi.RetryRule;
import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.account.ContaOrbiScreen;
import br.com.realizecfi.orbi.screens.home.HomeScreen;
import br.com.realizecfi.orbi.screens.identity.LoginScreen;
import br.com.realizecfi.orbi.screens.onboarding.SenhaOrbiScreen;
import br.com.realizecfi.orbi.screens.pix.MenuPixScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.Assert;
import org.junit.Rule;

public class LoginOrbiSteps {
    private static final String SCREEN_CONTA = "Conta";
    private static final String CPF = "cpf";

    @Rule
    public RetryRule retryRule = new RetryRule(MathUtil.THREE);

    private final HomeScreen homeScreen;
    private final LoginScreen loginScreen;
    private final SenhaOrbiScreen senhaOrbiScreen;
    private final MathUtil mathUtil;
    private final ContaOrbiScreen contaOrbiScreen;
    private final PropertiesUtil propertiesUtil;
    private final MenuPixScreen menuPixScreen;
    private String cpfT;

    public LoginOrbiSteps() {
        propertiesUtil = new PropertiesUtil();
        homeScreen = new HomeScreen();
        loginScreen = new LoginScreen();
        senhaOrbiScreen = new SenhaOrbiScreen();
        mathUtil = new MathUtil();
        contaOrbiScreen = new ContaOrbiScreen();
        menuPixScreen = new MenuPixScreen();
    }

    @Quando("que me autentico no app Orbi utilizando o usuario {string}")
    public void checarQueMeAutenticoNoAppOrbiUtilizandoOUsuario(String cpf) {
        loginScreen.orbiLogin(cpf);
    }

    @Dado("que me autentico no app Orbi utilizando o usuario criado")
    public void queMeAutenticoNoAppOrbiUtilizandoOUsuarioCriado() {
        loginScreen.orbiLogin(AppiumDriverManager.shared().getTestData().get(CPF).toString());
    }

    @Dado("que estou na tela de login do orbi deslogada")
    public void informarQueEstouNaHomeDeslogada() {
        Assert.assertTrue(loginScreen.checkLoginScreen());
    }

    @E("insiro a senha {string} e clico em logar")
    public void insirirASenhaEClicoEmLogar(String password) {
        loginScreen.orbiLoginPassword(password);
    }

    @E("insiro a senha em uma conta existente {string} e clico em logar")
    public void insirirASenhaClicoLogar(String password) {
        loginScreen.orbiLoginManual(password);
    }

    @E("insiro a senha e clico em logar")
    public void insiroASenhaEClicoEmLogar() {
        loginScreen.orbiLoginPassword(mathUtil.DEFAULT_PASSWORD);
    }

    @Quando("valido a tela de PIX Saque")
    public void validarTelaPixSaque() {
        if (loginScreen.isVisibletxtToolBar()) {
            loginScreen.pixInformationScreen();
        }
    }

    @E("insiro uma senha invalida e clico em continuar")
    public void insiroSenhaInvalidaEClicoEmLogar() {
        loginScreen.orbiLoginManual(RandomStringUtils.randomNumeric(MathUtil.SIX));
    }

    @E("Clico no botao continuar na tela de login input senha novamente")
    @E("Clico no botao continuar na tela de login input senha")
    public void clicoEmContinuar() {
        loginScreen.clickContinueButton();
    }

    @E("que efetuo login no app com a cliente criada")
    public void queEfetuoLoginNoAppComAClienteCriada() {
        loginScreen.orbiLogin(AppiumDriverManager.shared().getTestData().get(CPF).toString());
        this.cpfT = AppiumDriverManager.shared().getTestData().get(CPF).toString();
    }

    @Entao("sou redirecionado para a tela de senha")
    @Entao("redireciona para a tela de senha")
    public void redirecionarParaATelaInsiraSuaSenhaDoApp() {
        Assert.assertTrue(senhaOrbiScreen.checkOrbiPasswordScreen());
    }

    @Entao("verifica mensagem de login {string}")
    public void verificarMessagem(String message) {
        if (message.isEmpty()) {
            homeScreen.validateScreenHome();
        } else {
            senhaOrbiScreen.checkDialogMessage(message);
        }
    }

    @Dado("estou logado no app com usuario {string} e senha {string} e estou no menu Conta")
    @Dado("que estou logado no app Orbi com usuario {string} e senha {string} e estou na tela Conta")
    public void queEstouLogadoNoAppOrbiComUsuarioESenhaEEstouNaTelaConta(String cpf, String password) {
        loginScreen.orbiLogin(propertiesUtil.getPropertyByName(cpf));
        loginScreen.orbiLoginPassword(propertiesUtil.getPropertyByName(password));
        homeScreen.clickOnMenuAccount();
        contaOrbiScreen.validateAccount(SCREEN_CONTA);
    }

    @Dado("estou logado no app com usuario {string} e senha {string} e estou na tela Home")
    @Dado("que estou logado no app Orbi com usuario {string} e senha {string} e estou na tela Home")
    public void queEstouLogadoNoAppOrbiComUsuarioESenhaEEstouNaTelaHome(String cpf, String password) {
        loginScreen.orbiLogin(propertiesUtil.getPropertyByName(cpf));
        loginScreen.orbiLoginPassword(propertiesUtil.getPropertyByName(password));
        homeScreen.validateScreenHome();
    }

    @E("informo a senha {string} e clico em continuar")
    public void queIncluoASenhaERealizoLogin(String password) {
        loginScreen.orbiLoginManual(propertiesUtil.getPropertyByName(password));
    }

    @Dado("estou logado no app Orbi com usuario {string} e senha {string}")
    @Dado("que estou logado no app Orbi com usuario {string} e senha {string}")
    public void queEstouLogadoNoAppOrbiComUsuarioESenha(String cpf, String password) {
        loginScreen.orbiLogin(propertiesUtil.getPropertyByName(cpf));
        loginScreen.orbiLoginPassword(propertiesUtil.getPropertyByName(password));
    }

    @E("que estou logado no app Orbi com usuario {string} e senha {string} e estou na tela Pix")
    public void queEstouLogadoNoAppOrbiComUsuarioESenhaEEstouNaTelaPix(String cpf, String password) {
        loginScreen.orbiLogin(propertiesUtil.getPropertyByName(cpf));
        loginScreen.orbiLoginPassword(propertiesUtil.getPropertyByName(password));
        menuPixScreen.validateBtnPix();
        menuPixScreen.clickOnMenuPix();
        menuPixScreen.clickVoltarHomePix();
    }

    @E("que estou logado no app Orbi com usuario {string} e senha {string} sendo primeiro acesso ao Pix")
    public void queEstouLogadoNoAppOrbiComUsuarioESenhaSendoPrimeiroAcessoAoPix(String cpf, String password) {
        loginScreen.orbiLogin(propertiesUtil.getPropertyByName(cpf));
        loginScreen.orbiLoginPassword(propertiesUtil.getPropertyByName(password));
        menuPixScreen.validateBtnPix();
        menuPixScreen.clickOnMenuPix();
    }

    @Quando("acesso a funcionalidade esqueci minha senha")
    public void acessarFuncionalidadeEsqueciMinhaSenha() {
        senhaOrbiScreen.clicarEsqueciMinhaSenha();
    }

    @Quando("acesso a funcionalidade esqueci minha senha apos digitar senha invalida")
    public void acessarFuncionalidadeEsqueciMinhaSenhaSenhaInvalida() {
        senhaOrbiScreen.clicarCriarNovaSenha();
    }

    @Quando("clico no botao tentar novamente")
    public void clicarBotaoTentarNovamente() {
        loginScreen.clickTryAgain();
    }

    @Quando("valido o titulo {string} e a mensagem de erro {string}")
    public void validarTituloMensagemErro(String titulo, String mensagem) {
        Assert.assertEquals(titulo, loginScreen.validateErrorTitle());
        Assert.assertEquals(mensagem, loginScreen.validateErrorMessage());
    }

    @Quando("fecho a janela de erro")
    public void fecharJanelaErro() {
        loginScreen.closeErrorMessageBox();
    }

    @Quando("valido a descricao {string}")
    public void validarDescricao(String descricao) {
        loginScreen.getContentDescription(descricao);
    }

    @Quando("valido a mensagem de login {string}")
    public void validarMensagemLogin(String mensagem) {
        Assert.assertEquals(mensagem, loginScreen.validateLblLoginError());
    }

    @Quando("valido o texto {string} da mensagem de erro de login")
    public void validarTextoMensagemErro(String mensagem) {
        Assert.assertTrue(mensagem.contains(loginScreen.validateTextLoginError()));
    }

    @Entao("clico no botao ate logo")
    public void clicoNoBotaoAteLogo() {
        loginScreen.getBtnAteLogo();
    }

    @Quando("valido a tela de login")
    public void validarTelaLogin() {
        loginScreen.checkLoginScreen();
    }
}
