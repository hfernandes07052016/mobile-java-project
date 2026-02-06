package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.screens.home.HomeProfileScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class HomeProfileSteps {

    static final String ANDROID = "Android";

    static final String PLATFORM = "platformName";
    private HomeProfileScreen homeProfileScreen;

    public HomeProfileSteps() {
        homeProfileScreen = new HomeProfileScreen();
    }

    @Quando("estou na tela de Perfil do usuario")
    public void estouNaTelaDePerfilDoUsuario() {
        homeProfileScreen.validateProfileScreen();
    }

    @Entao("clico a opcao {string} na lista da Minha Conta da Home")
    public void clicoAOpcaoNaListaDaMinhaContaDaHome(String listAccount) {
        homeProfileScreen.clickOnAccountList(listAccount);
    }

    @Entao("clico em termos e condicoes no meu orbi")
    public void clicoTermosCondicoesMeuOrbi() {
        homeProfileScreen.clickOnTermsAndConditions();
    }

    @Entao("clico na opcao {string} do Perfil da Home")
    public void clicoNaOpcaoDoPerfilDaHome(String listProfile) {
        homeProfileScreen.clickOnProfileList(listProfile);
    }

    @Quando("seleciono a ocupacao atual {string}")
    public void selecionoAOcupacaoAtual(String occupation) {
        homeProfileScreen.clickOnProfileList(occupation);
    }

    @Quando("seleciono a renda de {string}")
    public void selecionoARendaDe(String income) {
        homeProfileScreen.clickOnProfileList(income);
    }

    @Quando("seleciono a faixa de {string}")
    public void selecionoAFaixa(String range) {
        homeProfileScreen.clickOnProfileList(range);
    }

    @E("estou na tela de {string} dentro de Perfil da Home")
    public void estouNaTelaDeDentroDePerfilDaHome(String screen) {
        homeProfileScreen.validatePersonalDataScreen(screen);
    }

    @E("insiro o numero {string}")
    public void insiroONumero(String number) {
        homeProfileScreen.insertNumberAddress(number);
    }

    @E("insiro o complemento {string}")
    public void insiroOComplemento(String complement) {
        homeProfileScreen.insertComplementAddress(complement);
    }

    @Quando("insiro o nome da mae {string}")
    public void insiroONomeDaMae(String nomeMae) {
        homeProfileScreen.insertMotherName(nomeMae);
    }

    @E("clico em salvar")
    public void clicoEmSalvar() {
        homeProfileScreen.clickOnSave();
    }

    @E("clico em salvar e continuar")
    public void clicoEmSalvarEContinuar() {
        homeProfileScreen.clickOnSaveAndContinue();
    }

    @Quando("insiro o novo email {string} no Perfil")
    public void insiroONovoEmailNoPerfil(String newEmail) {
        homeProfileScreen.insertEmail(newEmail);
    }

    @Quando("insiro o novo celular {string} no Perfil")
    public void insiroONovoCelularNoPerfil(String cellPhone) {
        homeProfileScreen.insertCelular(cellPhone);
    }

    @E("clico no botao Atualizar")
    public void clicoNoBotaoAtualizar() {
        homeProfileScreen.clickOnUpdateEmail();
    }

    @Entao("verifico o novo email {string}")
    public void verificoNovoEmailAlterado(String email) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(email, homeProfileScreen.validateTextEmailPhoProfile());
        } else {
            Assert.assertTrue(homeProfileScreen.isElementVisible(homeProfileScreen.validateTextEmailPhoProfile));
        }
    }

    @E("valido que estou na tela de {string} para ativar o token")
    public void validoEstouNaTelaParaAtivarToken(String screen) {
        homeProfileScreen.validatePersonalTokenBeforeDataScreen(screen);
    }

    @Quando("clico em {string} na tela de Token de Segurança")
    public void clicoAtivarTokenNaTelaDeTokenSeguranca(String screen) {
        homeProfileScreen.clickOnTokenButton(screen);
    }

    @Quando("clico no botao {string}")
    public void clicoNoBotaoAutenticarMinhaSenha(String screen) {
        homeProfileScreen.clickOnTokenButton(screen);
    }

    @Quando("insiro a senha do Cartao {string} {string} {string} {string}")
    public void insiroSenhaDoCartao(String one, String two, String three, String four) {
        homeProfileScreen.insertPasswordCard(one, two, three, four);
    }

    @Entao("clico em {string}")
    public void clicoEmContinuar(String button) {
        homeProfileScreen.clickOnTokenButton(button);
    }

    @E("valido o titulo {string} na tela")
    public void validoTituloNaTela(String screen) {
        homeProfileScreen.validatePersonalTokenBeforeDataScreen(screen);
    }

    @E("valido o nome {string} cpf {string} e data nascimento {string} dos dados do usuario no Perfil")
    public void validoONomeCpfEDataNascimentoDosDadosDoUsuarioNoPerfil(String name, String document, String birthdate) {
        homeProfileScreen.validateProfileData(name, document, birthdate);
    }

    @Entao("clico no botao Alterar no Perfil")
    public void clicoNoBotaoAlterarNoPerfil() {
        homeProfileScreen.clickOnUpdateName();
    }

    @Quando("insiro o novo nome de preferencia {string} no Perfil")
    public void insiroONovoNomeDePreferenciaNoPerfil(String newName) {
        homeProfileScreen.insertName(newName);
    }

    @Entao("verifico que o nome foi alterado na tela do Perfil")
    public void verificoQueONomeFoiAlterado() {
        homeProfileScreen.validatePreferredName();
    }

    @Entao("verifico o novo numero de celular {string}")
    public void verificoNovoNumeroAlterado(String cellPhone) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(cellPhone, homeProfileScreen.validateTextCellPhoneProfile());
        } else {
            Assert.assertTrue(homeProfileScreen.isElementVisible(homeProfileScreen.validateTextCellPhoneProfile));
        }
    }

    @E("verifico que o nome foi alterado na Home do Orbi")
    public void verificoQueONomeFoiAlteradoNaHomeDoOrbi() {
        homeProfileScreen.validateNameHome();
    }

    @E("estou em Dados pessoais retorno para a tela {string}")
    @E("estou em Perfil retorno para a tela {string}")
    @E("estou em Ajuda retorno para a tela {string}")
    public void estouEmPerfilRetornoParaATela(String screen) {
        homeProfileScreen.clickOnReturn(screen);
    }
}
