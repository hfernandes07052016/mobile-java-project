package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.TrustAccountsLimitsScreen;
import br.com.realizecfi.orbi.screens.pix.TrustContactsScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class TrustAccountsLimitsSteps {

    private final TrustContactsScreen trustContactsScreen;
    private final TrustAccountsLimitsScreen trustAccountsLimitsScreen;
    private final String reduceDailyLimit = "90,00";
    private final String reduceDailyLimitIos = "R$ 90,00";
    private final String increaseDailyLimit = "51.000,00";
    private final String changeDailyLimit = "5.000.000.000.000.000.000.000,00";
    private final String textErrorModalAndroid = "Não conseguimos processar seu pedido de alteração de limite no momento. "
            + "Acreditamos ser uma instabilidade momentânea e você pode tentar um pouco mais tarde, tudo bem?";
    private final String titleErrorModal = "Desculpe, ocorreu um erro!";

    public TrustAccountsLimitsSteps() {
        trustAccountsLimitsScreen = new TrustAccountsLimitsScreen();
        trustContactsScreen = new TrustContactsScreen();
    }

    @Quando("devo acessar limites de confianca")
    public void devoAcessarLimitesDeConfianca() {
        trustAccountsLimitsScreen.clickIconEdit();
    }

    @E("devo ver a funcionalidade limites de confianca")
    public void devoVerAFuncionalidadeLimitesDeConfianca() {
        Assert.assertEquals("Limites de confiança",
                trustAccountsLimitsScreen.validateTitleTrustLimits());
        Assert.assertEquals("Aqui você consegue customizar os limites de operações por Pix para a conta (abaixo) deste contato de confiança.",
                trustAccountsLimitsScreen.validateTextTrustLimits());
        Assert.assertEquals("Limite diário",
                trustAccountsLimitsScreen.validateLabelDailyLimit());
    }

    @Quando("eu diminuir o limite diario")
    public void euDiminuirOLimiteDiario() {
        if (trustAccountsLimitsScreen.platformNameIsAndroid()) {
            trustAccountsLimitsScreen.editValueDailyLimit(reduceDailyLimit);
        } else {
            trustAccountsLimitsScreen.editValueDailyLimitIos(reduceDailyLimitIos);
        }

        trustAccountsLimitsScreen.clickLimitButton();
    }

    @Entao("devo ver o limite diario atualizado")
    public void devoVerOLimiteDiarioAtualizado() {
        if (trustAccountsLimitsScreen.platformNameIsAndroid()) {
            trustContactsScreen.clickOneRegisteredAccount();
            trustAccountsLimitsScreen.clickIconEdit();
            Assert.assertEquals(reduceDailyLimit,
                    trustAccountsLimitsScreen.valueUpdateDailyLimit());
        } else {
            trustContactsScreen.clickOneRegisteredAccount();
            trustAccountsLimitsScreen.clickIconEdit();
            Assert.assertEquals(reduceDailyLimitIos,
                    trustAccountsLimitsScreen.valueUpdateDailyLimit());
        }
    }

    @Quando("eu aumentar o limite diario")
    public void euAumentarOLimiteDiario() {
        if (trustAccountsLimitsScreen.platformNameIsAndroid()) {
            trustAccountsLimitsScreen.editValueDailyLimit(increaseDailyLimit);
        } else {
            trustAccountsLimitsScreen.editValueDailyLimitIos(increaseDailyLimit);
        }

        trustAccountsLimitsScreen.clickLimitButton();
    }

    @Entao("devo validar o aumento de limite diario solicitado")
    public void devoValidarOAumentoDeLimiteDiarioSolicitado() {
        Assert.assertEquals("Aumento de limite solicitado",
                trustAccountsLimitsScreen.validateTitleModal());
        Assert.assertEquals("O novo limite estará disponível em até 2 dias, tudo bem?",
                trustAccountsLimitsScreen.validateTextModal());
        trustAccountsLimitsScreen.clickTheButtonOkUnderstood();
    }

    @Entao("devo receber pedido de alteracao de limite")
    public void devoReceberPedidoDeAlteracaoDeLimite() {
        Assert.assertEquals("Existe uma solicitação de aumento de limite em análise com prazo de resposta em até 48 horas.",
                trustAccountsLimitsScreen.validateNoteView());
    }

    @Quando("eu alterar o limite diario")
    public void euAlterarOLimiteDiario() {
        if (trustAccountsLimitsScreen.platformNameIsAndroid()) {
            trustAccountsLimitsScreen.editValueDailyLimit(changeDailyLimit);
        } else {
            trustAccountsLimitsScreen.editValueDailyLimitIos(changeDailyLimit);
        }

        trustAccountsLimitsScreen.clickLimitButton();
    }

    @Entao("nao foi possivel alterar limite de confianca")
    public void naoFoiPossivelAlterarLimiteDeConfianca() {
        if (trustAccountsLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(titleErrorModal,
                    trustAccountsLimitsScreen.validateTitleErrorModal());
            Assert.assertEquals(textErrorModalAndroid,
                trustAccountsLimitsScreen.validateTextErrorModal());
        } else {
            Assert.assertEquals(titleErrorModal,
                trustAccountsLimitsScreen.validateTitleErrorModal());
            Assert.assertEquals(textErrorModalAndroid,
                trustAccountsLimitsScreen.validateTextErrorModal());
        }

        trustAccountsLimitsScreen.clickTheButtonOkUnderstood();
    }
}
