package br.com.realizecfi.orbi.steps.quickWithDrawal;

import br.com.realizecfi.orbi.screens.quickWithDrawal.HowDoesItWorkScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class HowDoesItWorkSteps {

    private HowDoesItWorkScreen howDoesItWorkScreen;

    public HowDoesItWorkSteps() {
        howDoesItWorkScreen = new HowDoesItWorkScreen();
    }

    @E("valido o texto {string}")
    public void validoOTexto(String txtHowDoesItWork) {
        howDoesItWorkScreen.validateScreenText(txtHowDoesItWork);
    }

    @Entao("navego no carrosel de imagens da tela")
    public void navegoNoCarroselDeImagensDaTela() {
        howDoesItWorkScreen.navigateOnCarousel();
    }

    @E("navego ate a ultima tela do carrossel")
    public void navegoAteAUltimaTelaDoCarrossel() {
        howDoesItWorkScreen.clickBtnNext();
        howDoesItWorkScreen.clickBtnNext();
    }

    @E("clico no botao Entendi")
    public void clicoNoBotaoEntendi() {
        howDoesItWorkScreen.iUnderstoodClick();
    }

    @Quando("clico em fechar")
    public void clicoEmFechar() {
        howDoesItWorkScreen.clickClosed();
    }
}
