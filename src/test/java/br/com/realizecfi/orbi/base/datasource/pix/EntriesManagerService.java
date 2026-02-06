package br.com.realizecfi.orbi.base.datasource.pix;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class EntriesManagerService extends BaseService {

    private static final String V1_PATH = "/v1/";

    private static final String SITUATION_TYPE = "situationType";

    private static final String CLAIMS_PATH = "/claims/";

    private static final String DONATE_PATH = "/donate";

    private static final String QRCODE_PAYMENT = "/v1/payment/qrcode";

    private static final String KEY_TOKEN_GENERATOR = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/key/ownership/request";

    private static final String CLAIM_TOKEN_GENERATOR = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/claims/ownership/request";

    private static final String KEY_TOKEN_CONFIRMATION = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/key/ownership/validate";

    private static final String CLAIM_TOKEN_CONFIRMATION = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/claims/ownership/validate";

    private static final String CREATE_PIX_KEY = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/keys";

    private static final String GET_CLAIM = "/claims";

    // private static final String CLAIM_DONATE = "/v1/5e28308e-e719-4845-b94b-7b4f95a534b1/keys";

    private static final String ACCOUNT_ID = "accountId";

    private static final String CLAIM_DONATOR_UUID = "";

    private static final String BASE_URI = "https://api-int-hml.realizecfi.io/orbi-pix-entries-manager";

    private static final String DESCRIPTION = "description";

    private static final String KEY_VALUE = "keyValue";

    private static final String RESPONSE = "response";

    private static final String KEY_TYPE = "keyType";

    private static final String QR_CODE_TYPE = "qrCodeType";

    private static final String REQUEST_DATA_TIME = "requestDateTime";

    private static final String DATE_TIME_RESPONSE = "dateTimeResponse";

    private static final String TOKEN = "token";

    private static final String VALUE = "value";

    String uuid;

    public EntriesManagerService() {
        propertiesUtil = new PropertiesUtil();
        AuthenticationService authenticationService = new AuthenticationService();
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());
        uuid = propertiesUtil.getPropertyByName("pix_claim_donator_uuid");
    }

    public Response generateStaticQrCodeEmv(String accountId, String description, String keyType, String keyValue, String qrCodeType, String value) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        Map<String, String> queryParams = new LinkedHashMap<>();
        queryParams.put(ACCOUNT_ID, accountId);

        Map<String, String> payload = new HashMap<>();
        payload.put(DESCRIPTION, description);
        payload.put(KEY_TYPE, keyType);
        payload.put(KEY_VALUE, keyValue);
        payload.put(QR_CODE_TYPE, qrCodeType);
        payload.put(VALUE, value);

        return doPostRequestMapWithQueryParams(payload, queryParams, QRCODE_PAYMENT);
    }

    public void generateConfirmationToken(String keyType, String keyValue, String requestDateTime) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        Map<String, String> payload = new HashMap<>();
        payload.put(KEY_TYPE, keyType);
        payload.put(KEY_VALUE, keyValue);
        payload.put(REQUEST_DATA_TIME, requestDateTime);

        doPostRequestMap(payload, KEY_TOKEN_GENERATOR);
    }

    public void generateClaimToken(String keyType, String keyValue, String requestDateTime) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        //Map<String, String> queryParams = new LinkedHashMap<>();
        //queryParams.put(ACCOUNT_ID, accountId);

        Map<String, String> payload = new HashMap<>();
        payload.put(KEY_TYPE, keyType);
        payload.put(KEY_VALUE, keyValue);
        payload.put(REQUEST_DATA_TIME, requestDateTime);

        doPostRequestMap(payload, CLAIM_TOKEN_GENERATOR);
    }

    public void keyConfirmationToken(String token) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        Map<String, String> payload = new HashMap<>();
        payload.put(TOKEN, token);

        doPutRequestMap(payload, KEY_TOKEN_CONFIRMATION);
    }

    public void claimConfirmationToken(String token) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        Map<String, String> payload = new HashMap<>();
        payload.put(TOKEN, token);

        doPutRequestMap(payload, CLAIM_TOKEN_CONFIRMATION);
    }

    public Response createPixKey(String keyType, String keyValue, String requestDateTime) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        Map<String, String> payload = new HashMap<>();
        payload.put(KEY_TYPE, keyType);
        payload.put(KEY_VALUE, keyValue);
        payload.put(REQUEST_DATA_TIME, requestDateTime);

        return doPostRequestMap(payload, CREATE_PIX_KEY);
    }

    public Response getUserClaims() {
        System.out.println("Valor UUID:" + uuid);
        AppiumDriverManager.shared().setBaseURI(BASE_URI);

        return doGetWithoutParameters(V1_PATH + uuid + GET_CLAIM);
    }

    public Response donatePixClaim(String response, String claimId) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);
        LocalDateTime localDate = LocalDateTime.now();

        Map<String, String> payload = new HashMap<>();
        payload.put(RESPONSE, response);
        payload.put(DATE_TIME_RESPONSE, localDate.toString());

        return doPostRequestMap(payload, V1_PATH + uuid + CLAIMS_PATH + claimId + DONATE_PATH);
    }

    public Response cancelPixClaim(String response, String claimId) {
        AppiumDriverManager.shared().setBaseURI(BASE_URI);
        LocalDateTime localDate = LocalDateTime.now();

        Map<String, String> payload = new HashMap<>();
        payload.put(RESPONSE, response);
        payload.put(DATE_TIME_RESPONSE, localDate.toString());

        return doPostRequestMap(payload, V1_PATH + uuid + CLAIMS_PATH + claimId + DONATE_PATH);
    }

    public Response getKeysClaimed(String accountId) {
        return doGetWithoutParameters(V1_PATH + accountId + CLAIMS_PATH);
    }
}
