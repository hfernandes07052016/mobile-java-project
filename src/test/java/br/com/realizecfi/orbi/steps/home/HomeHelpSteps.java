package br.com.realizecfi.orbi.steps.home;

import br.com.realizecfi.orbi.screens.home.HomeHelpScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class HomeHelpSteps {

    static final String ANDROID = "Android";
    static final String PLATFORM = "platformName";
    private HomeHelpScreen homeHelpScreen;

    public HomeHelpSteps() {
        homeHelpScreen = new HomeHelpScreen(); }

    @Entao("valido o primeiro titulo da lista de ajuda {string} e apresentado em tela")
    public void validoPrimeiroTituloDaListaDeAjudaEmTela(String listText) {
        homeHelpScreen.validateHelpList(listText);
    }

    @Entao("valido o segundo titulo da lista de ajuda {string} e apresentado em tela")
    public void validoSegundoTituloDaListaDeAjudaEmTela(String listText) {
        homeHelpScreen.validateHelpList(listText);
    }

    @Entao("valido o terceiro titulo da lista de ajuda {string} e apresentado em tela")
    public void validoTerceiroTituloDaListaDeAjudaEmTela(String listText) {
        homeHelpScreen.validateHelpList(listText);
    }

    @Entao("valido o quarto titulo da lista de ajuda {string} e apresentado em tela")
    public void validoQuartoTituloDaListaDeAjudaEmTela(String listText) {
        homeHelpScreen.validateHelpList(listText);
    }

    @Entao("valido o quinto titulo da lista de ajuda {string} e apresentado em tela")
    public void validoQuintoTituloDaListaDeAjudaEmTela(String listText) {
        homeHelpScreen.validateHelpList(listText);
    }

    @Entao("clico no primeiro titulo da lista de ajuda")
    public void clicoNoPrimeiroTituloDaListaDeAjuda() {
        homeHelpScreen.clickOnTitleHelpOne();
    }

    @Entao("clico no segundo titulo da lista de ajuda")
    public void clicoNoSegundoTituloDaListaDeAjuda() {
        homeHelpScreen.clickOnTitleHelpTwo();
    }

    @Entao("clico no terceiro titulo da lista de ajuda")
    public void clicoNoTerceiroTituloDaListaDeAjuda() {
        homeHelpScreen.clickOnTitleHelpThree();
    }

    @Entao("clico no quarto titulo da lista de ajuda")
    public void clicoNoQuartoTituloDaListaDeAjuda() {
        homeHelpScreen.clickOnTitleHelpFour();
    }

    @Entao("clico no quinto titulo da lista de ajuda")
    public void clicoNoQuintoTituloDaListaDeAjuda() {
        homeHelpScreen.clickOnTitleHelpFive();
    }

    @Entao("devo ser redirecionado para a proxima tela e validar o primeiro titulo {string} e com o texto {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarPrimeiroTitulo(String titleHelp, String textHelp) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeHelpScreen.validateHelpData(textHelp);
        } else {
            homeHelpScreen.validateHelpDataOneIos(titleHelp, textHelp);
        }
    }

    @Entao("devo ser redirecionado para a proxima tela e validar o segundo titulo {string} e com o texto {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarSegundoTitulo(String titleHelp, String textHelp) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeHelpScreen.validateHelpData(textHelp);
        } else {
            homeHelpScreen.validateHelpDataTwoIos(titleHelp, textHelp);
        }
    }

    @Entao("devo ser redirecionado para a proxima tela e validar o terceiro titulo {string} e com o texto {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarTerceiroTitulo(String titleHelp, String textHelp) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeHelpScreen.validateHelpData(textHelp);
        } else {
            homeHelpScreen.validateHelpDataThreeIos(titleHelp, textHelp);
        }
    }

    @Entao("devo ser redirecionado para a proxima tela e validar o quarto titulo {string} e com o texto {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarQuartoTitulo(String titleHelp, String textHelp) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeHelpScreen.validateHelpData(textHelp);
        } else {
            homeHelpScreen.validateHelpDataFourIos(titleHelp, textHelp);
        }
    }

    @Entao("devo ser redirecionado para a proxima tela e validar o quinto titulo {string} e com o texto {string}")
    public void devoSerRedirecionadoParaProximaTelaEvalidarQuintoTitulo(String titleHelp, String textHelp) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            homeHelpScreen.validateHelpData(textHelp);
        } else {
            homeHelpScreen.validateHelpDataFiveIos(titleHelp, textHelp);
        }
    }

    @Quando("clico no botao Abrir assistente virtual na Ajuda")
    public void clicoNoBotaoAbrirAssistenteVirtualNaAjuda() {
        homeHelpScreen.clickOnOpenChat();
    }

    @E("estou na tela de Ajuda da Home")
    public void estouNaTelaDeDaHome() {
        homeHelpScreen.validateTitleHelpHome("Ajuda");
    }

    @E("retorno para a tela anterior em Ajuda")
    public void retornoParaATelaAnterior() {
        homeHelpScreen.clickOnReturn();
    }
}
