package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BffAuthenticationService;
import br.com.realizecfi.orbi.base.datasource.account.AccountService;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.base.datasource.cards.OrbiCardsManagerService;
import br.com.realizecfi.orbi.base.datasource.person.PersonService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.cards.CardCvvValidationScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class CardCvvValidationSteps {

    private String cardId;
    private String orbiPersonId;
    private String orbiAccountId;
    private String cardNumber;
    private String cardCvv;
    private String deviceId;
    private String username;
    private String password;
    private static final String DUPLICATE_MULTI_APP = "DUPLICATE_MULTI_APP";
    private static final String BF_USER_MULTIAPP_DUPLICATE_CARD = "user_with_duplicate_requested_cards";
    private CardCvvValidationScreen cardCvvValidationScreen;
    private CardsService cardsService;
    private PersonService personService;
    private AccountService accountService;
    private OrbiCardsManagerService orbiCardsManagerService;
    private PropertiesUtil propertiesUtil;

    public CardCvvValidationSteps() {
        cardCvvValidationScreen = new CardCvvValidationScreen();
    }

    @Entao("estou na tela de validar o cvv do cartao")
    public void estouNaTelaDeValidarOCvvDoCartao() {
        Assert.assertTrue(cardCvvValidationScreen.txtValidateCvvTitleIsDisplayed());
        Assert.assertTrue(cardCvvValidationScreen.txtValidateCvvDescriptionIsDisplayed());
        Assert.assertTrue(cardCvvValidationScreen.txtFieldCvvIsDisplayed());
        Assert.assertTrue(cardCvvValidationScreen.btnCloseIsDisplayed());
    }

    @E("valido o titulo da tela de validar o cvv do cartao")
    public void validoOTituloDaTelaDeValidarOCvvDoCartao() {
        Assert.assertEquals("Insira o código de segurança do Cartão Orbi Bank",
            cardCvvValidationScreen.getTxtValidateCvvTitle());
    }

    @E("valido a descricao da tela de validar o cvv do cartao")
    public void validoADescricaoDaTelaDeValidarOCvvDoCartao() {
        Assert.assertEquals("Insira os 3 números do código de segurança que se encontra no verso do cartão",
            cardCvvValidationScreen.getTxtValidateCvvDescription());
    }

    @Quando("digito o Cvv do cartao")
    public void digitoOCvvDoCartao() throws InterruptedException {
        cardCvvValidationScreen.inputCvv(getCardCvv());
        Thread.sleep(500);
    }

    public String getCardCvv() {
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
        cardCvv = orbiCardsManagerService.getCardRealDataByPath(cardId, orbiAccountId, "cvv");

        return cardCvv;
    }
}
