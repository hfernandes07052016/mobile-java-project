package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.TrustContactsScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class TrustContactsSteps {

    private final TrustContactsScreen trustContactsScreen;

    public TrustContactsSteps() {
        trustContactsScreen = new TrustContactsScreen();
    }

    @E("o cliente seleciona a opcao Adicionar")
    public void euAcessarMeusLimites() {
        trustContactsScreen.clickAddContact();
    }

    @E("o cliente escolhe a opcao Chave Pix")
    public void selectPixKey() {
        trustContactsScreen.clickPixKey();
    }

    @E("o cliente escolhe a opcao Dados Bancarios")
    public void selectBankData() {
        trustContactsScreen.clickBankData();
    }

    @E("o botao continuar cadastro de confianca habilitado")
    public void botaoContinuarCadastroHabilitado() {
        trustContactsScreen.verifyContinueTrustContactBtn();
    }

    @E("o botao continuar cadastro de confianca foi acionado")
    public void continuarCadastroConfianca() {
        trustContactsScreen.continueAddContact();
    }

    @Quando("o cliente cadastrar a chave")
    public void clickBtnContinue() {
        trustContactsScreen.waitConfirmPage();
        trustContactsScreen.clickBtnRegister();
    }

    @Quando("o cliente cadastrar a chave sem registrar")
    public void clickBtnContinueWithoutRegister() {
        trustContactsScreen.clickBtnContinue();
    }

    @Entao("o app deve cadastrar o grupo de contas de confianca com sucesso")
    public void validateData() {
        trustContactsScreen.waitOkBtn();
        Assert.assertEquals(trustContactsScreen.validateSucessfullTittle(), "Contato cadastrado");
        trustContactsScreen.waitUntilElementIsVisible(trustContactsScreen.getSucessfullElement());
        Assert.assertEquals(trustContactsScreen.validateSucessfullMessage(), "O contato será liberado para operações com limites superiores entre 24 e 48 horas.");
    }

    @E("o cliente seleciona a opcao Contatos de Confianca")
    public void oClienteSelecionaOpcaoContatosConfianca() {
        trustContactsScreen.clickOnTrustContact();
    }

    @E("devo ser direcionado para a lista de contatos")
    public void devoSerDirecionadoParaAListaDeContatos() {
        Assert.assertEquals("Contatos de confiança",
                trustContactsScreen.validadeHeadingTitle());
        Assert.assertEquals("Cadastre contatos que você confia para determinar limites maiores para suas transferências por Pix.",
                trustContactsScreen.validadeTextFavoritesTitle());
    }

    @E("devo selecionar um contato cadastrado")
    public void devoSelecionarUmContatoCadastrado() {
        trustContactsScreen.clickOneRegisteredAccount();
    }
}
