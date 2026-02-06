package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.base.datasource.pix.EntriesManagerService;
import br.com.realizecfi.orbi.screens.pix.*;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.util.Random;

public class QRCodePaymentSteps {

    private Random rand = new Random();

    private final InputEmvCodeScreen inputEmvCodeScreen;

    private final EntriesManagerService entriesManagerService;

    private final QrCodeConfirmationScreen qrCodeConfirmationScreen;

    private final String invalidEMV = "312312dsa";

    private String validEMV = "";

    private final String accountId = "b4a958b6-5c81-404b-aee4-1a93f6252c78";

    private final String description = "Teste";

    private final String keyType = "CPF";

    private final String keyValue = "54948977020";

    private final String qrCodeType = "STATIC";

    private final String value = "123.45";

    private final int randomValue = rand.nextInt(99) + 66;

    public QRCodePaymentSteps() {
        inputEmvCodeScreen = new InputEmvCodeScreen();
        entriesManagerService = new EntriesManagerService();
        qrCodeConfirmationScreen = new QrCodeConfirmationScreen();
    }

    @E("digito o codigo do QR code com um valor invalido")
    public void digitoCodigoEmvInvalido() {
        inputEmvCodeScreen.fillWithInvalidEmv(invalidEMV);
    }

    @E("digito o codigo do QR code com um valor valido")
    public void digitoCodigoEmvValido() {
        validEMV = entriesManagerService.generateStaticQrCodeEmv(accountId, description, keyType,
                keyValue, qrCodeType, Integer.toString(randomValue)).path("emv");
        inputEmvCodeScreen.fillWithValidEmv(validEMV);
    }

    @Quando("clico no botao \"Continuar\" para pagar o QRCode")
    public void clicoNoContinuarPagamentoQR() {
        inputEmvCodeScreen.continueQrPayment();
    }

    @Entao("a mensagem de codigo invalido e exibida")
    public void verificarMsgInvalida() {
        Assert.assertEquals(inputEmvCodeScreen.getTittle(), "Código inválido");

        if (inputEmvCodeScreen.platformNameIsAndroid()) {
            Assert.assertEquals(inputEmvCodeScreen.getFullText(), "Desculpe, mas não conseguimos validar o código informado."
                    + " Você pode conferir o código ou enviar um novo, tudo bem?");
        } else {
            Assert.assertTrue(inputEmvCodeScreen.getFullText().contains("não conseguimos validar o código"));
        }
    }

    @Entao("a mensagem de codigo valida e exibida")
    public void verificarMsgValida() {
        Assert.assertEquals(qrCodeConfirmationScreen.getConfirmationTittle(), "Confirme os dados do seu pagamento");
    }

    @Quando("eu confirmo o pagamento QRCode")
    public void confirmarPagamentoQr() {
        qrCodeConfirmationScreen.confirmQrPayment();
    }

    @Entao("devo validar titulo o sucesso do pagamento")
    public void validarPagamentoQr() {
        Assert.assertEquals(qrCodeConfirmationScreen.getPaymentConfirmation(), "Prontinho! Seu pagamento foi enviado");
    }
}
