package br.com.realizecfi.orbi.steps.commons;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BffAuthenticationService;
import br.com.realizecfi.orbi.base.datasource.QuickWithDrawalService;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class BFFCommonsSteps extends CardsService {

    private static final String BFF_DEVICEID = "bff_deviceid";
    private static final String DEVICE_ID = "2137645387";
    private static final String DEFAULT_PASSWORD_CARDS = "default_password_cards";
    private static final String ORBI_BFF_MOBILE_CARDS_BASEURI = "orbi.bff.mobile.cards.baseURI";
    private static final String LASTCLOSEDINVOICE_INVOICEDUEDATE = "lastClosedInvoice.invoiceDueDate";
    private static final String BF_PASSWORD_WITH_FUTURE_INVOICE = "bff_password_with_future_invoice";
    private static final String BF_USER_WITH_INSTALLMENT_PLAN = "mobile_bff_user_with_installment_plans";
    private static final String BF_USER_MULTIAPP = "user_with_orbi_bank_card";
    private static final String BF_USER_MULTIAPP_DUPLICATE_CARD = "user_with_duplicate_requested_cards";
    private static final String DATE = "2022-03-18";
    private CardsService cardsService;
    private QuickWithDrawalService saqueRapidoService;

    public BFFCommonsSteps() {
        cardsService = new CardsService();
        saqueRapidoService = new QuickWithDrawalService();
    }

    @Dado("autentico no BFF informando o usuario {string}")
    @Quando("autentico no BFF com usuario valido")
    public void queEstouLogadoNoOrbiInformandoUsuario() {
        String deviceId = propertiesUtil.getPropertyByName(BFF_DEVICEID);
        String username = propertiesUtil.getPropertyByName("moble_bff_username");
        String password = propertiesUtil.getPropertyByName("moble_bff_password");
        
        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @Quando("a partir da BFF executo a requisicao para {string} o aumento automatico limite do cartao Multi App")
    public void aPartirDaBFFExecutoARequisicaoParaAumentoAutomaticoDoLimiteDoCartaoMultiApp(
        String automaticLimit) {
        AppiumDriverManager.shared().setResponse(cardsService.updateAutomaticLimitIncrease(automaticLimit));
    }

    @Quando("autentico no BFF com usuario criado recentemente")
    public void autenticoNoBFFComUsuarioCriadoRecentemente() {
        String deviceId = propertiesUtil.getPropertyByName(BFF_DEVICEID);
        String username = AppiumDriverManager.shared().getTestData().get("cpf").toString();
        String password = "036559";

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @Dado("consulto a home de cards no BFF")
    public void consultoAHomeDeCardsNoBFF() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.getHomeCards());
    }

    @Quando("consulto os cartoes desse usuario no BFF")
    @Quando("consulto no BFF os cartoes criados desse usuario")
    public void consultoOsCartoesDesseUsuarioNoBFF() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.getCards());
    }

    @Quando("no BFF consulto a fatura fechada pela data")
    public void consultoOBFFParaPegarOValorDaFaturaFechada() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        String invoiceDueDate = cardsService.getHomeCards().getBody().jsonPath().getString(LASTCLOSEDINVOICE_INVOICEDUEDATE);
        AppiumDriverManager.shared().setResponse(cardsService.getInvoiceByDueDate(invoiceDueDate));
    }

    @Entao("no BFF consulto a fatura aberta pela data")
    public void noBFFConsultoAFaturaAbertaPelaData() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        String invoiceDueDate = cardsService.getHomeCards().getBody().jsonPath().getString("openedInvoice.invoiceDueDate");
        AppiumDriverManager.shared().setResponse(cardsService.getInvoiceByDueDate(invoiceDueDate));
    }

    @Quando("no BFF consulto os dados do pagamento da fatura fechada pela data da fatura")
    public void noBFFConsultoOsDadosDoPagamentoDaFaturaFechadaPelaDataDaFatura() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        String invoiceDueDate = cardsService.getHomeCards().getBody().jsonPath().getString(LASTCLOSEDINVOICE_INVOICEDUEDATE);
        // Passando invoiceDueDate fixo por conta - doo BUG: 4444823 - Endpoint de Faturas por Status esta omitindo fatura fechada
        AppiumDriverManager.shared().setResponse(cardsService.getPaymentsByInvoiceDueDate(DATE));
    }

    @Quando("no BFF consulto os dados do boleto gerado para a fatura fechada")
    public void noBFFConsultoOsDadosDoBoletoGeradoParaAFaturaFechada() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        String invoiceDueDate = cardsService.getHomeCards().getBody().jsonPath().getString(LASTCLOSEDINVOICE_INVOICEDUEDATE);
        String billetId = AppiumDriverManager.shared().getResponse().getBody().jsonPath().getString("lastClosedInvoice.billetId");
        AppiumDriverManager.shared().setResponse(cardsService.getInvoiceInvoiceSummaryByInvoiceDudeDateBilletId(invoiceDueDate, billetId));
    }

    @E("autentico no BFF um usuario com limite de Saque Rapido")
    public void autenticoNoBFFUmUsuarioComLimiteDeSaqueRapido() {
        String deviceId = propertiesUtil.getPropertyByName("bff_deviceid_SaqueRapido");
        String username = propertiesUtil.getPropertyByName("mobile_bff_username_SaqueRapido");
        String password = propertiesUtil.getPropertyByName("mobile_bff_password_SaqueRapido");

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @Quando("autentico no BFF um usuario com fatura parcelada")
    public void autenticoNoBFFUmUsuarioComFaturaParcelada() {
        String deviceId = propertiesUtil.getPropertyByName(BFF_DEVICEID);
        String username = propertiesUtil.getPropertyByName(BF_USER_WITH_INSTALLMENT_PLAN);
        String password = propertiesUtil.getPropertyByName(BF_PASSWORD_WITH_FUTURE_INVOICE);

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @E("autentico no BFF um usuario com fatura futura")
    public void autenticoNoBFFUmUsuarioComFaturaFutura() {
        String deviceId = propertiesUtil.getPropertyByName(BFF_DEVICEID);
        String username = propertiesUtil.getPropertyByName(BF_USER_MULTIAPP);
        String password = propertiesUtil.getPropertyByName(BF_PASSWORD_WITH_FUTURE_INVOICE);

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @Dado("autentico no bff com usuario multiplo")
    public void autenticoNoBffComUsuarioMultiplo() {
        String deviceId = DEVICE_ID;
        String username = propertiesUtil.getPropertyByName(BF_USER_MULTIAPP);
        String password = propertiesUtil.getPropertyByName(DEFAULT_PASSWORD_CARDS);

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
                new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @E("autentico no bff com usuario multiplo que solicitou segunda via de cartao")
    public void autenticoNoBffComUsuarioMultiploQueSolicitouSegundaViaDeCartao() {
        String deviceId = DEVICE_ID;
        String username = propertiesUtil.getPropertyByName(BF_USER_MULTIAPP_DUPLICATE_CARD);
        String password = propertiesUtil.getPropertyByName(DEFAULT_PASSWORD_CARDS);

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
            new BffAuthenticationService().authenticate(deviceId, username, password));
    }

    @E("consulto os limites de Saque Rapido do cliente")
    public void consultoOsLimitesDeSaqueRapidoDoCliente() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(saqueRapidoService.getLimitesSaqueRapido());
    }

    @Quando("consulto as faturas futuras no BFF")
    public void consultoAsFaturasFuturasNoBFF() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.getFutureInvoice());
    }

    @Quando("consulto o historico de faturas no BFF")
    public void consultoOHistoricoDeFaturasNoBFF() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.getInvoiceHistory());
    }

    @Quando("no BFF consulto os planos de parcelamento para a fatura fechada")
    public void noBFFConsultoOsPlanosDeParcelamentoParaAFaturaFechada() {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        String invoiceClosedDueDate = AppiumDriverManager.shared().getResponse().jsonPath().getString(LASTCLOSEDINVOICE_INVOICEDUEDATE);
        AppiumDriverManager.shared().setResponse(cardsService.getInstallmentPlans(DATE));
    }

    @Quando("no BFF consulto os planos de parcelamento para a fatura fechada com a data {string}")
    public void noBFFConsultoOsPlanosDeParcelamentoParaAFaturaFechadaComAData(String invoiceClosedDueDate) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.getInstallmentPlans(invoiceClosedDueDate));
    }

    @Quando("executo a requisicao para criar o cartao do tipo {string} com a flag de bloqueio {string}")
    public void crioOCartaoDoTipoComAFlagDeBloqueio(String cardType, String isBlocked) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
        AppiumDriverManager.shared().setResponse(cardsService.createCard(cardType, isBlocked));
        Assert.assertEquals(MathUtil.TWO_HUNDRED, AppiumDriverManager.shared().getResponse().statusCode());
    }
}
