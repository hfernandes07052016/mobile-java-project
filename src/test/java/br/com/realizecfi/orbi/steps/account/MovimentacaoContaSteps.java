package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.account.MovimentacoesContaScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class MovimentacaoContaSteps {

    private static final String NOT_FINANCIAL_MOVEMENT = "Você não tem movimentações nas datas selecionadas";
    private final MovimentacoesContaScreen movimentacoesContaScreen;
    private final PropertiesUtil propertiesUtil;

    public MovimentacaoContaSteps() {
        movimentacoesContaScreen = new MovimentacoesContaScreen();
        propertiesUtil = new PropertiesUtil();
    }

    @E("seleciono opcao de periodo dos ultimos {string} dias")
    public void selecionoOpcaoDePeriodoDosUltimosDaysDias(String days) {
        movimentacoesContaScreen.selectPremadeFilter(days);
    }

    @Quando("clico no botao de filtrar movimentacoes")
    public void clicoNoBotaoDeFiltrarMovimentacoes() {
        movimentacoesContaScreen.clickOnFilterButton();
    }

    @Entao("devera retornar a lista de transacoes do periodo selecionado")
    public void deveraRetornarAListaDeTransacoesDoPeriodoSelecionado() {
        Assert.assertTrue(movimentacoesContaScreen.isFilterTagEnabled());

        if (!movimentacoesContaScreen.isEmptyListVisible()) {
            Assert.assertTrue(movimentacoesContaScreen.checkTransactionList());
        } else {
            Assert.assertEquals(NOT_FINANCIAL_MOVEMENT, movimentacoesContaScreen.getTextEmptyList());
        }
    }

    @E("seleciono opcao de periodo personalizada")
    public void selecionoOpcaoDePeriodoPersonalizada() {
        movimentacoesContaScreen.selectCustomerFilter();
    }

    @E("aplico o filtro selecionado")
    public void aplicoOFiltroSelecionado() {
        movimentacoesContaScreen.applyFilter();
    }

    @E("clico para informar a data de inicio")
    public void clicoParaInformarADataDeInicio() {
        movimentacoesContaScreen.selectInitialDate();
    }

    @E("clico para informar a data de fim")
    public void clicoParaInformarADataDeFim() {
        movimentacoesContaScreen.selectEndDate();
    }

    @Quando("clico no botao de Compartilhar movimentacoes")
    public void clicoNoBotaoDeCompartilharMovimentacoes() {
        movimentacoesContaScreen.clickOnShareMovement();
    }

    @Entao("verifico se o arquivo pdf foi gerado para a conta {string}")
    public void verificoSeOArquivoPdfFoiGerado(String conta) {
        Assert.assertTrue(movimentacoesContaScreen.checkFilePdfMov(propertiesUtil.getPropertyByName(conta)));
    }

    @E("clico no botao Baixar na tela Compartilhar movimentacoes")
    public void clicoNoBotaoBaixarNaTelaCompartilharMovimentacoes() {
        movimentacoesContaScreen.applyShare();
    }

    @E("clico no recibo de comprovante na tela de Movimentacoes")
    public void clicoNoReciboDeComprovanteNaTelaDeMovimentacoes() {
        Assert.assertTrue(movimentacoesContaScreen.checkTransactionList());
        movimentacoesContaScreen.clickInLastReceipt();
    }

    @E("valido que o saldo da conta e mostrado na tela")
    public void validoSaldoDaContaNaTela() {
        Assert.assertTrue(movimentacoesContaScreen.isBalanceCardViewVisible());
    }
}
