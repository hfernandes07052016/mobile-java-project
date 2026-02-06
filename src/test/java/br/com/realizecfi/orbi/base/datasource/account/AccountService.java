package br.com.realizecfi.orbi.base.datasource.account;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

public class AccountService extends BaseService {
    private static final String FIND_ACCOUNT = "v1/accounts/by/person/";
    private static final String FIND_ACCOUNT_V2 = "v2/accounts/by/person/";
    private static final String BY_PERSON_ID = "{personId}";
    private static final String BANK_ACCOUNT_BASE_URI = "orbi.bank.account.baseURI";

    private AuthenticationService authenticationService;

    public AccountService() {
        propertiesUtil = new PropertiesUtil();
        authenticationService = new AuthenticationService();
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());
    }

    public String findAccountByPersonID(String personId) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BANK_ACCOUNT_BASE_URI));
        Response response = doGetWithoutParameters(FIND_ACCOUNT + personId);
        response.then().statusCode(HttpStatus.SC_OK);

        return response.then().extract().path("dockId").toString();
    }

    public String findOrbiAccountIdByPersonId(String personId) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BANK_ACCOUNT_BASE_URI));
        Response response = doGetWithoutParameters(FIND_ACCOUNT_V2 + personId);
        response.then().statusCode(HttpStatus.SC_OK);

        return response.then().extract().path("[0].uuid").toString();
    }

    public Response uuIdByPersonId(String personId) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BANK_ACCOUNT_BASE_URI));

        return doGetRequestOneAttribute(FIND_ACCOUNT + BY_PERSON_ID, personId);
    }
}
