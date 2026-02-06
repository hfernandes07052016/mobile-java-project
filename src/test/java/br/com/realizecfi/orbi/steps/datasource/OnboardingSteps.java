package br.com.realizecfi.orbi.steps.datasource;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.account.AccountService;
import br.com.realizecfi.orbi.base.datasource.onboarding.ConductorService;
import br.com.realizecfi.orbi.base.datasource.onboarding.OnboardingService;
import br.com.realizecfi.orbi.base.datasource.person.PersonService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import io.cucumber.java.pt.Dado;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class OnboardingSteps {

    private static final String CPF = "cpf";
    private ConductorService conductorService;
    private OnboardingService onboardingService;

    public OnboardingSteps() {
        onboardingService = new OnboardingService();
        conductorService = new ConductorService();
    }

    @Dado("que e gerado uma cliente MC na Conductor")
    public void geroUmClienteMCNaConductor() {
        Map<String, Object> testData = new HashMap<>();
        testData.put(CPF, conductorService.getPerson().getCpf());
        String phone = conductorService.getPerson().getCellPhone();
        String email = conductorService.getPerson().getEmail();
        Random rand = new Random();
        int num = rand.nextInt(MathUtil.EIGHTY_NINE) + MathUtil.TEN;
        phone = num + phone;
        testData.put("PHONE", phone);
        testData.put("EMAIL", email);
        conductorService.createCdtAccountAndMyCard();
        AppiumDriverManager.shared().setTestData(testData);
    }

    @Dado("que crio uma conta na Conductor sem uma ocupacao e pratrimonio definidos")
    public void crioContaConductorSemOcupacaoEPatrimonio() {
        conductorService.getPerson().setIdOccupationByIdConductor(0);
        conductorService.getPerson().setRangePropertyValue(0);
        Map<String, Object> testData = new HashMap<>();
        testData.put(CPF, conductorService.getPerson().getCpf());
        conductorService.createCdtAccountAndMyCard();
        AppiumDriverManager.shared().setTestData(testData);
    }

    @Dado("que crio uma conta na Conductor com uma ocupacao e patrimonio definidos")
    public void crioContaConductorComOcupacaoEPatrimonio() {
        conductorService.getPerson().setIdOccupationByIdConductor(1);
        conductorService.getPerson().setRangePropertyValue(Integer.parseInt("5000"));
        Map<String, Object> testData = new HashMap<>();
        testData.put(CPF, conductorService.getPerson().getCpf());
        conductorService.createCdtAccountAndMyCard();
        AppiumDriverManager.shared().setTestData(testData);
    }

    @Dado("cadastro a cliente na WhiteList")
    public void cadastroOClienteNaWhiteList() {
        onboardingService = new OnboardingService();
        String cpf = AppiumDriverManager.shared().getTestData().get(CPF).toString();
        onboardingService.validateWhichUserIsMyCard(cpf);
        AppiumDriverManager.shared().setResponse(onboardingService.registerCPFInWhiteList(cpf));
    }

    @Dado("cadastro a senha {string} para a conta criada")
    public void cadastroASenhaParaAContaCriada(String senha) {
        onboardingService.setCpfHeaderToCreateAccount(AppiumDriverManager.shared().getTestData().get(CPF).toString());
        onboardingService.accountCreationRegisteringPassword(senha);
    }

    @Dado("crio uma Conta Digital para a cliente informando a origin {string}")
    public void criarContaDigitalNoBBUtilizandoAPI(String origem) {
        String cpf = AppiumDriverManager.shared().getTestData().get(CPF).toString();
        new OnboardingService().createOrbiAccount(origem, cpf);
        String personId = new PersonService().findPersonByCPFOrCNPJ(cpf);
        new AccountService().findAccountByPersonID(personId);
    }

    @Dado("crio uma Conta Digital V2 para a cliente informando a origin {string}")
    public void criarContaDigitalNoBBUtilizandoAPIV2(String origem) {
        String cpf = AppiumDriverManager.shared().getTestData().get(CPF).toString();
        String deviceId = MathUtil.uuidGenerator();
        new OnboardingService().createOrbiAccountV2(origem, cpf, deviceId);
        String personId = new PersonService().findPersonByCPFOrCNPJ(cpf);
        new AccountService().findAccountByPersonID(personId);
    }

    @Dado("registro um OptIn para cliente {string}")
    public void registrarOptInAPIV2(String origem) {
        String cpf = AppiumDriverManager.shared().getTestData().get(CPF).toString();
        String deviceId = MathUtil.uuidGenerator();
        new OnboardingService().createOrbiAccountV2(origem, cpf, deviceId);
    }
}
