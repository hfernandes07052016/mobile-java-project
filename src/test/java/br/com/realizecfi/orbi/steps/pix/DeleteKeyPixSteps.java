package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.DeleteKeyPixScreen;
import br.com.realizecfi.orbi.screens.pix.MyKeysScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class DeleteKeyPixSteps {

    private final DeleteKeyPixScreen deleteKeyPixScreen;
    private final MyKeysScreen myKeysScreen;

    public DeleteKeyPixSteps() {
        deleteKeyPixScreen = new DeleteKeyPixScreen();
        myKeysScreen = new MyKeysScreen();
    }

    @E("devo visualizar a chave a ser excluida")
    @E("devo visualizar a proxima chave a ser excluida")
    public void devoVisualizarAChaveASerExcluida() {
        deleteKeyPixScreen.selectKey();
        deleteKeyPixScreen.clickButtonDeleteKeyPix();
    }

    @Quando("clico no botao Excluir Chave")
    public void clicoNoBotaoExcluirChave() {
        deleteKeyPixScreen.clickButtonDeleteKeyPix();
    }

    @E("excluir a chave")
    public void devoExcluirAChave() {
        deleteKeyPixScreen.clickButtonConfirmDeleteKeyPix();
    }

    @Entao("verifica mensagem Chave excluida com sucesso")
    public void verificaMensagemChaveExcluidaComSucesso() {
        if (myKeysScreen.platformNameIsAndroid()) {
            Assert.assertEquals("Você ainda não possui chaves cadastradas. Que tal cadastrar uma agora?",
                    myKeysScreen.validateMgsNotHaveKey());
        } else {
            Assert.assertTrue(myKeysScreen.validateMgsNotHaveKey().contains("Você ainda não possui chaves cadastradas"));
        }
    }

    @Entao("visualizo a mensagem sobre chaves nao cadastradas {string}")
    public void visualizoAMensagemSobreChavesNaoCadastradas(String msg) {
        Assert.assertEquals(msg,
                myKeysScreen.validateMgsNotHaveKey());
    }
}
