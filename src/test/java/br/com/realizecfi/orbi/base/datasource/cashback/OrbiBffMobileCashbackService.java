package br.com.realizecfi.orbi.base.datasource.cashback;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;

import java.io.IOException;

public class OrbiBffMobileCashbackService extends BaseService {
    private static final String HOME_ENDPOINT = "/v1/home";
    private static final String ORBI_SHOPPING_ENDPOINT = "/v1/orbi-shopping";

    public OrbiBffMobileCashbackService() throws IOException {
        propertiesUtil = new PropertiesUtil();
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName("orbi.bff.mobile.cashback.baseURI"));
    }

    public Response getHome() {
        return doGetWithoutParameters(HOME_ENDPOINT);
    }

    public Response getOrbiShopping() {
        return doGetWithoutParameters(ORBI_SHOPPING_ENDPOINT);
    }
}
