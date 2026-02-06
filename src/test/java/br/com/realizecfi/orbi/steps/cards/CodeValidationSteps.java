package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.cards.CodeValidationScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.util.Arrays;
import java.util.List;

public class CodeValidationSteps {

    private CodeValidationScreen codeValidationScreen;

    public CodeValidationSteps() {
        codeValidationScreen = new CodeValidationScreen();
    }

    @Entao("estou na tela de informar o codigo de validacao")
    public void estouNaTelaDeInformarOCodigoDeValidacao() {
        Assert.assertTrue(codeValidationScreen.txtResendCountdownIsDisplayed());
        Assert.assertTrue(codeValidationScreen.txtInsertCodeTitleIsDisplayed());
        Assert.assertTrue(codeValidationScreen.txtMaskedPhoneIsDisplayed());
        Assert.assertTrue(codeValidationScreen.txtInsertCodeTitleIsDisplayed());
        Assert.assertTrue(codeValidationScreen.btnResendIsDisplayed());
        Assert.assertTrue(codeValidationScreen.txtFieldPasswordIsDisplayed());
    }

    @Quando("informo um codigo")
    @Quando("informo um codigo de token recebido via sms")
    public void informoUmCodigo() {
        List<String> listSequenceCode = Arrays.asList(String.valueOf(MathUtil.ONE),
            String.valueOf(MathUtil.TWO), String.valueOf(MathUtil.THREE), String.valueOf(MathUtil.FOUR),
            String.valueOf(MathUtil.FIVE), String.valueOf(MathUtil.SIX));
        codeValidationScreen.inputCodeAsList(listSequenceCode);
    }

    @E("valido que o titulo da tela de validacao esta correto")
    public void validoQueOTituloDaTelaDeValidacaoEstaCorreto() {
        Assert.assertEquals("Insira o código enviado para seu celular", codeValidationScreen.getTxtInsertCodeTitle());
    }

    @E("valido que o numero de telefone esta mascarado")
    public void validoQueONumeroDeTelefoneEstaMascarado() {
        Assert.assertTrue(codeValidationScreen.getTxtMaskedPhone().length() == 13);
        Assert.assertTrue(codeValidationScreen.getTxtMaskedPhone().contains("** *****"));
    }

    @E("valido que o botao de enviar um novo codigo esta correto")
    public void validoQueOBotaoDeEnviarUmNovoCodigoEstaCorreto() {
        Assert.assertEquals("Enviar novo código", codeValidationScreen.getTxtBtnResend());
    }
}
