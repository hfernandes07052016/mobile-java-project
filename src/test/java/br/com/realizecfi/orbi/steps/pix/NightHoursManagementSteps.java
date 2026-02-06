package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.screens.pix.NightHoursManagementScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

public class NightHoursManagementSteps {

    private final NightHoursManagementScreen nightHoursManagementScreen;

    public NightHoursManagementSteps() {
        nightHoursManagementScreen = new NightHoursManagementScreen();
    }

    @E("acessar Horario Noturno")
             public void acessarHorarioNoturno() {
        nightHoursManagementScreen.clickMenuIconHours();
    }

    @E("ver textos sobre Horario noturno")
    public void verTextosSobreHorarioNoturno() {
        Assert.assertEquals("Você pode escolher qual o início do horário noturno.",
                    nightHoursManagementScreen.validateTitleNightHours());
        Assert.assertEquals("O horário noturno tem um limite fixo de valores a serem pagos ou transferidos por Pix.",
                    nightHoursManagementScreen.validateSubTitleNightHours());
    }

    @E("devo ver meu novo horario noturno das 20h")
    public void verMeuNovoHorarioNoturnoDas20h() {
        nightHoursManagementScreen.clickButtonEight();
    }

    @E("devo ver meu novo horario noturno das 22h")
    public void verMeuNovoHorarioNoturnoDas22h() {
        nightHoursManagementScreen.clickButtonTen();
    }

    @Quando("eu confirmar o novo horario")
    public void euConfirmarONovoHorario() {
        nightHoursManagementScreen.clickButtonHoursConfirm();
    }

    @Entao("devo ver texto de pedido de alteracao de horario")
    public void devoVerTextoDePedidoDeAlteracaoDeHorario() {
        Assert.assertEquals("Solicitação realizada com sucesso",
                    nightHoursManagementScreen.validateSheetTitleSucess());
        Assert.assertEquals("A alteração de horário pode demorar até 2 dias para ser efetivada, ok?",
                nightHoursManagementScreen.validateSheetMessageSucess());
        nightHoursManagementScreen.clickButtonOK();
    }

    @Entao("devo visualizar texto durante analise")
    public void devoVisualizarTextoDuranteAnalise() {
        Assert.assertEquals("Existe uma solicitação de alteração de horário noturno em análise. Durante esse período não é possível realizar outra mudança.",
                nightHoursManagementScreen.validateSubtitleAnalyze());
    }
}
