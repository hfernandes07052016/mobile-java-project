package br.com.realizecfi.orbi.steps.commons;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.io.IOException;
import java.text.ParseException;

import static org.hamcrest.Matchers.containsString;

public class CommonsSteps {

    private static final String PLATFORM = "platformName";
    private static final String IOS = "iOS";

    private GenericScreen genericScreen;

    public CommonsSteps() {
        genericScreen = new GenericScreen();
    }

    @Entao("valido que estou na tela {string}")
    @Entao("a cliente e direcionada para a tela de {string}")
    public void validarTituloTela(String tituloTela) {
        Assert.assertTrue(genericScreen.validateScreenTitle(tituloTela));
    }

    @Entao("o botao {string} da tela esta desabilitado")
    public void validarBotaoDesabilitadoTela(String buttonScreen) {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            Assert.assertTrue(genericScreen.validateButtonOnScreen(buttonScreen));

            return;
        }

        Assert.assertFalse(genericScreen.validateButtonOnScreen(buttonScreen));
    }

    @Entao("o botao {string} da tela esta habilitado")
    public void validarBotaoHabilitadoTela(String buttonScreen) {
        Assert.assertTrue(genericScreen.validateButtonOnScreen(buttonScreen));
    }

    @Entao("verifico o texto {string}")
    @Entao("valido a mensagem {string}")
    public void verificoOTexto(String message) throws IOException {
        genericScreen.compareScreenTextsWithJson(message);
    }

    @Entao("valido se contem o trecho {string}")
    public void verificoOTrecho(String snippet) throws IOException {
        genericScreen.comparePartOfTextsWithJson(snippet);
    }

    @E("clico no atalho do carrossel {string} na tela {string}")
    @Dado("que clico no atalho do carrossel {string} na tela {string}")
    public void clicoNoAtalhoDoCarrosselNaTela(String shortcut, String screen) {
        genericScreen.clickItemShortcut(shortcut, screen);
    }

    @E("seleciono a data {string}")
    public void selecionoAData(String date) throws ParseException {
        genericScreen.inputDatePicker(date);
    }

    @Entao("no response deve exibir a mensagem {string}")
    @Entao("no response deve exibir a mensagem de erro {string}")
    public void deveExibirMensagem(String message) {
        AppiumDriverManager.shared().getResponse().then().body(containsString(message));
    }
}
