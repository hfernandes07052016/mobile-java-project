package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.datasource.cards.OrbiCardsManagerService;
import br.com.realizecfi.orbi.base.util.ImageToTextUtil;
import br.com.realizecfi.orbi.screens.cards.VirtualAccountCardScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import net.sourceforge.tess4j.TesseractException;
import org.junit.Assert;
import java.io.IOException;

public class VirtualAccountCardSteps {

    private static final String LINE_BREAK_REGEX = "\n";
    private static final String WITHESPACE = " ";
    private static final String BLOQUEIO_TEMPORARIO = "Bloqueio temporário";

    private VirtualAccountCardScreen virtualCardScreen;
    private CardsService cardsService;
    private OrbiCardsManagerService orbiCardsManagerService;
    private ImageToTextUtil imageText;
    private String actualCvvNumber;
    private String virtualCardID;

    private String screenshotFileName = "virtualCardScreenshot.jpg";
    private String screenshotLimitFileName = "limiteScreenshot.jpg";
    private String screenshotFilePath = "./src/test/resources/screenshot/cards/tessdata/";

    public VirtualAccountCardSteps() {
        virtualCardScreen = new VirtualAccountCardScreen();
        cardsService = new CardsService();
        orbiCardsManagerService = new OrbiCardsManagerService();
        imageText = new ImageToTextUtil();
    }

    @Entao("valido que a tela de gerar cartao virtual foi carregada com sucesso")
    public void validoQueATelaDeGerarCartaoVirtualFoiCarregadaComSucesso() {
        Assert.assertTrue(virtualCardScreen.isGenerateVirtualCardTitleDisplayed());
        Assert.assertTrue(virtualCardScreen.isDescriptionActivateCardDisplayed());
        Assert.assertTrue(virtualCardScreen.isSubtitleActivateCardDisplayed());
        Assert.assertTrue(virtualCardScreen.isDescriptionSecurityCvvDisplayed());
        //Assert.assertTrue(virtualCardScreen.isDescriptionActivationDisplayed());
        Assert.assertEquals("Compras online mais seguras sem precisar do seu cartão físico!",
                virtualCardScreen.getTextGenerateVirtualCardTitle());
        Assert.assertEquals("Com o Cartão Virtual Meu Cartão, você pode fazer compras online utilizando o crédito do Meu Cartão.",
                virtualCardScreen.getTextDescriptionActivateCard());
    }

    @Quando("clico para ativar o cartao virtual da conta")
    public void clicoParaAtivarOCartaoVirtualDaConta() {
        virtualCardScreen.clickToActivateCard();
    }

    @Entao("valido que a tela de sucesso na ativacao do cartao virtual foi carregada com sucesso")
    public void validoQueATelaDeSucessoNaAtivacaoDoCartaoVirtualFoiCarregadaComSucesso() {
        Assert.assertTrue(virtualCardScreen.isOwnerCardNameVisible());
        Assert.assertTrue(virtualCardScreen.isTitleOwnerCardNameVisible());
        Assert.assertTrue(virtualCardScreen.isTitleCardNumberVisible());
        Assert.assertTrue(virtualCardScreen.isCardNumberVisible());
        Assert.assertTrue(virtualCardScreen.isTitleCardDueDateVisible());
        Assert.assertTrue(virtualCardScreen.isCardDueDateVisible());
        Assert.assertTrue(virtualCardScreen.isTitleCvvNumberVisible());
        Assert.assertTrue(virtualCardScreen.isCvvNumberVisible());
        Assert.assertTrue(virtualCardScreen.isButtonCopyVisible());
        Assert.assertTrue(virtualCardScreen.isButtonRenewVisible());
        Assert.assertTrue(virtualCardScreen.isTemporaryBlockVisible());
        Assert.assertTrue(virtualCardScreen.isSwitchButtonVisible());
        Assert.assertEquals("Nome do titular", virtualCardScreen.getTextOwnerCardTitle());
        Assert.assertEquals(BLOQUEIO_TEMPORARIO, virtualCardScreen.getTemporaryBlockText());
    }

    @Quando("fecho a modal de ativacao do cartao virtual")
    public void fechoAModalDeAtivacaoDoCartaoVirtual() {
        Assert.assertTrue(virtualCardScreen.isImgVirtualCardActivedDisplayed());
        Assert.assertTrue(virtualCardScreen.istModalVirtualCardActivedDisplayed());
        Assert.assertTrue(virtualCardScreen.istModalDescriptionVirtualCardActivedDisplayed());
        Assert.assertEquals("Que bom, deu tudo certo!", virtualCardScreen.getTextModalTitle());
        Assert.assertEquals("Parabéns, seu cartão virtual foi ativado. Viu como aqui é simples? Agora é só aproveitar!",
                virtualCardScreen.getTextModalDescription());
        virtualCardScreen.clickToCloseModal();
    }

    @Quando("valido que o cartao virtual da conta foi criado corretamente")
    public void validoQueOCartaoVirtualDaContaFoiCriadoCorretamente() {
        String descriptionBack = AppiumDriverManager.shared().getResponse().getBody().jsonPath().getString("content[1].description");
        String typeBack = AppiumDriverManager.shared().getResponse().getBody().jsonPath().getString("content[1].type");
        Assert.assertEquals("Virtual da Conta", descriptionBack);
        Assert.assertEquals("VIRTUAL_DEBIT", typeBack);
    }

    @Entao("valido que os dados da tela do cartao virtual foram ocultados")
    public void validoQueOsDadosDaTelaDoCartaoVirtualForamOcultados() {
        Assert.assertFalse(virtualCardScreen.isOwnerCardNameVisible());
        Assert.assertFalse(virtualCardScreen.isCardNumberVisible());
        Assert.assertFalse(virtualCardScreen.isCardDueDateVisible());
        Assert.assertFalse(virtualCardScreen.isCvvNumberVisible());
    }

    @Quando("clico no switch para bloquear-desbloquear o cartao virtual da conta")
    public void clicoNoSwitchParaBloquearDesbloquearOCartaoVirtualDaConta() {
        virtualCardScreen.switchBlockUnblockVirtualCard();
    }

    @Quando("clico no botao para bloquear o cartao virtual da conta")
    public void clicoNoBotaoParaBloquearOCartaoVirtualDaConta() {
        virtualCardScreen.clickBlockVirtualCard();
    }

    @Quando("clico no botao para desbloquear o cartao virtual da conta")
    public void clicoNoBotaoParaDesbloquearOCartaoVirtualDaConta() {
        virtualCardScreen.clickUnblockVirtualCard();
    }

    @Entao("valido que o cartao virtual foi bloqueado com sucesso")
    public void validoQueOCartaoVirtualFoiBloqueadoComSucesso() {
        Assert.assertEquals(virtualCardScreen.getDescriptionVirtualCardBlocked(),
                "Seu Cartão Virtual da Conta está bloqueado por enquanto. Para utilizá-lo, desative o botão.");
        Assert.assertTrue(virtualCardScreen.isSwitchBlockCardEnable());
        //TODO Validar que ícone do cadeado não aparece: BUG - 421650
    }

    @Entao("valido que o cartao virtual foi desbloqueado com sucesso")
    public void validoQueOCartaoVirtualFoiDesbloqueadoComSucesso() {
        //TODO VALIDAR nome titular, numero cartao, cvv, botao swicth desativado, cartao sem icone do cadeado
        Assert.assertTrue(virtualCardScreen.isOwnerCardNameVisible());
        Assert.assertTrue(virtualCardScreen.isCardNumberVisible());
        Assert.assertTrue(virtualCardScreen.isCardDueDateVisible());
        Assert.assertTrue(virtualCardScreen.isCvvNumberVisible());
        Assert.assertFalse(virtualCardScreen.isSwitchBlockCardEnable());
        //TODO VALIDAR ICONE CADEADO: BUG: 421650
    }

    @Quando("informo a senha transacional para bloquear-desbloquear o cartao virtual da conta")
    public void informoASenhaTransacionalParaBloquearDesbloquearOCartaoVirtualDaConta() {
        virtualCardScreen.validateCardPasswordTitle();
        virtualCardScreen.fillPasswordField();
    }

    @Entao("valido que o cartao virtual esta bloqueado")
    public void validoQueOCartaoVirtualEstaBloqueado() {
        Assert.assertTrue(virtualCardScreen.isSwitchBlockCardEnable());
        // TODO Aguardar BUG: 421650
        // Assert.assertTrue(virtualCardScreen.validateIconVirtualCardLocked());
    }

    @Entao("valido que o cartao virtual esta desbloqueado")
    public void validoQueOCartaoVirtualEstaDesBloqueado() {
        Assert.assertFalse(virtualCardScreen.isSwitchBlockCardEnable());
        // TODO Aguardar BUG: 421650
        // Assert.assertTrue(virtualCardScreen.validateIconVirtualCardLocked());
    }

    @Entao("valido que a pop up de desbloquear o cartao virtual esta visivel na tela")
    public void validoQueAPopUpDeDesbloquearOCartaoEstaVisivelNaTela() {
        virtualCardScreen.waitVirtualCardUnblockPopUpLoad();
        Assert.assertEquals(virtualCardScreen.getTitleVirtualCardUnblockPopUp()
                .replace(LINE_BREAK_REGEX, WITHESPACE), "Desbloquear Cartão Virtual da Conta");
        Assert.assertEquals(virtualCardScreen.getDescriptionVirtualCardUnblockPopUp()
                .replace(LINE_BREAK_REGEX, WITHESPACE),
                "Ao desbloquear o Cartão Virtual, você poderá voltar a utilizá-lo para realizar compras.");
    }

    @Entao("valido que a pop up de bloquear o cartao virtual esta visivel na tela")
    public void validoQueAPopUpDeBloquearOCartaoVirtualEstaVisivelNaTela() {
        virtualCardScreen.waitVirtualCardBlockPopUpLoad();
        Assert.assertEquals(virtualCardScreen.getTitleVirtualCardBlockedPopUp(), BLOQUEIO_TEMPORARIO);
        Assert.assertEquals(virtualCardScreen.getDescriptionVirtualCardTemporaryBlockPopUp()
                .replace(LINE_BREAK_REGEX, ""),
                "Ao bloquear o Cartão Virtual da Conta, você não poderá utilizá-lo para "
                        + "realizar compras.O seu cartão físico continuará ativo.");
    }

    @Quando("valido que o cartao virtual da conta esta com o status de {string}")
    public void validoQueOCartaoVirtualDaContaEstaComOStatusDe(String cardStatus) {
        // CONSULTA ID CARTAO VIRTUAL
        virtualCardID = cardsService.getVirtualCardId();

        // ALTERA STATUS DO CARTAO VIRTUAL
        AppiumDriverManager.shared().setResponse(cardsService.patchUpdateCardStatus(cardStatus, virtualCardID));
    }

    @Quando("clico no botao para copiar os dados do cartao virtual")
    public void clicoNoBotaoParaCopiarOsDadosDoCartaoVirtual() {
        virtualCardScreen.clickToCopyCardNumber();
    }

    @Entao("valido que os dados do cartao virtual foram copiados com sucesso")
    @Entao("valido que os dados do cartao virtual de credito foram copiados com sucesso")
    public void validoQueOsDadosDoCartaoVirtualForamCopiadosComSucesso() throws IOException, TesseractException {
        imageText.takeScreenshot(screenshotFileName, screenshotFilePath);
        Assert.assertTrue(imageText.convertScreenshotToString(screenshotFilePath + screenshotFileName,
                screenshotFilePath).contains("Número do cartão copiado"));
    }

    @Entao("valido que o ajuste automatico de limite foi ativado com sucesso")
    public void validoQueOAjusteAutomaticoDeLimiteFoiAtivadoComSucesso() throws IOException, TesseractException {
        imageText.takeScreenshot(screenshotLimitFileName, screenshotFilePath);
        Assert.assertTrue(imageText.convertScreenshotToString(screenshotFilePath + screenshotLimitFileName,
            screenshotFilePath).contains("Ajuste automático de limite"));
    }

    @Quando("clico no botao para renovar o cvv do cartao")
    public void clicoNoBotaoParaRenovarOCvvDoCartao() {
        actualCvvNumber = virtualCardScreen.getCvvNumber();
        virtualCardScreen.clickToRenewCvv();
    }

    @Entao("valido que o cvv foi renovado com sucesso")
    public void validoQueOCvvFoiRenovadoComSucesso() {
        Assert.assertNotEquals(actualCvvNumber, virtualCardScreen.getCvvNumber());
        AppiumDriverManager.shared().setResponse(cardsService
                .getCardRealData(virtualCardID));
        String cvvNumberFromBackend = AppiumDriverManager.shared()
                .getResponse().body().jsonPath().getString("dynamicCvv");
        Assert.assertEquals(virtualCardScreen.getCvvNumber(), cvvNumberFromBackend);
    }

    @Entao("valido que a pop up de renovar o codigo de"
            + " seguranca do cartao virtual esta visivel na tela")
    public void validoQueAPopUpDeRenovarOCodigoDeSegurancaDoCartaoVirtualEstaVisivelNaTela() {
        Assert.assertEquals(virtualCardScreen.getTextTitleRenewCvvPopUp(),
                "Tem certeza que deseja renovar o Código de Segurança?");
        Assert.assertEquals(virtualCardScreen.getTextDescriptionRenewCvvPopUp(),
                "Ao renovar o seu Código de segurança, será necessário inserir "
                       + "o novo número inclusive em sites e/ou apps onde seu cartão "
                       + "foi cadastrado para efetuar compras recorrentes, "
                       + "como assinatura de serviços ou compras parceladas.");
    }

    @Quando("clico em renovar Codigo de Seguranca")
    public void clicoEmRenovarCodigoDeSeguranca() {
        virtualCardScreen.clickToRenewCvvPopUp();
    }
}
