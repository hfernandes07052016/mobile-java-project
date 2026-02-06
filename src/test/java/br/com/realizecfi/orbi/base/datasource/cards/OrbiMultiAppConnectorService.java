package br.com.realizecfi.orbi.base.datasource.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import org.json.JSONObject;

import java.util.List;
import java.util.Map;

public class OrbiMultiAppConnectorService extends BaseService {

    private static final String BASE_URI = "orbi.multiapp.connector.baseURI";

    private static final String VALIDATE_PASSWORD_RESOURCE = "/validate-password";

    private static final String CARDS_RESOURCE = "/v1/card/";

    private static final String EXTERNAL_ACCOUNT_ID_PATH_PARAM = "?externalAccountId={externalAccountId}";

    private static final String PASSWORD_PAYLOAD_PARAM = "password";

    private int numberOfAttempts = MathUtil.FIVE;

    public OrbiMultiAppConnectorService() {
        propertiesUtil = new PropertiesUtil();
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));
    }

    public Response getCards(String externalAccountId) {
        return doGetRequestOneAttribute(CARDS_RESOURCE + EXTERNAL_ACCOUNT_ID_PATH_PARAM, externalAccountId);
    }

    private List<Map<String, Object>> getActivesCards(String response) {
        // JSONPATH filtro statusId = 1 e stageID = 6 retorna o cartao fisico ativo/desbloqueado
        List<Map<String, Object>> cardActiveList = JsonPath.read(response, "$.content[?(@.statusId==1 && @.stageId==6)]");

        return cardActiveList;
    }

    public String getActiveCardId(String externalAccountId) {
        setBaseURI(BASE_URI);
        //Executa o get p/ todos cartoes
        AppiumDriverManager.shared().setResponse(getCards(externalAccountId));
        //Salva responde em uma string
        String response = AppiumDriverManager.shared().getResponse().getBody().asString();
        //Filtra o cartao valido/desbloqueado
        List<Map<String, Object>> cardId = getActivesCards(response);

        // Retorna nulo se o cartao ja consta bloqueado
        if (cardId.isEmpty()) {
            return null;
        }

        //Retorna o primeiro id do cartao localizado
        return cardId.get(0).get("id").toString();
    }

    public Response validateCardPassword(String externalCardId, String cardPassword) {
        JSONObject jsonObj = new JSONObject()
                .put(PASSWORD_PAYLOAD_PARAM, cardPassword);

        return doGetRequestJson(jsonObj.toString(), CARDS_RESOURCE
                + externalCardId + VALIDATE_PASSWORD_RESOURCE);
    }

    public void blockcardByIncorrectPassword(String externalCardId) {
        int numAttempts = 0;
        do {
            AppiumDriverManager.shared().setResponse(validateCardPassword(externalCardId, "9999"));

            numAttempts++;
        }

        while (AppiumDriverManager.shared().getResponse().statusCode() == MathUtil.TWO_HUNDRED
                && numAttempts < numberOfAttempts);
    }
}
