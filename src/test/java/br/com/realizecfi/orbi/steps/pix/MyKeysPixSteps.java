package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.MenuPixScreen;
import br.com.realizecfi.orbi.screens.pix.MyKeysScreen;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class MyKeysPixSteps {

    private final MenuPixScreen menuPixScreen;
    private final MyKeysScreen myKeysScreen;

    public MyKeysPixSteps() {
        menuPixScreen = new MenuPixScreen();
        myKeysScreen = new MyKeysScreen();
    }

    @Dado("que possua uma chave do tipo {string} cadastrada")
    public void quePossuaUmaChaveDoTipoCadastrada(String tipoChave) {
    }

    @Dado("acessar a tela principal do PIX")
    public void acessarATelaPrincipalDoPIX() {
        menuPixScreen.clickNasAcoesDoModal();
        menuPixScreen.clickBtnOkEntendido();
    }

    @Quando("acessar a opcao minhas chaves")
    public void acessarAOpcaoMinhasChaves() {
        menuPixScreen.clickOnMenuMinhasChaves();
    }

    @Entao("nenhuma chave e exibida")
    public void nenhumaChaveEExibida() {
        Assert.assertEquals("Você ainda não possui chaves cadastradas. Que tal cadastrar uma agora?",
                myKeysScreen.validateMgsNotHaveKey());
    }

    @Entao("a chave {string} e exibida")
    public void aChaveEExibida(String tipoChave) {
        Assert.assertEquals(tipoChave, myKeysScreen.validateListKey(tipoChave));
    }
}
