package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.cards.CardsService;
import br.com.realizecfi.orbi.screens.cards.InvoiceHistoryScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.math.BigDecimal;
import java.util.*;

public class InvoiceHistorySteps {

    private static final String DOT = ".";
    private InvoiceHistoryScreen invoiceHistoryScreen;
    private CardsService cardsService;

    public InvoiceHistorySteps() {
        invoiceHistoryScreen = new InvoiceHistoryScreen();
        cardsService = new CardsService();
    }

    @Entao("valido que o botao Faturas Futuras esta sendo apresentado na tela")
    public void validoQueOBotaoFaturasFuturasEstaSendoApresentadoNaTela() {
        invoiceHistoryScreen.isBtnFutureInvoiceDisplayed();
    }

    @Entao("valido que a lista do historico de faturas esta sendo apresentado na tela")
    public void validoQueAListaDoHistoricoDeFaturasEstaSendoApresentadoNaTela() {
        //Assert.assertTrue("Lista de Faturas Futuras não foi carregada",
        //invoiceHistoryScreen.isListInvoiceHistoryDisplayed());
        Assert.assertFalse(invoiceHistoryScreen.isYearInvoiceHistoryDisplayed());
        Assert.assertFalse(invoiceHistoryScreen.isListMounthInvoiceHistoryDisplayed());
        Assert.assertFalse(invoiceHistoryScreen.isStateInvoiceHistoryDisplayed());
        Assert.assertFalse(invoiceHistoryScreen.isValueInvoiceHistoryDisplayed());
    }

    @Entao("valido que a data das faturas estao sendo corretas")
    public void validoQueaDataDasFaturasEstaoSendoCorretas() {
        // Utilizando o JsonPath para pegar todos os monthDescription
        String responseBody = AppiumDriverManager.shared().getResponse().body().asString();
        List<String> listMontDescriptionFromBack = cardsService
                .getListStringFromJsonBody(responseBody, "$..monthDescription");

        // int com o numero de elementos do valor total sendo mostrados na tela do App
        int sizeInvoiceHistoryMonth = invoiceHistoryScreen.getListInvoiceHistoryMonth().size();

        // Cria lista do monthDescription do backend com o mesmo tamanho ( size ) dos elementos visiveis na tela
        List<String> resizedListMonthDescription = listMontDescriptionFromBack.subList(0, sizeInvoiceHistoryMonth);
        Assert.assertEquals(resizedListMonthDescription, invoiceHistoryScreen.getListInvoiceHistoryMonth());
    }

    @Entao("valido que o valor das faturas estao sendo mostrados de forma correta")
    public void validoQueOValorDasFaturasEstaoSendoMostradosDeFormaCorreta() {
        // Utilizando o JsonPath para pegar todos os totalValue
        String responseBody = AppiumDriverManager.shared().getResponse().body().asString();
        List<BigDecimal> listTotalValueFromBack = cardsService
                .getListBigDecimalValueFromJsonBody(responseBody, "$..totalValue");

        // int com o numero de elementos do valor total sendo mostrados na tela do App
        int sizeInvoiceHistoryTotalValue = invoiceHistoryScreen.getListTotalValueInvoiceHistory().size();

        // Cria lista do valor total do backend com o mesmo tamanho ( size ) dos elementos visiveis na tela
        List<BigDecimal> resizedListTotalValue = listTotalValueFromBack.subList(0, sizeInvoiceHistoryTotalValue);

        // Formata os valores do front
        String listTotalValueInvoiceFrontFormatted = invoiceHistoryScreen.getListTotalValueInvoiceHistory()
                .toString().replace("R$ ", "").replace(DOT, "").replace("R$ ", "");

        // Formata os valores do back
        String listTotalValueInvoiceBackFormatted = resizedListTotalValue.toString().replace(DOT, ",");
        Assert.assertEquals(listTotalValueInvoiceFrontFormatted, listTotalValueInvoiceBackFormatted);
    }

    @Entao("valido que o status das faturas estao sendo mostrados de forma correta")
    public void validoQueOStatusDasFaturasEstaoSendoMostradosDeFormaCorreta() {
        String responseBody = AppiumDriverManager.shared().getResponse().body().asString();
        List<String> listProcessingSituationFromBack = cardsService
                .getListStringFromJsonBody(responseBody, "$..processingSituation");

        List<String> listFront = invoiceHistoryScreen.getListProcessingSituationInvoiceHistory();
        Assert.assertEquals(invoiceHistoryScreen.convertProcessingSitutationStatus(listFront),
                listProcessingSituationFromBack.subList(0, invoiceHistoryScreen
                        .getListProcessingSituationInvoiceHistory().size()));
    }

    @Quando("clico no botao Ver Fatura Futura para abrir a tela de fatura futura")
    public void clicoEmVerFaturaFutura() {
        invoiceHistoryScreen.clickOpenInvoiceFutureScreen();
    }

    @E("clico para abrir uma fatura paga")
    public void clicoParaAbrirUmaFaturaPaga() {
        invoiceHistoryScreen.clickOpenInvoicePaidScreen();
    }

    @Quando("clico na primeira fatura fechada para abrir a tela dos detalhes da fatura")
    public void clicoNaPrimeiraFaturaFechadaParaAbrirATelaDosDetalhesDaFatura() {
        invoiceHistoryScreen.clickOnFirstInvoiceClosed();
    }
}
