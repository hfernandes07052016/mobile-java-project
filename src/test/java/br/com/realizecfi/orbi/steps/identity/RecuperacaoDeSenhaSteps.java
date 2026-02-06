package br.com.realizecfi.orbi.steps.identity;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.onboarding.ConductorService;
import br.com.realizecfi.orbi.base.datasource.onboarding.OnboardingService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.identity.RecoveryPasswordScreen;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Quando;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.junit.Assert;

import java.util.Arrays;
import java.util.List;

public class RecuperacaoDeSenhaSteps {
    private final RecoveryPasswordScreen recoveryPasswordScreen;
    private OnboardingService onboardingService;
    private String token;

    public RecuperacaoDeSenhaSteps() {
        onboardingService = new OnboardingService();
        recoveryPasswordScreen = new RecoveryPasswordScreen();
    }

    @E("clico no botao enviar token")
    public void clicarBotaoEnviarToken() {
        recoveryPasswordScreen.sendToken();
    }

    @Quando("extraio um token da mensagem do Kafka")
    public void extraioUmTokenDoKafka() {
        List<String> payload = Arrays.asList(
                AppiumDriverManager.shared().getResponse().getBody().asString().split("\",\""));
        for (String string : payload) {
            String numero = StringUtils.substringBetween(string, "{\\\"phone\\\":\\\"", "\\\",\\\"").trim();

            if (numero.contains(ConductorService.personUtil.getCellPhone()) && string.contains("senha")) {
                token = StringUtils.substringBetween(string, "senha: ", ".").trim();
                break;
            }
        }
    }

    @E("insiro o token para validacao")
    public void inserirToken() {
        recoveryPasswordScreen.writeTokenAndContinue(token);
    }

    @E("insiro o token incorretamente quatro vezes")
    public void inserirQuatroTokenInvalidos() {
        for (int i = 0; i < MathUtil.FOUR; i++) {
            recoveryPasswordScreen.writeTokenAndContinue(RandomStringUtils.randomNumeric(MathUtil.SIX));

            if (i != MathUtil.THREE) {
                recoveryPasswordScreen.clicarTentarNovamente();
                recoveryPasswordScreen.clearToken();
            }
        }
    }

    @Quando("clico no botao nao tem mais acesso a esse numero")
    public void acessarNaoTenhoAcessoNumero() {
        recoveryPasswordScreen.clicarNaoTenhoAcessoAoNum();
    }

    @Quando("valido a tela da funcionalidade esqueci minha senha")
    public void validarTelaEsqueciMinhaSenha() {
        Assert.assertTrue(recoveryPasswordScreen.checkRecoveryPasswordScreen());
    }

    @Quando("clico no botao enviar token e volto para a tela de senha")
    public void enviarTokenEVoltar() {
        recoveryPasswordScreen.sendToken();
        recoveryPasswordScreen.voltarPagina();
    }

    @Quando("valido a tela nao tenho acesso ao numero e volto")
    public void validarTelaNaoTenhoAcessoAoNum() {
        Assert.assertTrue(recoveryPasswordScreen.checkNaoTenhoAcessoAoNum());
    }

    @Quando("Clico no botao ok entendi")
    public void voltoTelaEsqueciMinhaSenha() {
        recoveryPasswordScreen.clicarOkEntendi();
    }

    @Quando("redefino a senha da cliente {string}")
    public void redefinoSenhaCliente(String cpf) {
        onboardingService.resetPassword("1990-07-12", "040506", cpf);
    }
}
