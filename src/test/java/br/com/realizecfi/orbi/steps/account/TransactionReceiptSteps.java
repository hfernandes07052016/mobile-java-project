package br.com.realizecfi.orbi.steps.account;

import br.com.realizecfi.orbi.screens.account.TransactionReceiptScreen;
import br.com.realizecfi.orbi.screens.generic.GenericScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;

public class TransactionReceiptSteps {
    private TransactionReceiptScreen transactionReceiptScreen;
    private GenericScreen genericScreen;
    private List<String> receiptData;

    public TransactionReceiptSteps() {
        transactionReceiptScreen = new TransactionReceiptScreen();
        genericScreen = new GenericScreen();
    }

    @Entao("verifico que estou na tela {string} de Transacoes")
    public void verificoQueOUsuarioEstaNaTelaDeComprovanteDeTransacoes(String titleScreen) {
        Assert.assertTrue(genericScreen.validateScreenTitle(titleScreen));
    }

    @E("valido que o comprovante tenha os seguintes dados da transacao: {string}, {string}, {string}")
    public void validoQueOComprovanteTenhaOsSeguintesDadosDaTransacao(String idTransaction, String valuePayment, String datePayment) {
        receiptData = new ArrayList<>();
        receiptData.add(idTransaction);
        receiptData.add(valuePayment);
        receiptData.add(datePayment);

        Assert.assertTrue(transactionReceiptScreen.checkTransactionData(receiptData));
    }

    @E("valido que o comprovante tenha os dados do destinatario: {string}")
    public void validoQueOComprovanteTenhaOsDadosDoDestinatario(String name) {
        receiptData = new ArrayList<>();
        receiptData.add(name);

        Assert.assertTrue(transactionReceiptScreen.checkTransactionData(receiptData));
    }

    @E("valido que o comprovante tenha os dados do pagador: {string}, {string}")
    public void validoQueOComprovanteTenhaOsDadosDoPagador(String name, String bank) {
        receiptData = new ArrayList<>();
        receiptData.add(name);
        receiptData.add(bank);

        Assert.assertTrue(transactionReceiptScreen.checkOriginAccountData(receiptData));
    }

    @E("valido que e possivel clicar no botao Compartilhar na tela Comprovante de Transacoes")
    public void validoSeOBotaoEstaDisponivelParaCliqueEClico() {
        transactionReceiptScreen.checkBtnShare();
        transactionReceiptScreen.clickBtnShare();
    }

    @E("clico no botao Ver Comprovante na tela de detalhes da transacao")
    public void verificoSeOBotaoVerEstaDisponivelParaCliqueEClico() {
        transactionReceiptScreen.clickBtnSeeReceipt();
    }
}
