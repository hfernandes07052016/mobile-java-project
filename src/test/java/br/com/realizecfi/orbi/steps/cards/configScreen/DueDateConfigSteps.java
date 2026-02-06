package br.com.realizecfi.orbi.steps.cards.configScreen;

import br.com.realizecfi.orbi.screens.cards.configScreen.DueDateConfigScreen;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class DueDateConfigSteps {

    private final DueDateConfigScreen dueDateConfigScreen;

    public DueDateConfigSteps() {
        dueDateConfigScreen = new DueDateConfigScreen();
    }

    @Entao("valido que estou na tela de configuracao para alterar a data de vencimento da fatura")
    public void validoQueEstouNaTelaDeConfiguracaoParaAlterarADataDeVencimentoDaFatura() {
        Assert.assertTrue(dueDateConfigScreen.isCardImgViewDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isLabelCardTitleDisplayed());
        Assert.assertEquals("Meu Cartão", dueDateConfigScreen.getLabelCardTitleText());
        Assert.assertTrue(dueDateConfigScreen.isLabelCardNumberDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isLabelCurrentDueDateDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isLabelTitleNoteViewDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isSelectBoxDueDateDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isBtnChangeDueDateDisplayed());
        Assert.assertEquals("A alteração do vencimento pode ser realizado a cada 180 dias após a "
                + "última alteração.", dueDateConfigScreen.getLabelTitleNoteViewText());
    }

    @Quando("clico para selecionar a nova data de vencimento")
    public void clicoParaSelecionarANovaDataDeVencimento() {
        dueDateConfigScreen.clickToOpenDueDate();
    }

    @Quando("seleciono o dia {string}")
    public void selecionoODia(String dueDay) {
        dueDateConfigScreen.selectDueDay(dueDay);
    }

    @Quando("clico no botao Alterar Vencimento para alterar data de vencimento")
    public void clicoEmAlterarDataDeVencimento() {
        dueDateConfigScreen.clickToChangeDueDate();
    }

    @Entao("valido que o dia {string} foi selecionado com sucesso")
    public void validoQueODiaFoiSelecionadoComSucesso(String dueDateDay) {
        Assert.assertEquals(dueDateDay, dueDateConfigScreen.getSelectedDueDate());
    }

    @Quando("confirmo a alteracao da data de vencimento da fatura")
    public void confirmoAAlteracaoDaDataDeVencimentoDaFatura() {
        Assert.assertTrue(dueDateConfigScreen.isModalConfirmChangeDueDateDisplayed());
        dueDateConfigScreen.clickToConfirmChangeDueDate();
    }

    @Entao("valido que a tela de sucesso na alteracao da data de vencimento foi carregada com sucesso")
    public void validoQueATelaDeSucessoNaAlteracaoDaDataDeVencimentoFoiCarregadaComSucesso() {
        Assert.assertTrue(dueDateConfigScreen.isTitleDueDateChangedSuccessViewDisplayed());
        Assert.assertTrue(dueDateConfigScreen.isImageViewDueDateChangedSuccessDisplayed());
        Assert.assertEquals("Data alterada com sucesso!",
                dueDateConfigScreen.geTtitleDueDateChangedSuccessViewText());
        Assert.assertTrue(dueDateConfigScreen.isLabelContentDueDateChangedSuccessDisplayed());
        Assert.assertEquals("A partir da próxima fatura, a data de vencimento passa a ser sempre no dia 10, "
                + "ok? Você poderá alterar novamente após 180 dias.",
                dueDateConfigScreen.getLabelContentDueDateChangedSuccessText());
    }

    @Quando("clico em OK, entendi na tela de sucesso da alteracao da data de vencimento")
    public void clicoEmOKEntendiNaTelaDeSucessoDaAlteracaoDaDataDeVencimento() {
        dueDateConfigScreen.clickOkDueDateChangedSuccess();
    }
}
