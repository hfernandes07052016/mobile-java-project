package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.MenuPixScreen;
import br.com.realizecfi.orbi.screens.pix.TransactionLimitsScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class TransactionLimitsSteps {

    boolean valorLimite = true;
    private final MenuPixScreen menuPixScreen;
    private final TransactionLimitsScreen transactionLimitsScreen;
    private final int indexDiurno = 0;
    private final int indexNoturno = 1;
    private final String valueDiurno = "100";
    private final String valueDiurnoAumentar = "200";
    private final String valueNoturno = "300";
    private final String valueNoturnoAumentar = "400";
    private final String valueDiurnoENoturno = "500";
    private final String valueDiurnoENoturnoAumentar = "600";
    private final String valueDiurnoTelaAjuda = "R$ 10.000,00";
    private final String valueDiurnoTelaAjudaIos = "10.000,00";
    private final String valueNoturnoTelaAjuda = "R$ 2.000,00";
    private final String valueNoturnoTelaAjudaIos = "2.000,00";
    private final String updateDayLimit = "8.350";
    private final String updateNightLimit = "350";
    private final String twentyTwoHoursNight = "06h00 às 21h59";
    private final String twentyHoursNight = "06h00 às 19h59";

    public TransactionLimitsSteps() {
        menuPixScreen = new MenuPixScreen();
        transactionLimitsScreen = new TransactionLimitsScreen();
    }

    @Quando("eu acessar meus limites")
    public void euAcessarMeusLimites() {
        menuPixScreen.clickNaOpcaoMeusLimites();
    }

    @E("devo ser direcionado para a funcionalidade meus limites")
    public void devoSerDirecionadoParaAFuncionalidadeMeusLimites() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals("Meus limites Pix",
                    transactionLimitsScreen.validateTitle());
        } else {
            Assert.assertTrue(transactionLimitsScreen.getTitle());
        }
    }

    @E("devo ver as mensagens sobre limites")
    public void devoVerAsMensagensSobreLimites() {
        Assert.assertEquals("O que você gostaria de alterar?",
                transactionLimitsScreen.validateSubTitle());
        Assert.assertEquals("Você pode mudar seus limites de valores para transferências, pagamentos, saques e trocos por período do dia.",
                transactionLimitsScreen.validateText());
    }

    @E("devo acessar limites de transacoes")
    public void devoAcessarLimitesDeTransacoes() {
        transactionLimitsScreen.clickNoMenusLimitsTransfer();
    }

    @E("devo ver titulo limites de transacoes")
    public void devoVerTituloLimitesDeTransacoes() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.validateTitleLimitsTransfer();
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateTitleLimitsTransferIos());
        }
    }

    @E("devo ver texto sobre limites de transacoes")
    public void devoVerTextoSobreLimitesDeTransacoes() {
        Assert.assertEquals("Aqui você consegue atualizar os limites de operações por Pix da sua conta Orbi Bank.",
                transactionLimitsScreen.validateTextLimitsTransfer());
    }

    @E("eu diminuir o limite diurno")
    public void euDiminuirOLimiteDiurno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexDiurno, valueDiurno);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexDiurno, valueDiurno);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo ver o limite diurno atualizado")
    public void devoVerOLimiteDiurnoAtualizado() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(valueDiurno,
                    transactionLimitsScreen.validateLimitsAtualizado(indexDiurno));
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexDiurno));
        }
    }

    @E("diminuir o limite noturno")
    public void diminuirOLimiteNoturno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexNoturno, valueNoturno);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexNoturno, valueNoturno);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo ver o limite noturno atualizado")
    public void devoVerOLimiteNoturnoAtualizado() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(valueNoturno,
                    transactionLimitsScreen.validateLimitsAtualizado(indexNoturno));
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexNoturno));
        }
    }

    @E("diminuir o limite diurno e noturno")
    public void diminuirOLimiteDiurnoENoturno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexDiurno, valueDiurnoENoturno);
            transactionLimitsScreen.inputValueLimits(indexNoturno, valueDiurnoENoturno);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexDiurno, valueDiurnoENoturno);
            transactionLimitsScreen.inputValueLimitsIos(indexNoturno, valueDiurnoENoturno);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo ver os limites diurno e noturno atualizados")
    public void devoVerOsLimitesDiurnoENoturnoAtualizado() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(valueDiurnoENoturno,
                    transactionLimitsScreen.validateLimitsAtualizado(indexDiurno));
            Assert.assertEquals(valueDiurnoENoturno,
                    transactionLimitsScreen.validateLimitsAtualizado(indexNoturno));
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexDiurno));
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexNoturno));
        }
    }

    @Quando("eu aumentar o limite diurno")
    public void euAumentarOLimiteDiurno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexDiurno, valueDiurnoAumentar);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexDiurno, valueDiurnoAumentar);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo ver a confirmacao do pedido de alteracao")
    @E("ver textos sobre a modal")
    public void verTextosSobreAModal() {
        Assert.assertEquals("Aumento de limite em análise",
                transactionLimitsScreen.validateTitleModal());
        Assert.assertEquals("Recebemos seu pedido de alteração de limite e vamos responder em até 48 horas, tudo bem?",
                transactionLimitsScreen.validateTextModal());
    }

    @E("devo confirmar o aumento do limite")
    public void devoConfirmarOAumentoDoLimite() {
        transactionLimitsScreen.clickbuttonConfirmLimits();
    }

    @Entao("devo validar pedido de alteracao de limite")
    public void devoValidarPedidoDeAlteracaoDeLimiteDiurno() {
        Assert.assertEquals("Existe uma solicitação de aumento de limite em análise com prazo de resposta em até 48 horas.",
                transactionLimitsScreen.validateTextOrderInAnalysis());
    }

    @Quando("eu aumentar o limite noturno")
    public void euAumentarOLimiteNoturno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexNoturno, valueNoturnoAumentar);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexNoturno, valueNoturnoAumentar);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @Quando("eu aumentar o limite diurno e noturno")
    public void euAumentarOLimiteDiurnoENoturno() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.inputValueLimits(indexDiurno, valueDiurnoENoturnoAumentar);
            transactionLimitsScreen.inputValueLimits(indexNoturno, valueDiurnoENoturnoAumentar);
        } else {
            transactionLimitsScreen.inputValueLimitsIos(indexDiurno, valueDiurnoENoturnoAumentar);
            transactionLimitsScreen.inputValueLimitsIos(indexNoturno, valueDiurnoENoturnoAumentar);
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo acessar limites de saque e troco")
    public void devoAcessarLimitesDeSaqueETroco() {
        transactionLimitsScreen.clickNoMenuWithdrawLimits();
    }

    @E("devo ver titulo limites de saque e troco")
    public void devoVerTituloLimitesDeSaqueETroco() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals("Meus limites Pix Saque e Troco",
                    transactionLimitsScreen.validateTitleWithdrawLimits());
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateTitleLimitsWithdrawIos());
        }
    }

    @E("devo ver texto sobre limites de saque e troco")
    public void devoVerTextoSobreLimitesDeSaqueETroco() {
        Assert.assertEquals("Aqui você consegue atualizar os limites de saque e troco por Pix da sua conta Orbi Bank.",
                transactionLimitsScreen.validateTextLimitsWithdraw());
    }

    @Quando("eu acessar a funcionalidade ajuda")
    public void euAcessarAFuncionalidadeAjuda() {
        transactionLimitsScreen.clickHelpIconLimits();
    }

    @E("devo ser direcionado para a funcionalidade de ajuda")
    public void devoSerDirecionadoParaAFuncionalidadeDeAjuda() {
        transactionLimitsScreen.validateTitleHelpLimits();
        Assert.assertEquals("Horários",
                transactionLimitsScreen.validateHoursTitle());
    }

    @E("devo ver informacoes de limites")
    public void devoVerInformacoesDeLimites() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(valueDiurnoTelaAjuda,
                    transactionLimitsScreen.validateMyLimitsDayMax());
            Assert.assertEquals(valueNoturnoTelaAjuda,
                    transactionLimitsScreen.validateMyLimitsNightMax());
            Assert.assertEquals(valueDiurnoTelaAjuda,
                    transactionLimitsScreen.validateMyLimitsDayMaxWithdraw());
            Assert.assertEquals(valueNoturnoTelaAjuda,
                    transactionLimitsScreen.validateMyLimitsNightMaxWithdraw());
        } else {
            Assert.assertEquals(valueDiurnoTelaAjudaIos,
                    transactionLimitsScreen.validateMyLimitsDayMaxFormIos());
            Assert.assertEquals(valueNoturnoTelaAjudaIos,
                    transactionLimitsScreen.validateMyLimitsNightMaxFormIos());
            Assert.assertEquals(valueDiurnoTelaAjudaIos,
                    transactionLimitsScreen.validateMyLimitsDayMaxFormIos());
            Assert.assertEquals(valueNoturnoTelaAjudaIos,
                    transactionLimitsScreen.validateMyLimitsNightMaxFormIos());
        }
    }

    @E("devo ver os horarios de transacoes")
    public void devoVerOsHorariosDeTransacoes() {
        String dayTimeText = transactionLimitsScreen.validateDayTime();
        String nightTimeText = transactionLimitsScreen.validateNightTime();

        if (twentyTwoHoursNight.equals(dayTimeText)) {
            Assert.assertEquals(twentyTwoHoursNight, dayTimeText);
            Assert.assertEquals("22h00 às 05h59", nightTimeText);
        } else if (twentyHoursNight.equals(dayTimeText)) {
            Assert.assertEquals(twentyHoursNight, dayTimeText);
            Assert.assertEquals("20h00 às 05h59", nightTimeText);
        }
    }

    @E("devo ver informacoes de horarios")
        public void devoVerInformacoesDeHorarios() {
        Assert.assertEquals("Horário diurno:",
                    transactionLimitsScreen.validateDayTimeTitle());
        Assert.assertEquals("Horário noturno:",
                    transactionLimitsScreen.validateNightTimeTitle());
        Assert.assertEquals("Limite máximo diurno:",
                    transactionLimitsScreen.validateDayMaxLimitTitle());
        Assert.assertEquals("Limite máximo noturno:",
                    transactionLimitsScreen.validateNightMaxLimitTitle());
        Assert.assertEquals("Limite máximo de saque e troco diurno:",
                    transactionLimitsScreen.validateDayMaxWithdrawTitle());
        Assert.assertEquals("Limite máximo de saque e troco noturno:",
                    transactionLimitsScreen.validateNightMaxWithdrawTitle());
        Assert.assertEquals("Prazos e Quarentenas",
                    transactionLimitsScreen.validateDeadlinesQuarantineTitle());
        Assert.assertEquals("Prazos de resposta para solicitações de aumento de limite:",
                    transactionLimitsScreen.validateDeadlinesTitle());
        Assert.assertEquals("De 24 até 48 horas",
                    transactionLimitsScreen.validateMyLimitsHelpDeadlines());
        Assert.assertEquals("Prazos para cadastro e efetivação de um contato de confiança:",
                    transactionLimitsScreen.validateFavoritesDeadlinesTitle());
        Assert.assertEquals("Até 24 horas",
                    transactionLimitsScreen.validateMyLimitsHelpFavoritesDeadlinesBody());
        Assert.assertEquals("Limites para contatos de confiança",
                    transactionLimitsScreen.validateFavoritesLimitsTitle());
    }

    @E("devo ver informacoes de contatos de confianca")
    public void devoVerInformacoesDeContatosDeConfianca() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals("Ter uma lista de confiança permite que você possa realizar transferências acima do limite padrão do Pix.",
                transactionLimitsScreen.validateFavoritesLimitsBody());
            Assert.assertEquals("Para estes contatos o seu limite máximo é pré-definido em R$50.000,00,"
                + " mas você pode escolher qualquer valor que desejar para qualquer conta de qualquer de seus contatos.",
                transactionLimitsScreen.validateFavoritesLimitsPreDefinedBody());
        } else {
            Assert.assertEquals("Ter uma lista de confiança permite que você possa realizar transferências acima do limite padrão do Pix.\n"
                            + "\n"
                            + "Para estes contatos o seu limite máximo é pré-definido em 50.000,00, "
                            + "mas você pode escolher qualquer valor que desejar para qualquer conta de qualquer de seus contatos.",
                    transactionLimitsScreen.validateFavoritesLimitsPreDefinedBodyIos());
        }
    }

    @E("devo ver os botoes de diminuir")
    public void acionarOsBotoesDeDiminuir() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.clickButtonLimitMinAndroid();
        } else {
            transactionLimitsScreen.clickButtonLimitMinIos();
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @Quando("acionar os botoes de aumentar")
        public void acionarOsBotoesDeAumentar() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            transactionLimitsScreen.clickButtonLimitAddAndroid();
        } else {
            transactionLimitsScreen.clickButtonLimitAddIos();
        }

        transactionLimitsScreen.clickButtonAjustLimits();
    }

    @E("devo ver os limites atualizados")
        public void devoVerOsLimitesAtualizados() {
        if (transactionLimitsScreen.platformNameIsAndroid()) {
            Assert.assertEquals(updateDayLimit,
                        transactionLimitsScreen.validateLimitsAtualizado(indexDiurno));
            Assert.assertEquals(updateNightLimit,
                        transactionLimitsScreen.validateLimitsAtualizado(indexNoturno));
        } else {
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexDiurno));
            Assert.assertTrue(transactionLimitsScreen.validateLimitsAtualizadoIos(indexNoturno));
        }
    }
}
