package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.InformeDeRendimentosScreen;
import io.cucumber.java.pt.E;

public class InformeDeRendimentoSteps {

    private final InformeDeRendimentosScreen informeDeRendimentosScreen;

    public InformeDeRendimentoSteps() {
        informeDeRendimentosScreen = new InformeDeRendimentosScreen();
    }

    @E("seleciono o ano base {string}")
    public void selecionoOAnoBase(String year) {
        informeDeRendimentosScreen.selectYear(year);
    }

    @E("valido os dados do informe de rendimento: {string}, {string}, {string}, {string}, {string}")
    public void validoOsDadosDoInformeDeRendimento(String name, String cpf, String agencia, String conta, String ano) {
        informeDeRendimentosScreen.checkIncomeInfos(name, cpf, agencia, conta, ano);
    }

    @E("clico no botao de Consultar")
    public void clicoNoBotaoDeConfirmar() {
        informeDeRendimentosScreen.clickOnConfirm();
    }
}
