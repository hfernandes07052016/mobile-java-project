package br.com.realizecfi.orbi.base.datasource.onboarding;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class OnboardingService extends BaseService {

    private static final String WHITELIST_ENDPOINT = "/v2/whitelist/";
    private static final String CREATE_A_NEW_ACCOUNT = "/v1/account";
    private static final String CREATE_A_NEW_ACCOUNT_V2 = "/v2/account";
    private static final String GET_PIER_PERSON = "/v1/persons?cpf={cpf}";
    private static final String CREATE_ACCOUNT_AND_REGISTER_PASSWORD = "/v1/orbi/onboarding/password";
    private static final String TERMS_OF_USE = "/v1/orbi/onboarding/terms";
    private static final String FACE_VALIDATION = "/v1/orbi/onboarding/face-validation";
    private static final String BASE_URI = "orbi.onboarding.manager.baseURI";
    private static final String CREDENTIAL = "v1/credential/";
    private static final String RESET_PASSWORD = "/reset-passwd";
    private static final String CPF = "cpf";
    private static final String DEVICE_ID = "deviceId";
    private static final String ORIGIN = "origin";
    private static final String PASSWORD = "password";
    private static final String BIRTHDATE = "birthDate";
    private static final Integer SUCESS_STATUS_CODE = 200;
    private static final Integer CREATED_STATUS_CODE = 201;

    String newDeviceId;
    String imgBase64 =
            "{\"imageBase64\": \"iVBORw0KGgoAAAANSUhEUgAAAAgAAAAKCAIAAAAGpYjXAAAAAXNSR0IArs4c6QAAAARnQU1BA\"}";

    private AuthenticationService authenticationService;

    public OnboardingService() {
        propertiesUtil = new PropertiesUtil();
        authenticationService = new AuthenticationService();
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());
    }

    public Response registerCPFInWhiteList(String cpf) {
        setBaseURI("whitelist.baseURI");

        return doPostRequestNoPayload(WHITELIST_ENDPOINT + cpf);
    }

    public void createOrbiAccount(String origin, String cpf) {
        Map queryParams = new LinkedHashMap();
        queryParams.put(CPF, cpf);
        queryParams.put(ORIGIN, origin);

        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));
        doPostRequestQuery(queryParams, CREATE_A_NEW_ACCOUNT);
    }

    public void createOrbiAccountV2(String origin, String cpf, String deviceId) {
        JSONObject payload = new JSONObject();
        payload.put(CPF, cpf);
        payload.put(DEVICE_ID, deviceId);
        payload.put(ORIGIN, origin);
        payload.put("channel", "APP_ORBI");
        payload.put("ip", "200.176.2.10-vander-em-brasilia");
        payload.put("manufacturer", "LG");
        payload.put("model", "X1");
        payload.put("operatingSystem", "Android 10");
        payload.put("osVersion", "10");
        payload.put(PASSWORD, "687017");

        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));
        doPostRequestJson(payload.toString(), CREATE_A_NEW_ACCOUNT_V2);
    }

    public Map headerWithCPFAndDeviceId(String cpf) {
        Map params = new LinkedHashMap();
        params.put(CPF, cpf);
        params.put(DEVICE_ID, AppiumDriverManager.shared().getDeviceId());

        return params;
    }

    public void accountCreationRegisteringPassword(String password) {
        newDeviceId = AppiumDriverManager.shared().getDeviceId();
        // SET URL DA API
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));
        // CONSULTA TERMOS
        AppiumDriverManager.shared().setResponse(consultOnboardingTerms());
        AppiumDriverManager.shared().getResponse().then().statusCode(SUCESS_STATUS_CODE);
        // ACEITA TERMOS ONBOARDING
        AppiumDriverManager.shared().setResponse(acceptOnboardingTerms());
        AppiumDriverManager.shared().getResponse().then().statusCode(SUCESS_STATUS_CODE);
        //VALIDA BIOMETRIA
        AppiumDriverManager.shared().setResponse(validateOnboardingSelfie());
        AppiumDriverManager.shared().getResponse().then().statusCode(SUCESS_STATUS_CODE);
        // CRIA CONTA PASSANDO A SENHA
        Map payloadPassword = new HashMap();
        payloadPassword.put(PASSWORD, password);
        AppiumDriverManager.shared().setResponse(
                doPostRequestMap(payloadPassword, CREATE_ACCOUNT_AND_REGISTER_PASSWORD));
        AppiumDriverManager.shared().getResponse().then().statusCode(CREATED_STATUS_CODE);
    }

    private Response validateOnboardingSelfie() {
        return doPostRequestJson(imgBase64, FACE_VALIDATION);
    }

    private Response acceptOnboardingTerms() {
        return doPostRequestNoPayload(TERMS_OF_USE);
    }

    private Response consultOnboardingTerms() {
        return doGetWithoutParameters(TERMS_OF_USE);
    }

    public void setCpfHeaderToCreateAccount(String cpf) {
        AppiumDriverManager.shared().setHeaders(headerWithCPFAndDeviceId(cpf));
    }

    public void validateWhichUserIsMyCard(String cpf) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName("conductor.connector.baseURI"));
        doGetRequestOneAttribute(GET_PIER_PERSON, cpf).then().statusCode(HttpStatus.SC_OK);
    }

    public void resetPassword(String birthDate, String password, String cpf) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName("orbi.auth.manager.baseURI"));
        JSONObject payload = new JSONObject();
        payload.put(PASSWORD, password);
        payload.put(BIRTHDATE, birthDate);
        doPostRequestJson(payload.toString(), CREDENTIAL + cpf + RESET_PASSWORD);
    }
}
