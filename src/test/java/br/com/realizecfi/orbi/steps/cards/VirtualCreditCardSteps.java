package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.screens.cards.*;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class VirtualCreditCardSteps {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";
    private static final String WHITESPACE = " ";
    private static final String BREAK_LINE = "\n";
    private static final String MESSAGE_COD_RENOVE = "Tem certeza que deseja renovar o Código de Segurança?";
    private VirtualCreditCardScreen virtualCreditCardScreen;
    private CardsService cardsService;

    public VirtualCreditCardSteps() {
        virtualCreditCardScreen = new VirtualCreditCardScreen();
        cardsService = new CardsService();
    }

    @Entao("valido que a tela de gerar cartao virtual de credito foi carregada com sucesso")
    public void validoQueATelaDeGerarCartaoVirtualDeCreditoFoiCarregadaComSucesso() {
        Assert.assertTrue(virtualCreditCardScreen.isScreenTitleDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isCardNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isGenerateVirtualCreditCardTitleDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isGenerateVirtualCreditCardDescriptionDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isDifferenceVirtualCardTitleDisplayed());
        Assert.assertEquals("Compras online mais seguras sem precisar do seu cartão físico!",
                virtualCreditCardScreen.getTextGenerateVirtualCreditCardTitle());
        Assert.assertEquals("Com o Cartão Virtual Meu Cartão, você pode fazer compras online utilizando o crédito do Meu Cartão.",
                virtualCreditCardScreen.getTextGenerateVirtualCreditCardDescription());

        if (System.getProperty(PLATFORM).equals("Android")) {
            Assert.assertTrue(virtualCreditCardScreen.isDifferencialCreditCardPayWithAccountBalanceDisplayed());
            Assert.assertTrue(virtualCreditCardScreen.isDifferencialCreditCardSecurityDisplayed());
        } else {
            Assert.assertTrue(virtualCreditCardScreen.islInfoVirtualCreditCardDescriptionDisplayed());
        }

        Assert.assertTrue(virtualCreditCardScreen.isBtnGenerateVirtualCreditCard());
    }

    @Entao("valido que a tela de gerar cartao virtual MultiApp OrbiBank foi carregada com sucesso")
    @E("valido que a tela do cartao virtual MultiApp OrbiBank foi carregada com sucesso")
    public void validoQueATelaDeGerarCartaoVirtualMultiAppOrbiBankFoiCarregadaComSucesso() {
        Assert.assertTrue(virtualCreditCardScreen.isLabelHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnCopyDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isLabelCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvExpirationDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnRenewCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnTemporaryBlockDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnSwitchBlockDisplayed());
    }

    @Quando("clico em gerar cartao virtual de credito")
    public void clicoEmGerarCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickToGenerateVirtualCreditCard();
    }

    @Entao("valido que o cartao virtual de credito foi gerado com sucesso")
    public void validoQueOCartaoVirtualDeCreditoFoiGeradoComSucesso() {
        Assert.assertTrue(virtualCreditCardScreen.isLabelHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnCopyDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isLabelCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvExpirationDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnRenewCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnTemporaryBlockDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnSwitchBlockDisplayed());
    }

    @Quando("consulto no BFF o cartao virtual de credito criado para esse usuario")
    public void consultoNoBFFOCartaoVirtualDeCreditoCriadoParaEsseUsuario() {
        AppiumDriverManager.shared().setResponse(cardsService.getVirtualCreditCard());
        String virtualCreditCardId = AppiumDriverManager.shared().getResponse().jsonPath().getString("content.id[0]");
        AppiumDriverManager.shared().setResponse(cardsService.getCardRealData(virtualCreditCardId));
    }

    @Entao("valido que o cartao virtual de credito foi criado corretamente")
    public void validoQueOCartaoVirtualDeCreditoFoiCriadoCorretamente() {
        String holderNameBackend = AppiumDriverManager.shared().getResponse().jsonPath().getString("holderName");
        String holderNameFrontend = virtualCreditCardScreen.getHolderName();
        Assert.assertEquals(holderNameBackend, holderNameFrontend);

        String cardNumberBack = AppiumDriverManager.shared().getResponse().jsonPath().getString("number");
        String cardNumberFront = virtualCreditCardScreen.getCardNumber();
        Assert.assertEquals(cardNumberBack, cardNumberFront);

        String cardDueDateBack = AppiumDriverManager.shared().getResponse().jsonPath().getString("expirationDate");
        String cardDueDateFront = virtualCreditCardScreen.getCardDueDate();
        Assert.assertEquals(cardDueDateBack, cardDueDateFront);

        String cvvNumberBack = AppiumDriverManager.shared().getResponse().jsonPath().getString("dynamicCvv");
        String cvvNumberFront = virtualCreditCardScreen.getCvvNumber();
        Assert.assertEquals(cvvNumberBack, cvvNumberFront);
    }

    @Quando("clico no botao para copiar os dados do cartao virtual de credito")
    public void clicoNoBotaoParaCopiarOsDadosDoCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickCopyButton();
    }

    @Quando("clico no botao para ocultar os dados do cartao virtual de credito")
    public void clicoNoBotaoParaOcultarOsDadosDoCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickHiddenButton();
    }

    @Entao("valido que os dados da tela do cartao virtual de credito foram ocultados")
    public void validoQueOsDadosDaTelaDoCartaoVirtualDeCreditoForamOcultados() {
        Assert.assertFalse(virtualCreditCardScreen.isValueHolderNameDisplayed());
        Assert.assertFalse(virtualCreditCardScreen.isValueCardNumberDisplayed());
        Assert.assertFalse(virtualCreditCardScreen.isValueCardDueDateDisplayed());
        Assert.assertFalse(virtualCreditCardScreen.isValueCvvDisplayed());
        Assert.assertFalse(virtualCreditCardScreen.isValueCvvExpirationDisplayed());
    }

    @Quando("clico no botao para bloquear o cartao virtual de credito")
    public void clicoNoBotaoParaBloquearOCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickSwitchBlockUnblockVirtualCard();
    }

    @Quando("confirmo o bloqueio do cartao virtual de credito")
    public void confirmoOBloqueioDoCartaoVirtualDeCredito() {
        Assert.assertTrue(virtualCreditCardScreen.isTitleBlockCardModalDisplayed());
        Assert.assertEquals("Bloqueio temporário", virtualCreditCardScreen.getTitleBlockCardModal());
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionBlockCardModalDisplayed());
        Assert.assertEquals("Com o cartão bloqueado você não pode fazer compras, certo?"
                        + " Mas relaxa, você pode desbloquear ele a qualquer momento.",
                virtualCreditCardScreen.getDescriptionBlockModal().replace("\n\n", WHITESPACE));
        virtualCreditCardScreen.clickBlockCardModal();
    }

    @Entao("valido que o cartao virtual de credito esta bloqueado")
    public void validoQueOCartaoVirtualDeCreditoEstaBloqueado() {
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionBLockedCardDisplayed());
        Assert.assertEquals("Seu Cartão Virtual Meu Cartão está bloqueado por enquanto. "
                + "Para utilizá-lo, desative o botão.", virtualCreditCardScreen.getDescriptionBlockedCard());
    }

    @Entao("valido que o cartao virtual MultiApp OrbiBank esta bloqueado")
    public void validoQueOCartaoVirtualDeMultiAppOrbiBankEstaBloqueado() {
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionBLockedCardDisplayed());
        Assert.assertEquals("Seu Cartão Virtual Orbi Bank está bloqueado por enquanto. Para utilizá-lo novamente, "
            + "é só desativar o botão.", virtualCreditCardScreen.getDescriptionBlockedCard());
    }

    @Quando("clico no botao para desbloquear o cartao virtual de credito")
    public void clicoNoBotaoParaDesbloquearOCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickSwitchBlockUnblockVirtualCard();
    }

    @Quando("confirmo o desbloqueio do cartao virtual de credito")
    public void confirmoODesbloqueioDoCartaoVirtualDeCredito() {
        Assert.assertTrue(virtualCreditCardScreen.isTitleUnblockCardModalDisplayed());
        Assert.assertEquals("Desbloquear Cartão Virtual Meu Cartão",
                virtualCreditCardScreen.getTitleUnbblockCardModal().replace(BREAK_LINE, WHITESPACE));
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionUnblockCardModalDisplayed());
        Assert.assertEquals("Ao desbloquear o Cartão Virtual Meu Cartão, você poderá voltar a utilizá-lo "
                + "para realizar compras.", virtualCreditCardScreen.getDescriptionUnblockCardModal()
                .replace(BREAK_LINE, WHITESPACE));
        virtualCreditCardScreen.clickUnblockCardModal();
    }

    @Quando("confirmo o desbloqueio do cartao MultiApp OrbiBank")
    public void confirmoODesbloqueioDoCartaoMultiAppOrbiBank() {
        Assert.assertTrue(virtualCreditCardScreen.isTitleUnblockCardModalDisplayed());
        Assert.assertEquals("Desbloquear Cartão Virtual Orbi Bank",
            virtualCreditCardScreen.getTitleUnbblockCardModal().replace(BREAK_LINE, WHITESPACE));
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionUnblockCardModalDisplayed());
        Assert.assertEquals("Desbloqueando o seu Cartão Virtual, você poderá "
            + "utilizá-lo novamente em suas compras.", virtualCreditCardScreen.getDescriptionUnblockCardModal()
            .replace(BREAK_LINE, WHITESPACE));
        virtualCreditCardScreen.clickUnblockCardModal();
    }

    @Entao("valido que o cartao virtual de credito esta desbloqueado")
    public void validoQueOCartaoVirtualDeCreditoEstaDesbloqueado() {
        Assert.assertTrue(virtualCreditCardScreen.isLabelHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueHolderNameDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardNumberDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnCopyDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.islabelCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCardDueDateDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isLabelCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isValueCvvExpirationDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnRenewCvvDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnTemporaryBlockDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isBtnSwitchBlockDisplayed());
    }

    @Quando("fecho a modal de ativacao do cartao virtual de credito")
    public void fechoAModalDeAtivacaoDoCartaoVirtualDeCredito() {
        Assert.assertTrue(virtualCreditCardScreen.isImgVirtualCreditCardActivedDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isModalVirtualCreditCardActivedDisplayed());
        Assert.assertTrue(virtualCreditCardScreen.isModalDescriptionVirtualCreditCardActivedDisplayed());
        Assert.assertEquals("Que bom, deu tudo certo!", virtualCreditCardScreen.getTextModalTitle());
        Assert.assertEquals("Parabéns, seu Cartão Virtual Meu Cartão foi ativado. Agora é com você. Aproveite!",
                virtualCreditCardScreen.getTextModalDescription());
        virtualCreditCardScreen.clickToCloseModal();
    }

    @Quando("clico no botao para renovar o cvv do cartao virtual de credito")
    public void clicoNoBotaoParaRenovarOCvvDoCartaoVirtualDeCredito() {
        virtualCreditCardScreen.clickToRenewCVV();
    }

    @Entao("confirmo a renovacao do cvv para o cartao virtual de credito")
    public void confirmoARenovacaoDoCvvParaOCartaoVirtualDeCredito() {
        Assert.assertTrue(virtualCreditCardScreen.isRenewCvvModalTitleDisplayed());
        Assert.assertEquals(MESSAGE_COD_RENOVE,
                virtualCreditCardScreen.getRenewCvvModalTitle());
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionRenewCvvModalDisplayed());
        Assert.assertEquals("O atual número do código de segurança será substituído,"
                + " mas não será necessário atualizá-lo em cadastros de compras recorrentes,"
                + " como assinatura de serviços ou compras parceladas em andamento.",
                virtualCreditCardScreen.getDescriptionRenewCvv());
        virtualCreditCardScreen.confirmRenewCvv();
    }

    @Entao("confirmo a renovacao do cvv para o cartao virtual Multiplo OrbiBank")
    public void confirmoARenovacaoDoCvvParaOCartaoVirtualMultiploOrbiBank() {
        Assert.assertTrue(virtualCreditCardScreen.isRenewCvvModalTitleDisplayed());
        Assert.assertEquals(MESSAGE_COD_RENOVE,
            virtualCreditCardScreen.getRenewCvvModalTitle());
        Assert.assertTrue(virtualCreditCardScreen.isDescriptionRenewCvvModalDisplayed());
        Assert.assertEquals("O atual número do código de segurança será substituído, mas não será necessário"
                + " atualizá-lo em cadastros de compras recorrentes, como assinatura de serviços ou compras parceladas em andamento.",
            virtualCreditCardScreen.getDescriptionRenewCvv());
        virtualCreditCardScreen.confirmRenewCvv();
    }

    @Quando("clico no botao para excluir o cartao virtual")
    public void clicoNoBotaoParaExcluirOCartaoVirtual() {
        virtualCreditCardScreen.clickToDeleteVirtualCard();
    }

    @Quando("na modal de confirmacao clico para confirmar a exclusao do cartao virtual")
    public void confirmoAExclusaoDoCartaoVirtual() {
        Assert.assertTrue(virtualCreditCardScreen.isDeleteVirtualCardModalTitleDisplayed());
        Assert.assertEquals("Excluir cartão virtual?", virtualCreditCardScreen.getDeleteVirtualCardModalTitle());
        Assert.assertTrue(virtualCreditCardScreen.isDeleteVirtualCardModalDescriptionDisplayed());
        Assert.assertEquals("Esta ação irá remover o cartão virtual de crédito, tem certeza que quer "
                + "excluir o cartão?", virtualCreditCardScreen.getDeleteVirtualCardDescriptionText());
        virtualCreditCardScreen.clickToConfirmDeleteVirtualCard();
    }

    @Entao("confirmo que o cartao virtual foi excluido")
    public void confirmoQueOCartaoVirtualFoiExcluido() {
        Assert.assertEquals("Seu cartão virtual foi excluído!", virtualCreditCardScreen
                .getDeleteVirtualCardModalTitle());
        Assert.assertEquals("Caso necessite você pode criar um novo cartão virtual a qualquer momento!",
                virtualCreditCardScreen.getDeleteVirtualCardDescriptionText());
    }
}
