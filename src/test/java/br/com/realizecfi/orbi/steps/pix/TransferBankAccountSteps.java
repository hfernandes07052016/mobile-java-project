package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.ReceiptScreen;
import br.com.realizecfi.orbi.screens.pix.TransferBankAccountScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.util.Random;

public class TransferBankAccountSteps {

    private Random rand = new Random();
    private final TransferBankAccountScreen transferBankAccountScreen;
    private final ReceiptScreen receiptScreen;
    private final String bankName = "Realize CFI";
    private final String partialBankName = "Realize";
    private final String bankNumber = "27351731";
    private final String typeAgencia = "0001";
    private final String typeConta = "059152370-5";
    private final String typeCpf = "43276122006";
    private final String typeNome = "Cecília Ximenes Amorim";
    private final String pixInput = "R$ 52,22";

    private final String partialPixInput = "52";
    private final String descValue = "teste";

    private final int randonNumber = rand.nextInt(999999) + 999999999;
    private final int indexAgencia = 2;
    private final int indexConta = 3;
    private final int indexCPF = 4;
    private final int indexNome = 5;

    private final int pixValue = 3;
    private final int description = 4;
    private final int receiver = 5;
    private final int receiverBank = 7;

    public TransferBankAccountSteps() {
        transferBankAccountScreen = new TransferBankAccountScreen();
        receiptScreen = new ReceiptScreen();
    }

    @E("acessar nao tenho a chave do destinatario")
    public void acessarNaoTenhoChaveDoDestinatario() {
        transferBankAccountScreen.clickOnButtonTransferBankAccount();
    }

    @E("o app solicita que informe o banco")
    public void appSolicitaQueInformeBanco() {
        Assert.assertEquals("Selecione o banco", transferBankAccountScreen.getListBank());
    }

    @E("informar o banco valido")
    public void informarOBancoValido() {
        transferBankAccountScreen.inputBank(bankName);
    }

    @E("deve exibir os dados do banco para confirmacao")
    public void deveExibirOsDadosDoBancoParaConfirmacao() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            Assert.assertEquals(bankName + "\n" + bankNumber, transferBankAccountScreen.getSelectBank());
        } else {
            Assert.assertTrue(transferBankAccountScreen.getSelectBank().contains(bankName));
            Assert.assertTrue(transferBankAccountScreen.getSelectBank().contains(bankNumber));
        }
    }

    @E("confirmo o banco que desejo")
    public void confirmoOBancoQueDesejo() {
        transferBankAccountScreen.clickBankSelect();
    }

    @E("o app solicita que preencha os demais dados da conta")
    public void oAppSolicitaQuePreenchaOsDemaisDadosDaConta() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            Assert.assertEquals("Preencha os dados da conta", transferBankAccountScreen.getTitle());
        } else {
            transferBankAccountScreen.getTitleElement();
        }
    }

    @Quando("preencher os campos com dados validos")
    public void preencherOsCamposComDadosValidos() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            transferBankAccountScreen.setValueAccount(indexCPF, typeCpf);
            transferBankAccountScreen.setValueAccount(indexAgencia, typeAgencia);
            transferBankAccountScreen.setValueAccount(indexConta, typeConta);
            transferBankAccountScreen.setValueAccount(indexNome, typeNome);
            transferBankAccountScreen.selectfield(indexAgencia);
            transferBankAccountScreen.selectValueAccountType(1, 2);
            transferBankAccountScreen.clickTittle();
        } else {
            transferBankAccountScreen.setValueAgency(typeAgencia);
            transferBankAccountScreen.setValueAccountNumber(typeConta);
            transferBankAccountScreen.setValueCpfCnpj(typeCpf);
            transferBankAccountScreen.setValueName(typeNome);
            transferBankAccountScreen.selectAccountType();
            transferBankAccountScreen.clickTittle();
        }
    }

    @Quando("preencher os campos com dados randomicos")
    public void preencherOsCamposComDadosRandomicos() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            transferBankAccountScreen.setValueAccount(indexCPF, typeCpf);
            transferBankAccountScreen.setValueAccount(indexAgencia, typeAgencia);
            transferBankAccountScreen.setValueAccount(indexConta, Integer.toString(randonNumber));
            transferBankAccountScreen.setValueAccount(indexNome, typeNome);
            transferBankAccountScreen.selectfield(indexAgencia);
            transferBankAccountScreen.selectValueAccountType(1, 2);
            transferBankAccountScreen.clickTittle();
        } else {
            transferBankAccountScreen.setValueAgency(typeAgencia);
            transferBankAccountScreen.setValueAccountNumber(Integer.toString(randonNumber));
            transferBankAccountScreen.setValueCpfCnpj(typeCpf);
            transferBankAccountScreen.setValueName(typeNome);
            transferBankAccountScreen.selectAccountType();
            transferBankAccountScreen.clickTittle();
        }
    }

    @E("o botao continuar habilitado")
    public void botaoContinuarHabilitado() {
        transferBankAccountScreen.verifyContinueBtn();
    }

    @E("o botao continuar foi acionado")
    public void continuarTransacaoManual() {
        transferBankAccountScreen.continueTransaction();
    }

    @Entao("a transação é concluida")
    public void validarTelaDeConclusao() {
        Assert.assertEquals("Prontinho! Sua transferência foi enviada", transferBankAccountScreen.getTitle());
    }

    @E("a possibilidade de ver o comprovante é exibida")
    public void validarPossibilidadeDeComprovante() {
        transferBankAccountScreen.verificarBtnComprovante();
    }

    @Quando("solicitar o comprovante")
    public void solicitarComprovante() {
        transferBankAccountScreen.clickReceiptBtn();
    }

    @E("valido as informacoes no comprovante de transferencia por dados manual")
    public void validarComprovanteDadosManual() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            Assert.assertEquals(pixInput, receiptScreen.validateReceiptInfo(pixValue));
            Assert.assertEquals(descValue, receiptScreen.validateReceiptInfo(description));
            Assert.assertEquals(typeNome, receiptScreen.validateReceiptInfo(receiver));
            Assert.assertEquals(bankName, receiptScreen.validateReceiptInfo(receiverBank));
        } else {
            Assert.assertTrue(receiptScreen.validateReceiptInfo(pixValue).contains(partialPixInput));
            Assert.assertTrue(receiptScreen.validateReceiptInfo(description).contains(descValue));
            Assert.assertTrue(receiptScreen.validateReceiptInfo(receiver).contains("Ximenes"));
            Assert.assertTrue(receiptScreen.validateReceiptInfo(receiverBank).contains(partialBankName));
        }
    }

    @E("valido as informacoes no comprovante de transferencia por chave pix")
    public void validarComprovanteChavePix() {
        if (transferBankAccountScreen.platformNameIsAndroid()) {
            Assert.assertEquals(pixInput, receiptScreen.validateReceiptInfo(pixValue));
        } else {
            Assert.assertTrue(receiptScreen.validateReceiptInfo(pixValue).contains(partialPixInput));
        }
    }
}
