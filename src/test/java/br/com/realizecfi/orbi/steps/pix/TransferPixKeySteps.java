package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.*;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import java.util.Objects;

public class TransferPixKeySteps {
    private final int pixValue = 3;
    private final int description = 4;
    private final int receiver = 5;
    private final int receiverBank = 7;
    private final String bankName = "Realize CFI";
    private final String typeCPF = "CPF";
    private final String typeEmail = "EMAIL";
    private final String typePhone = "CELULAR";
    private final String typeEvp = "EVP";
    private final String typeNome = "Cecília Ximenes Amorim";
    private final String descValue = "teste";
    private final String pixInput = "R$ 52,22";

    private final MenuPixScreen menuPixScreen;
    private final TransferPixKeyScreen transferPixKeyScreen;
    private final ReceiptScreen receiptScreen;

    public TransferPixKeySteps() {
        menuPixScreen = new MenuPixScreen();
        transferPixKeyScreen = new TransferPixKeyScreen();
        receiptScreen = new ReceiptScreen();
    }

    @E("eu acessar transferir")
    public void clicoNaOpcaoTransferir() {
        menuPixScreen.clickNaOpcaoTransferir();
    }

    @E("clico em Pix copia e cola")
    public void clicoCopiaEcola() {
        menuPixScreen.clickPixCopiaEcola();
    }

    @E("clico no botao voltar home Pix")
    public void clicoNoBotaoVoltarHomePix() {
        menuPixScreen.clickVoltarHomePix();
    }

    @Quando("clico na opcao selecionar tipo de chave")
    public void clicoNaOpcaoSelecionarTipoDeChave() {
        transferPixKeyScreen.clickKeyEditText();
    }

    @E("selecionar o tipo {string}")
    public void selecionarOTipo(String tipoChave) {
        if (Objects.equals(tipoChave, typeCPF)) {
            transferPixKeyScreen.clickOnCpfKey();
        } else if (Objects.equals(tipoChave, typeEvp)) {
            transferPixKeyScreen.clickOnEvpKey();
        } else if (Objects.equals(tipoChave, typePhone)) {
            transferPixKeyScreen.clickOnPhoneKey();
        } else if (Objects.equals(tipoChave, typeEmail)) {
            transferPixKeyScreen.clickOnEmailKey();
        }
    }

    @E("Preencho o campo com a chave {string}")
    public void preenchoOCampoComChave(String inputChave) {
        transferPixKeyScreen.insertKeyPix(inputChave);
    }

    @E("clico no botao transferir para esta chave")
    public void clicoNoBotaoTransferirParaEstaChave() {
        transferPixKeyScreen.clickButtonKey();
    }

    @E("Preencho o campo com o valor {string}")
    public void preenchoOCampoComValor(String valor) {
        transferPixKeyScreen.insertValue(valor);
    }

    @E("Preencho o campo com a descricao {string}")
    public void preenchoOCampoComDescricao(String descricao) {
        transferPixKeyScreen.insertDescript(descricao);

        if (transferPixKeyScreen.platformNameIsIos()) {
            transferPixKeyScreen.clickManualConfirmationLabel();
        }
    }

    @Quando("eu confirmar a transferencia")
    public void clicoNoBotaoConfirmar() {
        transferPixKeyScreen.clickButtonConfirm();
    }

    @Quando("eu confirmar a transferencia por chave pix")
    public void clicoNoBotaoConfirmarTransferencia() {
        transferPixKeyScreen.clickButtonConfirmPixKeyTransaction();
    }

    @E("clico no icone hoje")
    public void clicoNoIconeHoje() {
        transferPixKeyScreen.clickOnIconDate();
    }

    @E("clico no botao Ver Comprovante")
    public void clicoNoBotaoVerComprovante() {
        transferPixKeyScreen.clickOnButtonSeeReceipt();
    }

    @E("clico no botao continuar")
    public void clicoNoBotaoContinuar() {
        transferPixKeyScreen.clickOnButtonContinue();
    }

    @E("clico no botao continuar transacao pix por chave")
    public void clicoNoBotaoContinuarTransacaoPixPorChave() {
        transferPixKeyScreen.clickOnButtonContinuePixKeyTransaction();
    }

    @Entao("devo validar titulo {string}")
    public void devoValidartitulo(String titulo) throws InterruptedException {
        if (transferPixKeyScreen.platformNameIsAndroid()) {
            Assert.assertEquals(titulo, transferPixKeyScreen.getTittle());
        } else {
            if (titulo.contains("Confirme")) {
                transferPixKeyScreen.getTittle();
            } else if (titulo.contains("Para qual chave")) {
                transferPixKeyScreen.getWhichKeyTittle();
            } else {
                transferPixKeyScreen.getDoneTittle().isDisplayed();
            }
        }
    }

    @E("valido as informacoes no comprovante de transferencia pix")
    public void validarComprovantePix() {
        Assert.assertEquals(pixInput, receiptScreen.validateReceiptInfo(pixValue));
        Assert.assertEquals(descValue, receiptScreen.validateReceiptInfo(description));
        Assert.assertEquals(typeNome, receiptScreen.validateReceiptInfo(receiver));
        Assert.assertEquals(bankName, receiptScreen.validateReceiptInfo(receiverBank));
    }

    @E("valido as informacoes no comprovante de transferencia pix por chave")
    public void validarComprovantePixPorChave() {
        Assert.assertEquals(pixInput, receiptScreen.validateReceiptInfo(pixValue));
        Assert.assertEquals(typeNome, receiptScreen.validateReceiptInfo(receiver));
        Assert.assertEquals(bankName, receiptScreen.validateReceiptInfo(receiverBank));
    }
}
