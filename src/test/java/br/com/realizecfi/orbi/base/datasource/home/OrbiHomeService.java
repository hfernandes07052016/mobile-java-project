package br.com.realizecfi.orbi.base.datasource.home;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import net.minidev.json.JSONObject;

import java.io.IOException;
import java.util.Map;

public class OrbiHomeService extends BaseService {

    private static final String SEND_NOTIFICATION = "/push/send";
    private static final String GET_MESSAGES = "/message";
    private static final String HAS_MESSAGE = "/has-message";
    private static final String ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI = "orbi.push.notification.manager.baseURI";
    private static final String ACCOUNT_ID = "accountId";

    public OrbiHomeService() throws IOException {
        propertiesUtil = new PropertiesUtil();
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI));
    }

    public Response sendPushNotification(String accountId, String personId, String message, String title) {
        setBaseURI(ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI);
        Map body = new JSONObject();
        body.put(ACCOUNT_ID, accountId);
        body.put("personId", personId);
        body.put("message", message);
        body.put("title", title);

        String jsonBody = body.toString();

        return doPostRequestJson(jsonBody, SEND_NOTIFICATION);
    }

    public Response getHasMessage(String accountId) {
        setBaseURI(ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI);

        return doGetRequestWithOneQueryParam(GET_MESSAGES + HAS_MESSAGE, ACCOUNT_ID, accountId);
    }

    public Response getPushNotification(String accountId) {
        setBaseURI(ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI);

        return doGetRequestWithOneQueryParam(GET_MESSAGES, ACCOUNT_ID, accountId);
    }

    public Response deleteMessageByMessageId(String messageId) {
        setBaseURI(ORBI_PUSH_NOTIFICATION_MANAGER_BASE_URI);

        return doDeleteRequestWithoutParams(GET_MESSAGES + "/" + messageId);
    }
}
