package br.com.realizecfi.orbi.steps.cards;

import br.com.realizecfi.orbi.base.util.BFFUtil;
import br.com.realizecfi.orbi.screens.cards.LimitAvailableScreen;
import io.cucumber.java.pt.Entao;
import org.junit.Assert;

import java.math.BigDecimal;

public class LimitAvailableSteps {

    private static final String DASH_SYMBOL = "-";
    private static final String EXCHANGE_CODE_WITHOUT_SPACE = "R$";

    private LimitAvailableScreen limitAvailableScreen;
    private BFFUtil bffUtil;

    public LimitAvailableSteps() {
        limitAvailableScreen = new LimitAvailableScreen();
        bffUtil = new BFFUtil();
    }

    @Entao("valido que a tela do limite disponivel foi carregada com sucesso")
    public void validoQueATelaDoLimiteDisponivelFoiCarregadaComSucesso() {
        limitAvailableScreen.validateLimitAvailableScreen();
    }

    @Entao("valido que o valor do limite disponivel para uso esta correto")
    public void validoQueOValorDoLimiteDisponivelParaUsoEstaCorreto() {
        String limiteDisponivelUsoBackend = bffUtil
                .getValueGlobalBalanceAvailable("account.globalBalanceAvailable")
                .toString().replace(DASH_SYMBOL, "");
        String limiteDisponivelUsoFrontend = limitAvailableScreen.getValueLimitAvailable().replace(DASH_SYMBOL, "");
        Assert.assertEquals(limiteDisponivelUsoFrontend, EXCHANGE_CODE_WITHOUT_SPACE + limiteDisponivelUsoBackend);
    }

    @Entao("valido que o valor do limite total esta correto")
    public void validoQueOValorDoLimiteTotalEstaCorreto() {
        BigDecimal limiteTotalBackend = bffUtil.getResponseMonetaryValue("account.globalLimit");
        String limiteTotalFrontend = limitAvailableScreen.getValueLimitTotal();
        Assert.assertEquals(limiteTotalFrontend, EXCHANGE_CODE_WITHOUT_SPACE + limiteTotalBackend);
    }
}
