package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.screens.home.HomeTermScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class HomeTermSteps {

    static final String TERM_ON = "Termo de Condições de Uso da Conta";
    static final String TERM_TWO = "Política de Privacidade e de Proteção de Dados Pessoais";
    static final String TERM_THREE = "Termos de Condições de uso do App Orbi Bank";

    static final String MENSAGEM_EXCECAO = "Não foi encontrado o valor desejado";
    private HomeTermScreen homeTermScreen;

    public HomeTermSteps() {
        homeTermScreen = new HomeTermScreen(); }

    @Entao("valido que estou na tela de termos e condicoes")
    public void validoTermosCondicoes() {
        Assert.assertTrue(homeTermScreen.validateTitleTermHome());
    }

    @Entao("valido o primeiro titulo da lista {string} e apresentado em tela")
    public void validoPrimeiroTituloDaListaDeTermEmTela(String listText) {
        Assert.assertTrue(homeTermScreen.findElementByText(listText).isDisplayed());
    }

    @Entao("valido o segundo titulo da lista {string} e apresentado em tela")
    public void validoSegundoTituloDaListaDeTermEmTela(String listText) {
        Assert.assertTrue(homeTermScreen.findElementByText(listText).isDisplayed());
    }

    @Entao("valido o terceiro titulo da lista {string} e apresentado em tela")
    public void validoTerceiroTituloDaListaDeTermEmTela(String listText) {
        Assert.assertTrue(homeTermScreen.findElementByText(listText).isDisplayed());
    }

    @Quando("clico no titulo {string} da lista de Termos e Condicoes")
    public void clicoNoTituloDaListaDeTermos(String titleTerm) {
        switch (titleTerm) {
            case TERM_ON:
                homeTermScreen.clickOnTitleTermOne();
                break;
            case TERM_TWO:
                homeTermScreen.clickOnTitleTermTwo();
                break;
            case TERM_THREE:
                homeTermScreen.clickOnTitleTermThree();
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    @Entao("devo ser redirecionado para a proxima tela e validar texto do termo {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarOInicioTermosCondicoes(String titleTerm) {
        switch (titleTerm) {
            case TERM_ON:
                Assert.assertTrue(homeTermScreen.validateTitleOneTerm());
                break;
            case TERM_TWO:
                Assert.assertTrue(homeTermScreen.validateTitleTwoTerm());
                break;
            case TERM_THREE:
                Assert.assertTrue(homeTermScreen.validateTitleThreeTerm());
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    @E("retorno para a tela anterior em Termos e Condições")
    public void retornoParaATelaAnterior() {
        homeTermScreen.clickOnReturn();
    }
}
