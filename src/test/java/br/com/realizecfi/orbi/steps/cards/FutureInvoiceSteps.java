package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.screens.cards.FutureInvoiceScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.math.BigDecimal;
import java.util.List;

public class FutureInvoiceSteps {

    public static final String DOT = ".";
    public static final String MONTH_DESCRIPTION_PATH = "$..monthDescription";
    public static final String ANDROID = "Android";
    public static final String PLATFORM = "platformName";

    String responseBody;
    private CardsService cardsService;
    private FutureInvoiceScreen futureInvoiceScreen;

    public FutureInvoiceSteps() {
        futureInvoiceScreen = new FutureInvoiceScreen();
        cardsService = new CardsService();
    }

    @Entao("valido que a tela de Fatura Futura esta mostrando a mensagem de listagem de faturas vazia")
    public void validoQueATelaDeFaturaFuturaEstaMostrandoAMensagemDeListagemDeFaturasVazia() {
        Assert.assertTrue(futureInvoiceScreen.isEmptyFutureInvoiceListDisplayed());
        Assert.assertEquals("Não há nenhum lançamento até o momento.",
                    futureInvoiceScreen.getTextEmptyFutureInvoiceList().replace("\n", " "));
    }

    @Entao("valido que a tela de fatura futura foi carregada com sucesso")
    public void validoQueATelaDeFaturaFuturaFoiCarregadaComSucesso() {
        Assert.assertFalse(futureInvoiceScreen.isYearFutureInvoiceDisplayed());
        Assert.assertFalse(futureInvoiceScreen.isMonthFutureInvoiceDisplayed());
        Assert.assertFalse(futureInvoiceScreen.isStateFutureInvoiceDisplayed());
        Assert.assertFalse(futureInvoiceScreen.isSYearFutureInvoiceDisplayed());
    }

    @Entao("valido que a data das faturas futuras estao sendo mostradas de forma correta")
    public void validoQueAsDatasDasFaturasFuturasEstaoSendoMostradasDeFormaCorreta() {
        responseBody = AppiumDriverManager.shared().getResponse().body().asString();
        List<String> monthDescriptionBack = cardsService
                .getListStringFromJsonBody(responseBody, MONTH_DESCRIPTION_PATH);
        List<String> futureInvoicesFront = futureInvoiceScreen.getListFutureInvoiceMonth();

        if (monthDescriptionBack.size() == futureInvoicesFront.size() && futureInvoicesFront.size() > 0) {
            Assert.assertEquals(monthDescriptionBack, futureInvoicesFront);
        } else {
            // Cria lista do monthDescription do backend com o mesmo tamanho ( size ) dos elementos visiveis na tela
            List<String> resizedListMonthDescription = monthDescriptionBack.subList(0, futureInvoicesFront.size());
            Assert.assertEquals(resizedListMonthDescription, futureInvoicesFront);
        }
    }

    @Entao("valido que o valor das faturas futuras estao sendo mostrados de forma correta")
    public void validoQueOValorDasFaturasFuturasEstaoSendoMostradosDeFormaCorreta() {
        responseBody = AppiumDriverManager.shared().getResponse().body().asString();

        // Utilizando o JsonPath para pegar todos os totalValue
        List<BigDecimal> lisValueFutureInvoiceFromBack = cardsService
                .getListBigDecimalValueFromJsonBody(responseBody, "$..totalValue");

        // int com o numero de elementos do valor total sendo mostrados na tela do App
        List<String> futureInvoiceValues = futureInvoiceScreen.getListFutureInvoiceValue();

        // Formata os valores do back
        List<BigDecimal> resizedListValueDescription = lisValueFutureInvoiceFromBack
                .subList(0, futureInvoiceValues.size());
        String listTotalValueInvoiceFutureBackFormatted = resizedListValueDescription.toString().replace(DOT, ",");

        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            // Formata os valores do front
            String listTotalValueInvoiceFutureFrontFormattedAndroid = futureInvoiceValues
                    .toString().replace("R$ ", "").replace(DOT, "");

            Assert.assertEquals(listTotalValueInvoiceFutureFrontFormattedAndroid,
                    listTotalValueInvoiceFutureBackFormatted);
        } else {
            String listTotalValueInvoiceFutureFrontFormattedIOS = futureInvoiceValues
                        .toString().replace("R$ ", "").replace(" ,", "");
            Assert.assertEquals(listTotalValueInvoiceFutureFrontFormattedIOS, listTotalValueInvoiceFutureBackFormatted);
        }
    }

    @Entao("valido que o status das faturas futuras estao sendo mostrados de forma correta")
    public void validoQueOStatusDasFaturasFuturasEstaoSendoMostradosDeFormaCorreta() {
        responseBody = AppiumDriverManager.shared().getResponse().body().asString();
        List<String> listProcessingSituationFromBack = cardsService
                .getListStringFromJsonBody(responseBody, "$..processingSituation");

        List<String> futureInvoiceStates = futureInvoiceScreen.getListFutureInvoiceState();

        List<String> resizedListState = listProcessingSituationFromBack.subList(0, futureInvoiceStates.size());

        // Converte a List de ex: Fatura Fechada para CLOSED
        List<String> listStateFormated = futureInvoiceScreen.convertStateList(futureInvoiceStates);

        Assert.assertEquals(resizedListState, listStateFormated);
    }
}
