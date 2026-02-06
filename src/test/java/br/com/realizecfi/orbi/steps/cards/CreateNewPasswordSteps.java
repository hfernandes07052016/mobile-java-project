package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.person.PersonService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.cards.CreateNewPasswordScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.apache.commons.collections.ListUtils;
import org.junit.Assert;
import java.util.Arrays;
import java.util.List;

public class CreateNewPasswordSteps {

    CreateNewPasswordScreen createNewPasswordScreen;
    PersonService personService;
    PropertiesUtil propertiesUtil;

    public CreateNewPasswordSteps() {
        createNewPasswordScreen = new CreateNewPasswordScreen();
        personService = new PersonService();
        propertiesUtil = new PropertiesUtil();
    }

    @Entao("valido que a tela para cadastrar nova senha foi carregada com sucesso")
    public void validoQueATelaParaCadastrarNovaSenhaFoiCarregadaComSucesso() {
        if (System.getProperty("platformName").equals("Android")) {
            createNewPasswordScreen.clickOnTakePicture();
        }

        Assert.assertTrue(createNewPasswordScreen.isScreenTitleDisplayed());
        Assert.assertTrue(createNewPasswordScreen.isBtnChangePasswordDisplayed());
        Assert.assertTrue(createNewPasswordScreen.isToolTipSafetyPasswordDisplayed());
    }

    @Quando("informo uma senha valida para cadastrar")
    @E("confirmo a senha valida para cadastrar")
    public void informoUmaSenhaValidaParaCadastrar() {
        List<String> listValidPassword = Arrays.asList(String.valueOf(MathUtil.ZERO), String.valueOf(MathUtil.ZERO),
                String.valueOf(MathUtil.ZERO), String.valueOf(MathUtil.ONE));
        createNewPasswordScreen.inputPasswordAsList(listValidPassword);
    }

    @Quando("informo uma sequencia numerica para cadastrar como nova senha")
    public void informoUmaSequenciaNumericaParaCadastrarComoNovaSenha() {
        List<String> listSequenceNumericPassword = Arrays.asList(String.valueOf(MathUtil.ONE),
                String.valueOf(MathUtil.TWO), String.valueOf(MathUtil.THREE), String.valueOf(MathUtil.FOUR));
        createNewPasswordScreen.inputPasswordAsList(listSequenceNumericPassword);
    }

    @Quando("informo uma sequencia de digitos iguais para cadastrar como nova senha")
    public void informoUmaSequenciaDeDigitosIguaisParaCadastrarComoNovaSenha() {
        List<String> listSequencePassword = Arrays.asList(String.valueOf(MathUtil.ONE), String.valueOf(MathUtil.ONE),
                String.valueOf(MathUtil.ONE), String.valueOf(MathUtil.ONE));
        createNewPasswordScreen.inputPasswordAsList(listSequencePassword);
    }

    @Quando("informo o {string} do usuario para cadastrar como nova senha")
    public void informoODoUsuarioParaCadastrarComoNovaSenha(String listOrder) throws Exception {
        // Retorna os dados da Pessoa
        AppiumDriverManager.shared().setResponse(personService.getPersonByCpf(
                propertiesUtil.getPropertyByName("user_with_orbi_bank_card")));
        // Grava na String a data de nascimento: yyy-MM-dd
        String dataNascimento = personService.getPersonBirthDate();
        // Cria uma lista da String 'yyy-MM-dd' Resultado: [yyyy,MM,dd]
        List<String> listaDataNascimento = personService.getResponseFieldAsList(dataNascimento);
        // Cria uma lista somente com o ano de nascimento Resultado: [1973]
        List<String> listAnoNascimento = createNewPasswordScreen.getBirthYearAsList("year", listaDataNascimento);
        // Cria uma lista baseado no ano de 4 posições p/ ser feito o sendText no elemento Resultado: [1, 9, 7, 3]
        List<String> listAno = createNewPasswordScreen.getBirthDateAsList(listAnoNascimento);
        // Cria uma lista somente com o mes de nascimento Resultado: [04]
        List<String> listMesNascimento = createNewPasswordScreen.getBirthYearAsList("month", listaDataNascimento);
        // Cria uma lista baseado no mes de 2 posições p/ ser feito o sendText no elemento Resultado: [0,4]
        List<String> listMes = createNewPasswordScreen.getBirthDateAsList(listMesNascimento);
        // Cria uma lista somente com o dia de nascimento Resultado: [11]
        List<String> listDiaNascimento = createNewPasswordScreen.getBirthYearAsList("day", listaDataNascimento);
        // Cria uma lista baseado no mes de 2 posições p/ ser feito o sendText no elemento Resultado: [1,1]
        List<String> listDia = createNewPasswordScreen.getBirthDateAsList(listDiaNascimento);

        if ("ano de nascimento".equals(listOrder)) {
            createNewPasswordScreen.inputPasswordAsList(listAno);
        } else if ("ano e mes de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listAno.subList(2, MathUtil.FOUR), listMes);
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else if ("mes e ano de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listMes, listAno.subList(2, MathUtil.FOUR));
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else if ("dia e ano de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listDia, listAno.subList(2, MathUtil.FOUR));
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else if ("ano e dia de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listAno.subList(2, MathUtil.FOUR), listDia);
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else if ("dia e mes de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listDia, listMes);
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else if ("mes e dia de nascimento".equals(listOrder)) {
            List<String> newList = ListUtils.union(listMes, listDia);
            createNewPasswordScreen.inputPasswordAsList(newList);
        } else {
            throw new Exception("Informar opcao correta");
        }
    }

    @Quando("apago a senha inserida")
    public void apagoASenhaInserida() {
        createNewPasswordScreen.clearPasswordInput();
    }

    @Quando("clico em Continuar para cadastrar a nova senha")
    public void clicoEmContinuarParaCadastrarANovaSenha() {
        createNewPasswordScreen.clickChangePasswwordBtn();
    }

    @Entao("valido que o popup de senha cadastrada com sucesso foi carregado com sucesso")
    public void validoQueOPopupDeSenhaCadastradaComSucessoFoiCarregadoComSucesso() {
        Assert.assertTrue(createNewPasswordScreen.isImageModalPasswordChangedDisplayed());
        Assert.assertTrue(createNewPasswordScreen.isModalTitlePasswordChangedDisplayed());
        Assert.assertEquals("Senha trocada com sucesso!",
                createNewPasswordScreen.getModalTitlePasswordChangedText());
        Assert.assertTrue(createNewPasswordScreen.isModalTextPasswordChangedDisplayed());
        Assert.assertEquals("Você já pode utilizar a senha nova em compras e em outras "
                + "funcionalidades do app Orbi Bank.", createNewPasswordScreen.getModalTextPasswordChangedText());
    }

    @Entao("valido que a senha cadastrada e invalida")
    public void validoQueASenhaCadastradaEInvalida() {
        Assert.assertTrue(createNewPasswordScreen.isInvalidPasswordMessageDisplayed());
        Assert.assertEquals("Você digitou uma senha inválida, tente outra combinação",
                createNewPasswordScreen.getInvalidPasswordText().replace("\n", " "));
    }
}
