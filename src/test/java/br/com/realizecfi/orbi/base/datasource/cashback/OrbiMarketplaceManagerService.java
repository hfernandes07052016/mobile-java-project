package br.com.realizecfi.orbi.base.datasource.cashback;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class OrbiMarketplaceManagerService extends BaseService {
    private static final String MARKETPLACE_ENDPOINT = "/v1/offers";

    public OrbiMarketplaceManagerService() throws IOException {
        propertiesUtil = new PropertiesUtil();
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName("orbi.marketplace.manager.baseURI"));
    }

    public Response getOffers(String participantId) {
        Map<String, Object> params = new HashMap<>();
        params.put("participantId", participantId);

        return doGetRequestWithListParams(params, MARKETPLACE_ENDPOINT);
    }
}
