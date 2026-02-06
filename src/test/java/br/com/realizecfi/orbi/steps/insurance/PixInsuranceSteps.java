package br.com.realizecfi.orbi.steps.insurance;

import br.com.realizecfi.orbi.screens.insurance.PixInsuranceScreen;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class PixInsuranceSteps {

    static final String ASSISTANCE_ONE = "Assistência Cyber";
    static final String ASSISTANCE_TWO = "Assistência Vítima ao Crime";
    static final String ASSISTANCE_THREE = "Assistência Funeral";
    static final String BASIC_PLAN = "Plano Básico";
    static final String COMPLETE_PLAN = "Plano Completo";
    static final String PREMIUM_PLAN = "Plano Premium";

    static final String MENSAGEM_EXCECAO = "Não foi encontrado o valor desejado";

    private final PixInsuranceScreen pixInsuranceScreen;

    public PixInsuranceSteps() {
        pixInsuranceScreen = new PixInsuranceScreen();
    }

    @Dado("que estou na tela do Seguro Pix")
    @Entao("estou na tela do Seguro Pix")
    public void estouNaTelaDeSeguroPix() {
        Assert.assertTrue(pixInsuranceScreen.txtTitleIsDisplayed());
    }

    @Quando("clico no botao sair")
    public void clicoNoBotaoSair() {
        pixInsuranceScreen.clickBtnExit();
    }

    @Entao("clico no botao contratar e sou redirecionado para o site do parceiro")
    public void clicoNoBotaoContratar() {
        pixInsuranceScreen.clickBtnContract();
    }

    @E("valido o titulo dos cards do Seguro pix")
    public void validoTituloCards() {
        Assert.assertEquals("Planos Seguro Pix", pixInsuranceScreen.getTxtLabelPixInsurancePlans());
    }

    @Entao("clico no botao sair do bottom sheet")
    public void clicoNoBotaoSairDoBottomSheet() {
        pixInsuranceScreen.clickBtnCloseBottomSheet(0);
    }

    @Quando("clico em ver coberturas do card {string}")
    public void clicoNoBotaoDoPlano(String plan) {
        switch (plan) {
            case BASIC_PLAN:
                Assert.assertEquals(BASIC_PLAN, pixInsuranceScreen.getTextBasicPlanLabel());
                pixInsuranceScreen.clickBtnCovarages(BASIC_PLAN);
                break;
            case COMPLETE_PLAN:
                pixInsuranceScreen.swipeToCompletCard();
                Assert.assertEquals(COMPLETE_PLAN, pixInsuranceScreen.getTextCompletPlanLabel());
                pixInsuranceScreen.clickBtnCovarages(COMPLETE_PLAN);
                break;
            case PREMIUM_PLAN:
                pixInsuranceScreen.swipeToPremiumCard();
                Assert.assertEquals(PREMIUM_PLAN, pixInsuranceScreen.getTextPremiumPlanLabel());
                pixInsuranceScreen.clickBtnCovarages(PREMIUM_PLAN);
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    @Entao("valido que estou no Bottom Sheet do {string}")
    public void validoQueEstouNoBottomSheet(String plano) {
        switch (plano) {
            case BASIC_PLAN:
                Assert.assertEquals("Coberturas Plano Básico", pixInsuranceScreen.getTxtTitleBottomSheetPlan(0));
                break;
            case COMPLETE_PLAN:
                Assert.assertEquals("Coberturas Plano Completo", pixInsuranceScreen.getTxtTitleBottomSheetPlan(0));
                break;
            case PREMIUM_PLAN:
                Assert.assertEquals("Coberturas Plano Premium", pixInsuranceScreen.getTxtTitleBottomSheetPlan(0));
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    @Quando("clico na assistencia {string} no card do {string}")
    public void clicoEmVerAssistenciasDoCard(String assistencia, String plan) {
        switch (plan) {
            case BASIC_PLAN:
                Assert.assertEquals(BASIC_PLAN, pixInsuranceScreen.getTextBasicPlanLabel());
                clicoNaAssistenciaDaLista(assistencia, plan);
                break;
            case COMPLETE_PLAN:
                pixInsuranceScreen.swipeToCompletCard();
                Assert.assertEquals(COMPLETE_PLAN, pixInsuranceScreen.getTextCompletPlanLabel());
                clicoNaAssistenciaDaLista(assistencia, plan);
                break;
            case PREMIUM_PLAN:
                pixInsuranceScreen.swipeToPremiumCard();
                Assert.assertEquals(PREMIUM_PLAN, pixInsuranceScreen.getTextPremiumPlanLabel());
                clicoNaAssistenciaDaLista(assistencia, plan);
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    public void clicoNaAssistenciaDaLista(String assistencia, String plan) {
        switch (assistencia) {
            case ASSISTANCE_ONE:
                pixInsuranceScreen.clickBtnCyberAssistance(plan);
                break;
            case ASSISTANCE_TWO:
                pixInsuranceScreen.clickBtnCrimeVictimAssistance(plan);
                break;
            case ASSISTANCE_THREE:
                pixInsuranceScreen.clickBtnFuneralAssistance(plan);
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }

    @Quando("sou direcionado para o bottom sheet da assistencia e valido o titulo {string}")
    public void souDirecionadoParaBottomSheetDaAssistenciaEValidoOtitulo(String assistencia) {
        switch (assistencia) {
            case ASSISTANCE_ONE:
                Assert.assertEquals(ASSISTANCE_ONE, pixInsuranceScreen.getTextTitleAssistense(0));
                break;
            case ASSISTANCE_TWO:
                Assert.assertEquals(ASSISTANCE_TWO, pixInsuranceScreen.getTextTitleAssistense(0));
                break;
            case ASSISTANCE_THREE:
                Assert.assertEquals(ASSISTANCE_THREE, pixInsuranceScreen.getTextTitleAssistense(0));
                break;
            default:
                throw new RuntimeException(MENSAGEM_EXCECAO);
        }
    }
}
