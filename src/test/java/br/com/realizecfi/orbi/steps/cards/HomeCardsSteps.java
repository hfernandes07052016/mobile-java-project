package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import br.com.realizecfi.orbi.screens.cards.HomeCardsScreen;
import br.com.realizecfi.orbi.screens.cards.InvoiceClosedScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import java.math.BigDecimal;
import java.util.List;

public class HomeCardsSteps {

    static final String ANDROID = "Android";
    static final String PLATFORM = "platformName";
    private static final String EXCHANGE_CODE_WITH_SPACE = "R$ ";
    private static final String EXCHANGE_CODE_WITHOUT_SPACE = "R$";
    private static final String IOS_WHITSPACE = " ";
    private static final String REGEX_DOUBLE_BARREL_DOT = "\\.";
    private static final String WITHESPACE = " ";
    private static final String TEXT_BEST_SHOPPING_DAY = "Melhor dia de compra";

    private static final String ORBI_VIRTUAL_CARD = "Cartão Virtual Orbi Bank";

    private HomeCardsScreen homeCardsScreen;
    private InvoiceClosedScreen invoiceClosedScreen;
    private CardsService cardsService;
    private BFFUtil bffUtil;
    private BaseScreen baseScreen;

    public HomeCardsSteps() {
        cardsService = new CardsService();
        homeCardsScreen = new HomeCardsScreen();
        invoiceClosedScreen = new InvoiceClosedScreen();
        bffUtil = new BFFUtil();
        baseScreen = new BaseScreen();
    }

    @Entao("valido que a informacao do valor de limite disponivel esta presente na home de cartoes")
    public void validoQueOValorDoLimiteDisponivelEstaPresenteNaTelaPresenteNaHomeCartoes() {
        homeCardsScreen.validateAvaliableLimit();
    }

    @Dado("valido que o valor do limite disponivel presente na tela da home de cartoes esta correto")
    public void validoQueOValorDoLimiteDisponivelPresento() {
        String limiteDisponivel = AppiumDriverManager.shared()
                .getResponse().getBody().jsonPath().getString("account.globalBalanceAvailable");
        String limiteDisponivelTela = homeCardsScreen.getValueAvaliableLimit();

        if ("0".equals(limiteDisponivel)) {
            limiteDisponivel = "0,00";
        }

        Assert.assertEquals(EXCHANGE_CODE_WITH_SPACE + limiteDisponivel.replace('.', ','),
                limiteDisponivelTela.replace(IOS_WHITSPACE, WITHESPACE));
    }

    @Entao("valido que o valor da fatura aberta esta presente na tela")
    public void validoQueOValorDaFaturaAbertaEstaPresenteNaTela() {
        homeCardsScreen.validateValueInvoiceOpened();
    }

    @Entao("valido que o texto de fechamento da fatura esta presente na tela")
    public void validoQueOTextoDeFechamentoDaFaturaEstaPresenteNaTela() {
        homeCardsScreen.validateInvoiceClosingDate();
    }

    @Quando("estou na tela de Home de Cartoes")
    @Entao("valido estou na tela de Home de Cartoes")
    public void estouNaTelaDeHomeDeCartoes() {
        homeCardsScreen.validateScreenCardHome();
        //TODO Home de Cards esta quebrando para clientes novos que nao possuem fatura fechada
        // temos tarefa comprometida para ajustar na task-225644
    }

    @Quando("acesso a tela para gerar o cartao virtual da conta")
    @Quando("acesso a tela do cartao virtual da conta")
    public void acessoATelaParaGerarOCartaoVirtualDaConta() {
        homeCardsScreen.openVirtualCardActiovationScreen();
    }

    @Entao("valido o titulo de {string} na home de cartoes")
    public void validoOTituloDe(String label) {
        homeCardsScreen.validateTitleInvoiceClosed(label);
    }

    @Entao("valido que o valor da fatura fechada esta presente na tela")
    public void validoQueOValorDaFaturaFechadaEstaPresenteNaTela() {
        homeCardsScreen.validateValueInvoiceClosed();
    }

    @Entao("valido o o texto do vencimento vencimento da fatura esta presente na tela")
    public void validoOOTextoDoVencimentoVencimentoDaFaturaEstaPresenteNaTela() {
        homeCardsScreen.validateInvoiceClosedDate();
    }

    @Entao("valido que o Cartao Orbi Bank esta sendo mostrado na home de cartoes")
    public void validoCartaoOrbiBank() {
        Assert.assertTrue(homeCardsScreen.isCardViewDisplayed());
        Assert.assertTrue(homeCardsScreen.isTypeCardDisplayed());
        Assert.assertTrue(homeCardsScreen.isTextCardOrbiBankDisplayed());
        Assert.assertTrue(homeCardsScreen.isCardFinalNumberDisplayed());
    }

    @Entao("valido que o Cartao Meu Cartao esta sendo mostrado na home de cartoes")
    public void validoCartaoMeuCartao() {
        Assert.assertTrue(homeCardsScreen.isCardViewDisplayed());
        Assert.assertTrue(homeCardsScreen.isTypeCardDisplayed());
        Assert.assertTrue(homeCardsScreen.isTextCardDisplayed());
        Assert.assertTrue(homeCardsScreen.isCardFinalNumberDisplayed());
    }

    @Entao("valido que o Meu Cartao esta sendo mostrado com o nome correto")
    public void validoQueOMeuCartaoEstaSendoMostradoComABandeiraCorreta() {
        String tipoCartaoBackend = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("content[0].description");
        String tipoCartaoFront = homeCardsScreen.getCardName();
        Assert.assertEquals(tipoCartaoBackend, tipoCartaoFront);
    }

    @Entao("valido que os quatro ultimos digitos do MC estao corretos")
    public void validoQueOsQuatroUltimosDigitosDoMCEstaoCorretos() {
        String digitosCartaoBackend = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("content[0].lastDigits");
        String digitosCartaoFront = homeCardsScreen.getCardLastFourDigits();
        Assert.assertEquals("Final " + digitosCartaoBackend, digitosCartaoFront);
    }

    @Entao("valido o final do numero {string} do meu cartao na home de cartoes")
    public void validoNumeroFinalMeuCartao(String numeroFinalMC) {
        homeCardsScreen.validateFinalNumberMCCard(numeroFinalMC);
    }

    @Entao("valido que transacoes recentes estao presentes na home de cartoes")
    public void validoQueTransacoesRecentesEstaoPresentesNaHomeDeCartoes() {
        homeCardsScreen.validateTransactionsScreen();
    }

    @Entao("valido os valores das transacoes recentes se estao corretos")
    public void validoOsValoresDasTransacoesRecentesSeEstaoCorretos() {
        List<BigDecimal> valorTransacoesBack = bffUtil.getListResponseMonetaryValue("recentTransactions.amountBRL");
        String newListFromFront = homeCardsScreen.getRecentTransactionsAmount().toString().replaceAll(IOS_WHITSPACE, "")
                .replace(EXCHANGE_CODE_WITHOUT_SPACE, "").replaceAll("\\s+", "")
                .replaceAll(REGEX_DOUBLE_BARREL_DOT, "");
        Assert.assertEquals(newListFromFront, valorTransacoesBack.toString()
                .replaceAll(WITHESPACE, "")
                .replaceAll("[.]", ","));
    }

    @Quando("clico no botao pagar fatura para acessar a tela de fatura fechada")
    @Entao("clico para abrir a tela de fatura fechada")
    public void clicoNoBotaoPagarFaturaParaAcessarATelaDeFaturaFechada() {
        homeCardsScreen.openInvoiceClosedScreen();
    }

    @Quando("clico para abrir a tela de fatura aberta")
    public void clicoParaAbrirATelaDeFaturaAberta() {
        homeCardsScreen.openInvoiceView();
    }

    @Quando("clico no botao pagar para para abrir a tela de pagamento")
    public void clicoNoBotaoPagarParaParaAbrirATelaDePagamento() {
        homeCardsScreen.openInvoicePaymentScreen();
        //VALIDAR QUE ACESSOU A TELA DE FATURA
    }

    @Entao("valido que o valor da fatura aberta presente na tela da home de cartoes esta correto")
    public void validoQueOValorDaFaturaAbertaPresenteNaTelaDaHomeDeCartoesEstaCorreto() {
        String valorFaturaAbertaBackend = bffUtil.getResponseStringValue("openedInvoice.totalValue");
        String valorFaturaAbertaFrontend = homeCardsScreen.getOpenedInvoiceTotalValue();
        Assert.assertEquals(EXCHANGE_CODE_WITH_SPACE + valorFaturaAbertaBackend.replace('.', ',').replace(",0", ",00"),
                valorFaturaAbertaFrontend
                        .replace(EXCHANGE_CODE_WITHOUT_SPACE + IOS_WHITSPACE, EXCHANGE_CODE_WITH_SPACE));
    }

    @Entao("valido que o valor da fatura fechada presente na tela da home de cartoes esta correto")
    public void validoQueOValorDaFaturaFechadaPresenteNaTelaDaHomeDeCartoesEstaCorreto() {
        String valorFaturaFechadaBackend = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("lastClosedInvoice.totalValue");
        String valorFaturaFechadaFrontend = homeCardsScreen.getClosedInvoiceTotalValue();
        Assert.assertEquals(EXCHANGE_CODE_WITH_SPACE + valorFaturaFechadaBackend.replace('.', ','),
                valorFaturaFechadaFrontend.replaceAll(REGEX_DOUBLE_BARREL_DOT, "").replace(IOS_WHITSPACE, WITHESPACE));
    }

    @Entao("valido que o texto de fechamento da fatura esta presente na tela da home de cartoes esta correto")
    public void validoQueOTextoDeFechamentoDaFaturaEstaPresenteNaTelaDaHomeDeCartoesEstaCorreto() {
        String dataFaturaAbertaBackend = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("openedInvoice.dateDescription");
        String dataFaturaAbertaFrontend = homeCardsScreen.getDateDescriptionOpenedInvoice();
        Assert.assertEquals(dataFaturaAbertaBackend, dataFaturaAbertaFrontend);
    }

    @Entao("valido que o texto de vencimento da fatura esta presente na tela da home de cartoes esta correto")
    public void validoQueOTextoDeVencimentoDaFaturaEstaPresenteNaTelaDaHomeDeCartoesEstaCorreto() {
        String dataFaturaFechadaBackend = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("lastClosedInvoice.dateDescription");
        String dataFaturaFechadaFront = homeCardsScreen.getDateDescriptionClosedInvoice();
        Assert.assertEquals(dataFaturaFechadaBackend, dataFaturaFechadaFront);
    }

    @Quando("clico no botao para ocultar os dados do cartao")
    public void clicoNoBotaoParaOcultarOsDadosDoCartao() {
        homeCardsScreen.clickShowHidenInformationButton();
    }

    @Entao("valido que os dados da home de cards foram ocultados")
    public void validoQueOsDadosDaHomeDeCardsForamOcultados() {
        Assert.assertFalse(homeCardsScreen.isInvoiceOpenedAmountVisible());
        Assert.assertFalse(homeCardsScreen.isValueInvoiceClosedVisible());
        Assert.assertFalse(homeCardsScreen.isRecentTransactionsVisible());
    }

    @Entao("valido que o botao para download do PDF esta sendo exibido")
    public void validoQueOBotaoParaDownloadDoPDFEstaSendoExibido() {
        Assert.assertTrue(homeCardsScreen.isInvoicePDFDownload());
    }

    @Entao("valido que o botao {string} do carrossel esta presente na tela")
    public void validoQueOBotaoDoCarrosselEstaPresenteNaTela(String carousel) {
        homeCardsScreen.validateInvoiceCarouseliIsVisible();
        List<String> cardTitle = homeCardsScreen.getInvoiceCarouselTitle();
        Assert.assertTrue(cardTitle.contains(carousel));
    }

    @Entao("valido que a data do melhor dia para compra esta presente na tela na home cartoes")
    public void validoQueADataDoMelhorDiaParaCompraEstaPresenteNaTelaDaHomeCartoes() {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeCardsScreen.isBestShoppingDayNumberVisible();
            homeCardsScreen.isBestShoppingDayVisible();
        } else {
            homeCardsScreen.isBestShoppingDayVisible();
        }
    }

    @Entao("valido se data do melhor dia para compra na home de cartoes esta correto")
    public void validoSeDataDoMelhorDiaParaCompraNaHomeDeCartoesEstaCorreto() {
        String melhorDiaParaCompra = AppiumDriverManager.shared().getResponse()
                .getBody().jsonPath().getString("account.bestShoppingDayDescription");

        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            // Utilizada a validação de plataforma pois o el android retorna dois locators - texto e data
            String textBestShoppingDay = homeCardsScreen.getBestShoppingDayText();
            Assert.assertEquals(TEXT_BEST_SHOPPING_DAY, textBestShoppingDay);
            String dateBestShoppingDay = homeCardsScreen.getBestShoppingDayNumber();
            Assert.assertEquals(melhorDiaParaCompra, dateBestShoppingDay);
        } else {
            // Utilizada a validação de plataforma pois o el iOS retorna o texto + data
            String melhorDiaParaCompraTela = homeCardsScreen.getBestShoppingDayText();
            Assert.assertEquals(TEXT_BEST_SHOPPING_DAY + WITHESPACE + melhorDiaParaCompra, melhorDiaParaCompraTela);
        }
    }

    @Entao("valido que o titulo da sessao para gerar o cartao virtual de credito esta correto")
    public void validoQueOTituloDaSessaoParaGerarOCartaoVirtualDeCreditoEstaCorreto() {
        Assert.assertTrue(homeCardsScreen.isVirtualCreditCardTitleDisplayed());
        Assert.assertEquals("Cartão Virtual Meu Cartão", homeCardsScreen.getVirtualCreditCardTitle());
    }

    @Entao("valido que o titulo da sessao para gerar o cartao virtual Multiplo OrbiBank esta correto")
    public void validoQueOTituloDaSessaoParaGerarOCartaoVirtualMultiploOrbiBankEstaCorreto() {
        Assert.assertTrue(homeCardsScreen.isVirtualCreditCardTitleDisplayed());
        Assert.assertEquals(ORBI_VIRTUAL_CARD, homeCardsScreen.getVirtualCreditCardTitle());
    }

    @Entao("valido que a descricao da sessao para gerar o cartao virtual de credito esta correto")
    public void validoQueADescricaoDaSessaoParaGerarOCartaoVirtualDeCreditoEstaCorreto() {
        Assert.assertTrue(homeCardsScreen.isVirtualCreditCardDescriptionDisplayed());
        Assert.assertEquals("Faça compras online utilizando o crédito do Meu Cartão!", homeCardsScreen.getVirtualCreditCardDescription());
    }

    @Quando("acesso a tela para gerar o cartao virtual de credito")
    @Quando("acesso a tela do cartao virtual")
    public void acessoATelaParaGerarOCartaoVirtualDeCredito() {
        homeCardsScreen.clickGenerateVirtualCreditCard();
    }

    @E("valido que o usuario nao possui cartoes")
    public void validoQueOUsuarioNaoPossuiCartoes() {
        Assert.assertTrue(homeCardsScreen.isInformationSymbolEnabled());
        Assert.assertTrue(homeCardsScreen.validateNoCardText());
    }

    @E("nao solicitou a segunda via")
    public void naoSolicitouASegundaVia() {
        Assert.assertEquals("Entre em contato com a Central de Atendimento para solicitar a segunda via do seu cartão.",
            homeCardsScreen.validateNoCardTextDescription());
    }

    @E("solicitou segunda via do cartao")
    public void solicitouSegundaViaDoCartao() {
        Assert.assertEquals("Aguarde a chegada da segunda via do seu cartão para desbloqueá-lo. Para isso,"
                + " acesse a opção ”Segunda via do cartão” logo abaixo.",
            homeCardsScreen.validateNoCardTextDescription());
    }

    @E("valido que o botao {string} do carrossel nao esta presente na tela")
    public void validoQueOBotaoDoCarrosselNaoEstaPresenteNaTela(String carousel) {
        homeCardsScreen.validateInvoiceCarouseliIsVisible();
        List<String> cardTitle = homeCardsScreen.getInvoiceCarouselTitle();
        Assert.assertFalse(cardTitle.contains(carousel));
    }

    @Quando("clico no botao {string} do carrossel na tela {string}")
    public void clicoNoBotaoDoCarrosselNaTela(String carousel, String screen) {
        baseScreen.clickItemShortcut(carousel, screen);
    }

    @Entao("valido que o carrousel de cartoes esta mostrando esse cartao desbloqueado")
    public void validoQueOCarrouselDeCartoesEstaMostrandoEsseCartaoDesbloqueado() {
        Assert.assertFalse(homeCardsScreen.isIconCardBlockedDisplayed());
        Assert.assertNotEquals("Cartão bloqueado", homeCardsScreen.getVirtualCreditCardTitle());
        Assert.assertEquals(ORBI_VIRTUAL_CARD, homeCardsScreen.getVirtualCreditCardTitle());
        Assert.assertEquals("Faça compras online utilizando o crédito do Cartão Orbi Bank!", homeCardsScreen.getVirtualCreditCardDescription());
    }
}
