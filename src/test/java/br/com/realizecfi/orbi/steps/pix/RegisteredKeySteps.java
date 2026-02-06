package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.base.datasource.pix.EntriesManagerService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.pix.*;
import io.cucumber.java.pt.*;
import org.junit.Assert;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RegisteredKeySteps {
    private static final String EMAIL = "EMAIL";

    private static final String ID = "id";
    private static final String EMAIL_VALUE = "AutomationPixReivin2@test.com";

    private static final String DATA_TIME = "2023-09-13T13:51:37.572Z";

    private static final String ALEATORIA = "Chave Aleatória";
    private final MenuPixScreen menuPixScreen;
    private final MyKeysScreen myKeysScreen;
    private final MyAvailableKeysScreen myAvailableKeysScreen;
    private final KeyTokenScreen keyTokenScreen;
    private final KeyCodeTokenScreen keyCodeTokenScreen;
    private final RegisteredKeyScreen registeredKeyScreen;

    private final PropertiesUtil propertiesUtil;

    private final EntriesManagerService entriesManagerService;

    private final OrbiPixEntriesManagerStep orbiPixEntriesManagerStep;

    private final String typeCPF = "CPF";
    private final String typeEmail = "E-mail";
    private final String typePhone = "Celular";

    public RegisteredKeySteps() {
        menuPixScreen = new MenuPixScreen();
        myKeysScreen = new MyKeysScreen();
        myAvailableKeysScreen = new MyAvailableKeysScreen();
        keyTokenScreen = new KeyTokenScreen();
        keyCodeTokenScreen = new KeyCodeTokenScreen();
        registeredKeyScreen = new RegisteredKeyScreen();
        entriesManagerService = new EntriesManagerService();
        orbiPixEntriesManagerStep = new OrbiPixEntriesManagerStep();
        propertiesUtil = new PropertiesUtil();
    }

    @Dado("que estou na tela de Home do Orbi")
    public void queEstouNaTelaDeHomeDoOrbi() {
        Assert.assertTrue(menuPixScreen.validateBtnPix());
    }

    @E("clico no botao do menu Pix")
    public void clicoNoBotaoDoMenuPix() {
        menuPixScreen.clickOnMenuPix();
    }

    @E("devo validar o titulo de cadastro")
    public void devoValidarTituloCadastro() {
        myKeysScreen.validatePixTitleMyKey();
    }

    @E("avanco na modal de aviso sobre Pix")
    public void avancoNaModalDeAvisoSobrePix() {
        menuPixScreen.clickNasAcoesDoModal();
        menuPixScreen.clickBtnOkEntendido();
    }

    @E("devo visualizar os tipos de chaves")
    public void devoVisualizarOsTiposDeChaves() {
        menuPixScreen.clickNasAcoesDoModal();
        menuPixScreen.clickBtnOkEntendido();
        myKeysScreen.clickButtonRegisteredKey();
    }

    @E("clico para registrar uma nova chave")
    public void clicarRegistrarNovaChave() {
        myKeysScreen.clickButtonRegisteredKey();
    }

    @E("clico no botao Ok!Entendido")
    public void clicoNoBotaoOkEntendido() {
        menuPixScreen.clickBtnOkEntendido();
    }

    @E("clico para cadastrar uma nova chave pix")
    public void clicoParaCadastrarUmaNovaChavePix() {
        myKeysScreen.clickButtonRegisteredKey();
    }

    @E("devo visualizar o campo {string}")
    public void devoVisualizarOCampo(String tipoChave) {
        if (Objects.equals(tipoChave, typeCPF)) {
            myAvailableKeysScreen.clickOnCpfKey();
        } else if (Objects.equals(tipoChave, ALEATORIA)) {
            myAvailableKeysScreen.clickOnEvpKey();
        } else if (Objects.equals(tipoChave, typePhone)) {
            myAvailableKeysScreen.clickOnPhoneKey();
        } else if (Objects.equals(tipoChave, typeEmail)) {
            myAvailableKeysScreen.clickOnEmailKey();
        }

        myKeysScreen.clickButtonIKnow();
    }

    @E("devo selecionar a chave a ser reivindicada {string}")
    public void devoSelecionarChaveReivindicada(String tipoChave) {
        if (Objects.equals(tipoChave, typeEmail)) {
            myAvailableKeysScreen.clickOnEmailKey();
        } else if (Objects.equals(tipoChave, typePhone)) {
            myAvailableKeysScreen.clickOnPhoneKey();
        }

        myKeysScreen.clickButtonIKnow();
    }

    @E("seleciono o tipo {string}")
    public void selecionoOTipo(String tipoChave) {
        if (Objects.equals(tipoChave, typeCPF)) {
            myAvailableKeysScreen.clickOnCpfKey();
        } else if (Objects.equals(tipoChave, ALEATORIA)) {
            myAvailableKeysScreen.clickOnEvpKey();
        } else if (Objects.equals(tipoChave, typePhone)) {
            myAvailableKeysScreen.clickOnPhoneKey();
        } else if (Objects.equals(tipoChave, typeEmail)) {
            myAvailableKeysScreen.clickOnEmailKey();
        }
    }

    @E("preencho o campo com a chave pix {string}")
    public void preenchoOCampoComChavePix(String inputChave) {
        myAvailableKeysScreen.inputKeyValue(inputChave);
    }

    @Quando("preencho o campo {string} com a chave PIX {string}")
    public void preenchoOCampComOTipoDChaveASerCadastrada(String keyType, String keyValue) {
        Map<String, Object> testData = new HashMap<>();

        switch (keyType) {
            case typePhone:
                testData.put(typePhone, keyValue);
                break;
            case typeEmail:
                testData.put(EMAIL, keyValue);
                break;
            default:
        }

        myAvailableKeysScreen.inputKeyValue(propertiesUtil.getPropertyByName(keyValue));

        if (myAvailableKeysScreen.platformNameIsIos()) {
            myAvailableKeysScreen.clickReturn();
        }

        myAvailableKeysScreen.clickButtonContinue();
    }

    @E("clico no botao Continuar")
    public void clicoNoBotaoContinuar() {
        myAvailableKeysScreen.clickButtonContinue();
    }

    @E("clico em Confirmar")
    public void clicoEmConfirmar() {
        keyTokenScreen.clickButtonConfirmToken();
    }

    @E("clico em concluir")
    public void clicoEmConcluir() {
        registeredKeyScreen.buttonFinishKey();
    }

    @E("clico no botao Estou ciente quero avancar")
    public void clicoNoBotaoEstouCienteQueroAvancar() throws InterruptedException {
        myKeysScreen.clickButtonIKnow();
    }

    @Entao("devo ver a mensagem {string}")
    public void devoVerAMensagem(String mensagemSucesso) throws InterruptedException {
        Assert.assertEquals(mensagemSucesso, registeredKeyScreen.getMsgSuccess());
    }

    @E("cadastro uma chave pix email pela API para o doador")
    public void cadastroUmaChaveEmailPixPelaApi() throws InterruptedException, IOException {
        entriesManagerService.generateConfirmationToken(EMAIL, EMAIL_VALUE, DATA_TIME);
        String token = myKeysScreen.devoRetornarTokenDoClienteComChave(typeEmail, EMAIL_VALUE);
        entriesManagerService.keyConfirmationToken(token);
        entriesManagerService.createPixKey(EMAIL, EMAIL_VALUE, DATA_TIME);
    }

    @E("clicar no botao de solicitar reivindicacao")
    public void clicarBotaoReivindicar() {
        myKeysScreen.clickClaimBtn();
    }

    @E("verifico o botao de reivindicacao")
    public void verificarBotaoReivindicar() {
        myKeysScreen.verifyClaimBtn();
    }

    @E("alterno entre as telas ate o status ir de Open para Waiting resolution")
    public void alternoEntreTelas() {
        myKeysScreen.fechoModalSolicitacaoReivi();
        myKeysScreen.backMenuPix();
        menuPixScreen.clickOnMenuMinhasChaves();
        myKeysScreen.waitBtnBackMenuPix();
        myKeysScreen.backMenuPix();
        menuPixScreen.clickOnMenuMinhasChaves();
        myKeysScreen.waitBtnBackMenuPix();
    }

    @E("a mensagem de reivindicação solicitada é exibida")
    public void validarMsgSolicitacaoReivin() {
        myKeysScreen.validateClaimSucessMsg();
    }

    @E("aprovo a reivindicacao pela API como doador")
    public void aprovoReivindicacaoPelaApi() {
        String claimId = entriesManagerService.getUserClaims().jsonPath().getList(ID).get(0).toString();
        entriesManagerService.donatePixClaim("true", claimId);
    }

    @E("cancelo a reivindicacao pela API como doador")
    public void canceloReivindicacaoPelaApi() throws IOException {
        String claimId = entriesManagerService.getUserClaims().jsonPath().getList(ID).get(0).toString();
        entriesManagerService.generateClaimToken(EMAIL, EMAIL_VALUE, DATA_TIME);
        String token = myKeysScreen.devoRetornarTokenDoClienteComChave(typeEmail, EMAIL_VALUE);
        entriesManagerService.claimConfirmationToken(token);
        entriesManagerService.donatePixClaim("false", claimId);
    }

    @E("devo visualizar a chave pendente a ser reivindicada")
    public void validarChavePendente() {
        myKeysScreen.clickOkGotIt();
        myAvailableKeysScreen.waitPendingKey();
    }

    @E("faço a validação final como solicitante pelo App")
    public void validarReivindicacao() {
        myAvailableKeysScreen.clickPendingKey();
        myAvailableKeysScreen.validateClaim();
    }

    @E("o solicitante se torna dono da chave pix")
    public void validarPosseChave() {
        myAvailableKeysScreen.selectKey();
    }
}
