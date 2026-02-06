package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.MenuPixScreen;
import br.com.realizecfi.orbi.screens.pix.ReportOneProblemScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class ReportOneProblemSteps {

    private final MenuPixScreen menuPixScreen;
    private final ReportOneProblemScreen reportOneProblemScreen;
    private final int indexSac = 0;
    private final int indexOuvidoria = 1;
    private final int indexBCB = 2;
    private final String labelSac = "SAC";
    private final String descriptionSac = "24 horas, todos os dias.";
    private final String labelOuvidoria = "Ouvidoria";
    private final String descriptionOuvidoria = "Em dias úteis, das 10h às 16h.";
    private final String labelBCB = "Banco Central do Brasil";
    private final String descriptionBCB = "Para problemas relacionados a transações envolvendo o Pix (*).";

    public ReportOneProblemSteps() {
        menuPixScreen = new MenuPixScreen();
        reportOneProblemScreen = new ReportOneProblemScreen();
    }

    @E("acessar a funcao reportar um problema")
    public void acessarAFuncaoReportarUmProblema() {
        menuPixScreen.clickReportProblem();
    }

    @E("devo ser direcionado para a funcionalidade reportar um problema")
    public void devoSerDirecionadoParaAFuncionalidadeReportarUmProblema() {
        Assert.assertEquals("Reportar um problema",
                reportOneProblemScreen.validateTitleReportProblem());
    }

    @E("devo ver dados de sac")
    public void devoVerDadosDeSAC() {
        if (reportOneProblemScreen.platformNameIsAndroid()) {
            Assert.assertEquals(labelSac,
                    reportOneProblemScreen.validateTitleAndroid(indexSac));
            Assert.assertEquals("0800 600 6601",
                    reportOneProblemScreen.validateHelperAndroid(indexSac));
            Assert.assertEquals(descriptionSac,
                    reportOneProblemScreen.validateDescriptionAndroid(indexSac));
        } else {
            Assert.assertEquals(labelSac,
                    reportOneProblemScreen.validateTitleSacIos());
            Assert.assertEquals("0800 600 6601\n"
                            + descriptionSac,
                    reportOneProblemScreen.validateDescriptionsSacIos());
        }
    }

    @E("devo validar o funcionamento de contatar o sac")
    public void devoValidarOFuncionamentoDeContatarOSac() {
        reportOneProblemScreen.clickVerticalMenuSac();
    }

    @E("devo ver dados de Ouvidoria")
    public void devoVerDadosDeOuvidoria() {
        if (reportOneProblemScreen.platformNameIsAndroid()) {
            Assert.assertEquals(labelOuvidoria,
                    reportOneProblemScreen.validateTitleAndroid(indexOuvidoria));
            Assert.assertEquals("0800 727 0127",
                    reportOneProblemScreen.validateHelperAndroid(indexOuvidoria));
            Assert.assertEquals(descriptionOuvidoria,
                    reportOneProblemScreen.validateDescriptionAndroid(indexOuvidoria));
        } else {
            Assert.assertEquals(labelOuvidoria,
                    reportOneProblemScreen.validateTitleOmbudsmanIos());
            Assert.assertEquals("0800 727 0127\n"
                            + descriptionOuvidoria,
                    reportOneProblemScreen.validateDescriptionOmbudsmanIos());
        }
    }

    @E("devo validar o funcionamento de contatar a ouvidoria")
    public void devoValidarOFuncionamentoDeContatarAOuvidoria() {
        reportOneProblemScreen.clickMenuOmbudsman();
    }

    @E("devo ver dados de Banco Central")
    public void devoVerDadosDeBancoCentral() {
        if (reportOneProblemScreen.platformNameIsAndroid()) {
            Assert.assertEquals(labelBCB,
                    reportOneProblemScreen.validateTitleAndroid(indexBCB));
            Assert.assertEquals(descriptionBCB,
                 reportOneProblemScreen.validateDescriptionAndroid(indexBCB));
        } else {
            Assert.assertEquals(labelBCB,
                 reportOneProblemScreen.validateTitleBcbIos());
            Assert.assertEquals(descriptionBCB,
                    reportOneProblemScreen.validateDescriptionBcbIos());
        }
    }

    @E("devo ver a funcionalidade bcb")
    @Quando("acessar a funcionalidade bcb")
    public void acessarAFuncionalidadeBcb() {
        reportOneProblemScreen.clickMenuCentralBank();
    }

    @E("devo ver texto do Banco Central")
    public void devoVerdevoTextoBancoCentral() {
        Assert.assertEquals("(*) Conforme orientação do Banco Central, "
                        + "esse registro deve ser utilizado após esgotadas todas as possíveis tratativas junto à instituição financeira.",
                reportOneProblemScreen.validateTextBcbRegulation());
    }

    @E("devo ver dados para contatar o bcb")
    public void devoVerDadosParaContatarOBcb() {
        Assert.assertEquals("Necessário protocolo de ouvidoria",
                reportOneProblemScreen.validateTitleBottomSheet());
        Assert.assertEquals("Para fazer um registro de problemas junto ao Banco Central é necessário o número do protocolo da nossa ouvidoria, ok?",
                reportOneProblemScreen.validateTextBottomsheet());
    }

    @E("devo validar o funcionamento de contatar a Ouvidoria do bcb")
    public void devoValidarOFuncionamentoDeContatarAOuvidoriaDoBbc() {
        reportOneProblemScreen.clickBottomSheetBcbOuv();
    }

    @E("devo validar o funcionamento de contatar o bcb")
    public void devoValidarOFuncionamentoDeContatarOBcb() {
        reportOneProblemScreen.clickBottomSheetBcb();
    }

    @Quando("acionar o botao x")
    public void acionarOOotaoX() {
        reportOneProblemScreen.clickIcnCloseCentralBank();
    }
}
