package br.com.realizecfi.orbi.steps.cards.configScreen;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.screens.cards.configScreen.OrbiBankCardConfigScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class OrbiBankCardConfigSteps {

    private static final String PHYSICAL_MULTI_APP = "PHYSICAL_MULTI_APP";
    private OrbiBankCardConfigScreen orbiBankCardConfigScreen;
    private String cardId;
    private Integer creditConfigId;
    private Integer debitConfigId;
    private CardsService cardsService;

    public OrbiBankCardConfigSteps() {
        orbiBankCardConfigScreen = new OrbiBankCardConfigScreen();
        cardsService = new CardsService();
    }

    @Entao("valido que estou na tela de configuracoes do cartao orbi bank")
    public void validoQueEstouNaTelaDeConfiguracoesDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.waitScreenLoad();
    }

    @Entao("valido que a opcao {string} esta visivel na tela de configuracao do cartao orbi bank")
    public void validoQueAOpcaoEstaVisivelNaTelaDeConfiguracaoDoCartaoOrbiBank(String configOption) {
        Assert.assertTrue(orbiBankCardConfigScreen.isConfigOptionByNameDisplayed(configOption));
    }

    @Dado("desativo as configuracoes do cartao multiplo")
    public void desativoAsConfiguracoesDoCartaoMulitplo() {
        // CONSULTA ID CARTAO
        AppiumDriverManager.shared().setResponse(cardsService.getCardByCardType(PHYSICAL_MULTI_APP));
        cardId = AppiumDriverManager.shared().getResponse().jsonPath().getString("content.id[0]");

        // GET creditConfigId - debitConfigId do Control Settings
        AppiumDriverManager.shared().setResponse(cardsService.getControlSettings(cardId));
        debitConfigId = AppiumDriverManager.shared().getResponse().jsonPath().getInt("debitConfigId");
        creditConfigId = AppiumDriverManager.shared().getResponse().jsonPath().getInt("creditConfigId");

        // ALTERA STATUS DO CARTAO VIRTUAL
        AppiumDriverManager.shared().setResponse(cardsService.updateControlSettings(cardId, creditConfigId,
                debitConfigId, "UNBLOCKED", false, false));
    }

    @Quando("clico na opcao {string} na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoNaTelaDeConfiguracaoDoCartaoOrbiBank(String configurationOption) throws Exception {
        orbiBankCardConfigScreen.clickConfigurationOption(configurationOption);
    }

    @Quando("clico na opcao Ativar contactless na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoAtivarContactlessNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchBlockContactless();
    }

    @Quando("clico na opcao Desativar contactless na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoDesativarContactlessNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchBlockContactless();
    }

    @Quando("clico na opcao Ativar bloqueio temporario fisico na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoAtivarBloqueioTemporarioFisicoNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchBlockTempPhysicalMultApp();
    }

    @Quando("clico na opcao Desativar bloqueio temporario fisico na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoDesativarBloqueioTemporarioFisicoNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchBlockTempPhysicalMultApp();
    }

    @Quando("clico na opcao Ativar aviso viagem na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoAtivarAvisoViagemNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchTravelWarning();
    }

    @Quando("clico na opcao Desativar aviso viagem na tela de configuracao do Cartao Orbi Bank")
    public void clicoNaOpcaoDesativarAvisoViagemNaTelaDeConfiguracaoDoCartaoOrbiBank() {
        orbiBankCardConfigScreen.clickSwitchTravelWarning();
    }

    @Entao("valido mensagem de ativacao de compras por aproximacao e confirmo")
    public void validoMensagemDeAtivacaoDeComprasPorAproximacao() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Ativar compras por aproximação");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(), "Volte a fazer compras por aproximação ativando essa opção.");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido mensagem de desativacao de compras por aproximacao e confirmo")
    public void validoMensagemDeDesativacaoDeComprasPorAproximacao() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Desativar compras por aproximação");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(), "Ao desativar, você não vai mais conseguir fazer compras dessa forma.");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido mensagem de ativacao de aviso viagem e confirmo")
    public void validoMensagemDeAtivacaoDeAvisoViagem() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Aviso viagem");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(),
            "Vai fazer uma viagem internacional? Ative o aviso para evitar suspeitas de transações. Não se esqueça de desativar quando voltar. Boa viagem!");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido mensagem de desativacao de aviso viagem e confirmo")
    public void validoMensagemDeDesativacaoDeAvisoViagem() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Desativar aviso viagem");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(), "Espero que tenha feito boa viagem! Desative para voltar ao modo normal.");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido mensagem de bloqueio temporario de MultiApp fisico e confirmo")
    public void validoMensagemDeBloqueiTemporarioDeMultiAppFisico() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Bloquear temporariamente");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(),
            "Com o cartão bloqueado você não pode fazer compras, certo? Mas relaxa, "
                + "você pode desbloquear ele a qualquer momento. Lembre-se também que seu cartão virtual não será afetado.");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido mensagem de desbloqueio temporario de MultiApp fisico e confirmo")
    public void validoMensagemDeDesbloqueiTemporarioDeMultiAppFisico() {
        Assert.assertEquals(orbiBankCardConfigScreen.getTitleModalAtiveDesativeText(), "Desbloquear cartão");
        Assert.assertEquals(orbiBankCardConfigScreen.getMessageModalAtiveDesativeText(),
            "Desbloqueie o cartão para voltar a fazer suas compras novamente. Lembre-se que seu cartão virtual não será afetado.");
        orbiBankCardConfigScreen.clickAtiveAndDesativeConfig();
    }

    @Entao("valido que a data de vencimento da fatura esta sendo mostrada na tela de configuracao do cartao")
    public void validoQueADataDeVencimentoDaFaturaEstaSendoMostradaNaTelaDeConfiguracaoDoCartao() {
        Assert.assertTrue(orbiBankCardConfigScreen.isDueDateDisplayed());
    }

    @Entao("valido que o dia {string} esta sendo mostrado na tela de configuracao conforme alterado")
    public void validoQueODiaEstaSendoMostradoNaTelaDeConfiguracaoConformeAlterado(String dueDateDay) {
        Assert.assertEquals("DIA " + dueDateDay, orbiBankCardConfigScreen.getDueDateText());
    }
}
