package br.com.realizecfi.orbi.steps.onboarding;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.DB.MongoServiceDB;
import br.com.realizecfi.orbi.base.datasource.account.AccountService;
import br.com.realizecfi.orbi.base.datasource.person.PersonService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.base.util.PersonUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import br.com.realizecfi.orbi.screens.identity.CpfScreen;
import br.com.realizecfi.orbi.screens.identity.LoginScreen;
import br.com.realizecfi.orbi.screens.onboarding.*;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CriacaoDeContaOrbiUsuarioMCSteps {

    String personId;
    String accountId;
    private CpfScreen cpfScreen;
    private LoginScreen loginScreen;
    private SelfieScreen selfieScreen;
    private CadastralUpdateScreen cadastralUpdateScreen;
    private GenericScreen genericScreen;
    private CreateYourAccessPasswordScreen createYourAccessPasswordScreen;
    private WelcomeScreen welcomeScreen;
    private GeoLocationScreen geoLocationScreen;
    private BaseScreen baseScreen;
    private PersonUtil personUtil;
    private PersonService personService;
    private AccountService accountService;
    private MongoServiceDB mongoServiceDB;
    private final String multipleCardPassword = "7515";
    private final String fixedInvalidPassword = "123456";
    private final String fixedDdd = "53";
    private final String zipCode = "zipCode";
    private final String tip1 = "- Não repita a mesma senha que você recebeu com o seu cartão";
    private final String tip2 = "- A sua data de nascimento não é uma boa";
    private final String tip3 = "- Também não indicamos usar o seu CPF";
    private final String tip4 = "- Use 4 números diferentes e não sequenciais, tá bem?";
    private final String breakOneLine = "\n";
    private final String breakTwoLines = "\n\n";
    private final String androidTipsPswdMiltiple = tip1 + breakOneLine + tip2 + breakOneLine
            + tip3 + breakOneLine + tip4;
    private final String iosTipsPswdMiltiple = tip1 + breakTwoLines + tip2 + breakTwoLines
            + tip3 + breakTwoLines + tip4;
    private final String androidMsg = "Você digitou uma combinação de senha que não cumpriu os critérios de segurança.";

    public CriacaoDeContaOrbiUsuarioMCSteps() {
        cpfScreen = new CpfScreen();
        selfieScreen = new SelfieScreen();
        createYourAccessPasswordScreen = new CreateYourAccessPasswordScreen();
        cadastralUpdateScreen = new CadastralUpdateScreen();
        welcomeScreen = new WelcomeScreen();
        genericScreen = new GenericScreen();
        personUtil = new PersonUtil();
        loginScreen = new LoginScreen();
        geoLocationScreen = new GeoLocationScreen();
        baseScreen = new BaseScreen();
        personService = new PersonService();
        accountService = new AccountService();
        mongoServiceDB = new MongoServiceDB();
    }

    @Quando("a cliente insere o CPF")
    public void inserirCPFNaTelaInicial() {
        cpfScreen.inputCPF(AppiumDriverManager.shared().getTestData().get("cpf").toString());
    }

    @Quando("a cliente insere o CPF {string} e selecionar o botao Continuar")
    public void inserirCPFMultiploNaTelaInicial(String cpf) {
        cpfScreen.inputCPF(cpf);
        cpfScreen.clickTheContinueButton();
        genericScreen.waitToLoadPBar();
    }

    @Dado("cadastre a biometria 1:1")
    public void cadastreBiometria() throws InterruptedException {
        selfieScreen.takeSelfie();

        if (baseScreen.platformNameIsIos()) {
            baseScreen.grantPermissionForTheApp();
        }

        TimeUnit.SECONDS.sleep(MathUtil.FIVE);
    }

    @Quando("cadastra a senha para utilizar no login do App")
    public void cadastraSenhaParaUtilizarNoLoginApp() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbCreateYourPasswordScreen());
        createYourAccessPasswordScreen.inputPassword(MathUtil.DEFAULT_PASSWORD);
        createYourAccessPasswordScreen.inputPasswordConfirmation(MathUtil.DEFAULT_PASSWORD);
        createYourAccessPasswordScreen.clickBtnCreatePassword();
        Assert.assertTrue(welcomeScreen.validateTitleOfWelcomeScreen());
        welcomeScreen.clickBtnAcessarConta();

        if (welcomeScreen.platformNameIsIos() && loginScreen.isVisibletxtToolBar()) {
            loginScreen.pixInformationScreen();
        } else if (welcomeScreen.platformNameIsIos() && loginScreen.isVisibletxtToolBar()) {
            loginScreen.automaticEarningsInformationScreen();
        }
    }

    @Quando("redefine a senha para utilizar no login do App")
    public void redefinicaoSenhaParaUtilizarNoLoginApp() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbCreateYourPasswordScreen());
        createYourAccessPasswordScreen.inputPassword(MathUtil.DEFAULT_PASSWORD);
        createYourAccessPasswordScreen.inputPasswordConfirmation(MathUtil.DEFAULT_PASSWORD);
        createYourAccessPasswordScreen.clickBtnCreatePassword();
        Assert.assertTrue(welcomeScreen.validateTitleOfPasswordChangedSuccess());
        welcomeScreen.clickBtnAcessarConta();
    }

    @Quando("cadastra uma senha invalida para utilizar no login do App")
    public void cadastraSenhaInvalidaParaUtilizarNoLoginApp() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbCreateYourPasswordScreen());
        createYourAccessPasswordScreen.inputPassword(fixedInvalidPassword);
        createYourAccessPasswordScreen.inputPasswordConfirmation(fixedInvalidPassword);
        createYourAccessPasswordScreen.clickBtnCreatePassword();
    }

    @Entao("exibira um bottomSheet com a mensagem {string}")
    public void validarMensagemBottomSheet(String mensagem) {
        Assert.assertTrue(createYourAccessPasswordScreen.findElementByTextContains(mensagem).isDisplayed());
    }

    @Entao("exibira um bottomSheet informando que a senha não atende aos requisitos minimos")
    public void validarMensagemBottomSheet() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateBottomSheetPassWordInvalidrequirements());
    }

    @Entao("valido o titulo de dados pessoais {string}")
    public void validarTituloDadosPessoais(String titulo) {
        Assert.assertEquals(cadastralUpdateScreen.validateCostumerDetailsTitle(), titulo);
    }

    @Entao("cadastrar o telefone do usuario")
    public void cadastroTelefone() {
        cadastralUpdateScreen.inputPhone(fixedDdd + personUtil.getCellPhone());
        cadastralUpdateScreen.clickTheConfirmButton();
    }

    @Entao("cadastrar um {string} invalido do usuario")
    public void cadastrarTelefoneIvalido(String telefone) throws IOException {
        cadastralUpdateScreen.inputPhone(fixedDdd + telefone);

        if (cadastralUpdateScreen.platformNameIsAndroid()) {
            Assert.assertTrue(!cadastralUpdateScreen.validateTheConfirmButton());
        } else {
            Assert.assertTrue(!cadastralUpdateScreen.validateTheConfirmButtonEnabled());
        }
    }

    @Entao("cadastrar o numero {string} do usuario")
    public void cadastrarNumeroTelefoneIvalido(String telefone) {
        cadastralUpdateScreen.inputPhone(fixedDdd + telefone);
        cadastralUpdateScreen.clickTheConfirmButton();
    }

    @Entao("cadastrar o email do usuario")
    public void cadastroEmail() {
        cadastralUpdateScreen.inputEmail(personUtil.getEmail().trim());
        cadastralUpdateScreen.clickTheConfirmButton();
    }

    @Entao("cadastrar {string} invalido do usuario")
    public void cadastroEmailInvalido(String email) throws IOException {
        cadastralUpdateScreen.inputEmail(email);

        if (cadastralUpdateScreen.platformNameIsAndroid()) {
            Assert.assertTrue(!cadastralUpdateScreen.validateTheConfirmButton());
        } else {
            Assert.assertTrue(!cadastralUpdateScreen.validateTheConfirmButtonEnabled());
        }
    }

    @Entao("cadastrar o endereco do usuario")
    public void cadastroEndereco() {
        cadastralUpdateScreen.inputZipCode(personUtil.getAddress());
        cadastralUpdateScreen.clickTheContinueButton();
        cadastralUpdateScreen.inputAdress(personUtil.getAddress(), false);
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("cadastrar o cep do usuario")
    public void cadastroCep() {
        cadastralUpdateScreen.inputZipCode(personUtil.getAddress());
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("validar {string} cadastrando {string} invalido de um usuario")
    public void cadastroCepInvalido(String mensagem, String cep) throws IOException, InterruptedException {
        cadastralUpdateScreen.inputZipCode(new HashMap<>(Map.of(zipCode, cep)));

        if ("Informe um CEP válido".equals(mensagem)
                && cadastralUpdateScreen.platformNameIsAndroid()) {
            cadastralUpdateScreen.clickTheContinueButton();
            Assert.assertEquals(mensagem, cadastralUpdateScreen.getMensageZipCodeError());
        } else {
            TimeUnit.SECONDS.sleep(MathUtil.TEN);
            Assert.assertFalse(cadastralUpdateScreen.validateTheContinueButton());
        }
    }

    @Entao("cadastrar o {string} invalido do usuario")
    public void cadastrarOInvalidoDoUsuario(String numero) {
        cadastralUpdateScreen.inputNumber(numero);
        cadastralUpdateScreen.clickTheContinueButton();
        cadastralUpdateScreen.validateTheNumberErrorWarn();
    }

    @Entao("cadastrar o endereco do usuario com cep unico")
    public void cadastroCepUnico() {
        Map<String, String> addressUniqueZipCode = new HashMap<>(Map.of(
                zipCode, "96180000",
                "street", "Av. Pres. Vargas",
                "number", "409",
                "complement", "",
                "neighborhood", "Centro",
                "city", "Camaquã",
                "state", "RS"));
        cadastralUpdateScreen.inputZipCode(addressUniqueZipCode);
        cadastralUpdateScreen.clickTheContinueButton();
        cadastralUpdateScreen.inputAdress(addressUniqueZipCode, true);
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Quando("cadastrar a {string} do usuario")
    public void cadastrarOcupacaoDoUsuario(String ocupacao) {
        cadastralUpdateScreen.selectOcupation(ocupacao);
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("valido que o botao continuar esta desativado")
    public void validoQueOBotaoContinuarEstaDesativado() throws IOException {
        Assert.assertFalse(cadastralUpdateScreen.validateTheContinueButton());
    }

    @Entao("valido a tela de ocupacao")
    public void validarOcupacao() {
        cadastralUpdateScreen.validateOcupationScreen();
    }

    @Entao("valido a tela de patrimonio")
    public void validarPatrimonio() {
        cadastralUpdateScreen.validatePropertyValueScreen();
    }

    @Entao("cadastrar o patrimonio")
    public void cadastrarPatrimonio() {
        cadastralUpdateScreen.selectPropertyValue(MathUtil.FIVE_THOUSAND);
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("cadastrar o {int} do usuario")
    public void cadastrarPatrimonio(int patrimonio) {
        cadastralUpdateScreen.selectPropertyValue(patrimonio);
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("cadastrar a ocupacao")
    public void cadastrarOcupacao() {
        cadastralUpdateScreen.selectOcupation("assalariado");
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("ocupacao venha selecionada")
    public void ocupacaoSelecionada() {
        cadastralUpdateScreen.validateLblOcupationSelected();
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("patrimonio venha selecionado")
    public void patrimonioSelecionada() {
        cadastralUpdateScreen.validateLblPropertyValueSelected();
        cadastralUpdateScreen.clickTheContinueButton();
    }

    @Entao("confirmo que a proposta de conta esta em {string}")
    @Entao("confirmo que a proposta de conta foi {string}")
    public void confirmarProposta(String status) {
        cadastralUpdateScreen.validateProposalStatus(status);
    }

    @Entao("volto para tela de cpf apartir da primeira tela de biometria facial")
    public void voltarTelaCPF() {
        if (selfieScreen.platformNameIsAndroid()) {
            selfieScreen.backButton();
            selfieScreen.backButton();
        } else {
            selfieScreen.clickCloseButton();
            selfieScreen.clickBtnSim();
        }
    }

    @Entao("volto para tela de login unificado")
    public void voltarTelaLoginUnificado() {
        if (selfieScreen.platformNameIsAndroid()) {
            selfieScreen.backButton();
        } else {
            selfieScreen.clickCloseButton();
            selfieScreen.clickBtnSim();
        }
    }

    @Entao("clico na seta retroceder")
    @Entao("clico no botao fechar na tela de biometria facial")
    public void clicarSetaRetroceder() {
        if (selfieScreen.platformNameIsAndroid()) {
            selfieScreen.backButton();
        } else {
            selfieScreen.clickCloseButton();
            selfieScreen.clickBtnSim();
        }
    }

    @Entao("valido o popup com a mensagem {string}")
    public void validaMesangemPopup(String msg) {
        Assert.assertTrue(msg.contains(cadastralUpdateScreen.validateCancelPopupMessage()));
    }

    @Quando("valido o subtitulo {string}")
    public void validarSubtitulo(String msg) {
        geoLocationScreen.validateGeoLocationScreen();
        Assert.assertTrue(msg.contains(geoLocationScreen.validateSubTitleMessage()));
    }

    @Quando("permite acesso a localizacao")
    public void permiteAcessoALocalizacao() {
        geoLocationScreen.validateGeoLocationScreen();
        geoLocationScreen.clickTheAllowButton();
    }

    @Quando("nao permite acesso a localizacao")
    public void naoPermiteAcessoALocalizacao() {
        geoLocationScreen.validateGeoLocationScreen();
        geoLocationScreen.clickTheDenyButton();
    }

    @Quando("valido a mensagem de sucesso de conta aprovada {string}")
    public void validarTelaContaAprovada(String msg) throws IOException {
        genericScreen.comparePartOfTextsWithJson(msg);
        cadastralUpdateScreen.clickBtnLetsGo();
    }

    @Quando("valido a mensagem de sucesso de conta migration aprovada {string}")
    public void validarTelaContaAprovadaMigration(String msg) {
        Assert.assertTrue(msg.contains(cadastralUpdateScreen.validateAccountApprovedScreenMigration()));
        cadastralUpdateScreen.clickBtnLetsGo();
    }

    @Quando("valido a mensagem de sucesso de conta multiplo aprovada {string}")
    public void validarTelaContaAprovadaMultiplo(String msg) throws IOException {
        genericScreen.comparePartOfTextsWithJson(msg);
        cadastralUpdateScreen.clickBtnLetsGo();
    }

    @Quando("valido o titulo de criacao de senha cartao multiplo {string}")
    public void validarTituloCriacaoSenhaCartaoMultiplo(String msg) {
        Assert.assertTrue(msg.contains(createYourAccessPasswordScreen.validateTitileMultipleCardPassword()));
    }

    @Quando("verifico se o texto da tela de criacao de senha esta correto {string}")
    public void validarTextoTelaCriacaoSenha(String msg) throws IOException {
        genericScreen.comparePartOfTextsWithJson(msg);
    }

    @Quando("clico no botao como criar uma senha segura")
    public void clicarBotaoComoCriarSenhaSegura() {
        createYourAccessPasswordScreen.clickBtnHowToCreateMultipleCardPassword();
        Assert.assertTrue(createYourAccessPasswordScreen.validateTitleMultipleCardSafePasswordModal()
                .contains("Dicas de como criar uma senha válida e segura"));
    }

    @Entao("valido o texto do modal de criacao de senha segura do cartao multiplo")
    public void validarTextoModalCriacaoSenhaSeguraCartaoMultiplo() {
        if (baseScreen.platformNameIsAndroid()) {
            Assert.assertTrue(createYourAccessPasswordScreen.validateTextMultipleCardSafePasswordModal()
                    .contains(androidTipsPswdMiltiple));
        } else {
            Assert.assertTrue(createYourAccessPasswordScreen.validateTextMultipleCardSafePasswordModal()
                    .contains(iosTipsPswdMiltiple));
        }

        createYourAccessPasswordScreen.clickBtnOkMultipleCardSafePasswordModal();
    }

    @Entao("valido a mesnsagem de erro de senha divergente {string}")
    public void validarMensagemErroSenhaDivergente(String msg) {
        Assert.assertTrue(baseScreen.findElementByText(msg).isDisplayed());
    }

    @Entao("valido a mesnsagem de erro de senha divergente older{string}")
    public void validarMensagemErroSenhaDivergenteolder(String msg) {
        if (selfieScreen.platformNameIsAndroid()) {
            Assert.assertTrue(androidMsg.contains(createYourAccessPasswordScreen.validateLbMultipleCardsPasswordErrorAndroid()));
        } else {
            Assert.assertTrue(msg.contains(createYourAccessPasswordScreen.validateLbMultipleCardsPasswordError()));
        }
    }

    @Quando("insiro uma senha valida de 4 digitos")
    public void inserirSenhaValida() {
        createYourAccessPasswordScreen.inputMultipleCardPassword(multipleCardPassword);
        createYourAccessPasswordScreen.clickBtnContinuarMultipleCardPassword();
    }

    @Quando("insiro novamente a senha de 4 digitos para confirmacao")
    public void inserirConfirmacaoSenhaValida() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbMultipleCardPasswordConfirmationScreen());
        createYourAccessPasswordScreen.inputMultipleCardPassword(multipleCardPassword);
        createYourAccessPasswordScreen.clickBtnContinuarMultipleCardPassword();
    }

    @Quando("insiro uma senha de 4 digitos diferente para confirmacao")
    public void inserirConfirmacaoSenhaValidaDivergente() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbMultipleCardPasswordConfirmationScreen());
        createYourAccessPasswordScreen.inputMultipleCardPassword("7852");
        createYourAccessPasswordScreen.clickBtnContinuarMultipleCardPassword();
    }

    @Entao("valido a tela de senha alterada com sucesso")
    public void validarTelaSenhaAlteradaComSucesso() {
        Assert.assertTrue(createYourAccessPasswordScreen.validateLbMultipleCardPasswordChangedScreen());
    }

    @Entao("valido o texto de senha de cartao multiplo alterada com sucesso {string}")
    public void validarTextoSenhaAlteradaComSucesso(String msg) throws IOException {
        genericScreen.comparePartOfTextsWithJson(msg);

        if (loginScreen.platformNameIsAndroid()) {
            createYourAccessPasswordScreen.clickBtnOkContinuarMultipleCardPasswordAndroid();
        } else {
            createYourAccessPasswordScreen.clickBtnContinuarMultipleCardPassword();
        }
    }

    @Quando("localizo o personId do cliente cartao multiplo com o CPF {string}")
    public void localizoOAccontIdDoClienteCartaoMultiplo(String cpf) {
        AppiumDriverManager.shared().setResponse(personService.consultPersonById(cpf));

        JSONObject id = new JSONObject(AppiumDriverManager.shared().getResponse().body().asString());
        personId = id.getString("id");
    }

    @Quando("localizo o accountId do cliente cartao multiplo pelo pesronId")
    public void localizoOAccontIdDoClienteCartaoMultiploPeloPesronId() {
        AppiumDriverManager.shared().setResponse(accountService.uuIdByPersonId(personId));
        JSONArray json = new JSONArray(AppiumDriverManager.shared().getResponse().body().asString());

        JSONObject obj = json.getJSONObject(0);
        accountId = obj.getString("uuid");
    }

    @Entao("realizo a exclusao do cliente cartao multiplo no mongo DB")
    public void realizoAExclusaoDoClienteCartaoMultiploNoMongoDB() {
        mongoServiceDB.deleteDocumentChangedPasswordAccontByID(accountId);
    }

    @Entao("clico no botao salvar e continuar")
    public void clicarBotaoSalvarEContinuar() {
        cadastralUpdateScreen.clickBtnSaveAndContinue();
    }
}
