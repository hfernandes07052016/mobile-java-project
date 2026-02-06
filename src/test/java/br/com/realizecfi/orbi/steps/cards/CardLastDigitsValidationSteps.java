package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BffAuthenticationService;
import br.com.realizecfi.orbi.base.datasource.account.AccountService;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.datasource.cards.OrbiCardsManagerService;
import br.com.realizecfi.orbi.base.datasource.person.PersonService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.cards.CardLastDigitsValidationScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CardLastDigitsValidationSteps {

    private String cardId;
    private String orbiPersonId;
    private String orbiAccountId;
    private String cardNumber;
    private String cardLastDigits;
    private String deviceId;
    private String username;
    private String password;
    private static final String DUPLICATE_MULTI_APP = "DUPLICATE_MULTI_APP";
    private static final String BF_USER_MULTIAPP_DUPLICATE_CARD = "user_with_duplicate_requested_cards";
    private CardLastDigitsValidationScreen cardLastDigitsValidationScreen;
    private CardsService cardsService;
    private PersonService personService;
    private AccountService accountService;
    private OrbiCardsManagerService orbiCardsManagerService;
    private PropertiesUtil propertiesUtil;

    public CardLastDigitsValidationSteps() {
        cardLastDigitsValidationScreen = new CardLastDigitsValidationScreen();
    }

    @Entao("estou na tela de validar os ultimos 4 digitos do cartao")
    public void estouNaTelaDeValidarOsUltimos4DigitosDoCartao() {
        Assert.assertTrue(cardLastDigitsValidationScreen.txtValidateCardLastDigitsTitleIsDisplayed());
        Assert.assertTrue(cardLastDigitsValidationScreen.txtValidateCardLastDigitsDescriptionIsDisplayed());
        Assert.assertTrue(cardLastDigitsValidationScreen.txtFieldLastDigitsIsDisplayed());
        Assert.assertTrue(cardLastDigitsValidationScreen.btnCloseIsDisplayed());
    }

    @Quando("digito os ultimos 4 digitos do cartao")
    public void digitoOsUltimosDigitosDoCartao() throws InterruptedException {
        cardNumber = getCardNumber();
        cardLastDigits = cardNumber.substring(cardNumber.length() - 4);
        cardLastDigitsValidationScreen.inputLastDigits(cardLastDigits);
    }

    public String getCardNumber() {
        propertiesUtil = new PropertiesUtil();
        deviceId = "2137645387";
        username = propertiesUtil.getPropertyByName(BF_USER_MULTIAPP_DUPLICATE_CARD);
        password = propertiesUtil.getPropertyByName("default_password_cards");

        // Aut. na api
        AppiumDriverManager.shared().setRequest(
            new BffAuthenticationService().authenticate(deviceId, username, password));

        // Consulta Id do Cartao
        cardsService = new CardsService();
        AppiumDriverManager.shared().setResponse(cardsService.getCardByCardType(DUPLICATE_MULTI_APP));
        cardId = AppiumDriverManager.shared().getResponse().jsonPath().getString("content.id[0]");

        // Consulta PersonId
        personService = new PersonService();
        orbiPersonId = personService.findPersonByCPFOrCNPJ(username);

        // Consulta Orbi Account Id
        accountService = new AccountService();
        orbiAccountId = accountService.findOrbiAccountIdByPersonId(orbiPersonId);

        // Consulta o numero do cartao
        orbiCardsManagerService = new OrbiCardsManagerService();
        cardNumber = orbiCardsManagerService.getCardRealDataByPath(cardId, orbiAccountId, "number");

        return cardNumber;
    }

    @E("valido o titulo da tela de validar os ultimos 4 digitos do cartao")
    public void validoOTituloDaTelaDeValidarOsUltimosDigitosDoCartao() {
        Assert.assertEquals("Últimos 4 dígitos do Cartão Orbi Bank",
            cardLastDigitsValidationScreen.getTxtValidateCardLastDigitsTitle());
    }

    @E("valido a descricao da tela de validar os ultimos 4 digitos do cartao")
    public void validoADescricaoDaTelaDeValidarOsUltimosDigitosDoCartao() {
        Assert.assertEquals("Digite abaixo os últimos 4 dígitos do seu cartão Orbi Bank",
            cardLastDigitsValidationScreen.getTxtValidateCardLastDigitsDescription());
    }
}
