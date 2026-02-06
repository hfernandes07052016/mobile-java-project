package br.com.realizecfi.orbi.base.datasource;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.onboarding.ConductorService;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;
import org.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class OrbiKafkaInterfaceService extends BaseService {

    private static final String PATH_KAFKA = "/v1/kafka";

    private static final String FIELD_GROUP_ID = "groupId";
    private static final String FIELD_EVENT_TYPE = "eventType";
    private static final String FIELD_TOPIC = "topic";
    private static final String KAFKA_INTERFACE_BASE_URI = "orbi.kafka.interface.baseURI";

    public OrbiKafkaInterfaceService() throws IOException {
        AppiumDriverManager.shared().setBaseURI(new PropertiesUtil().getPropertyByName(KAFKA_INTERFACE_BASE_URI));
    }

    public Response getKafkaConsumer(String groupId, String topic) {
        AppiumDriverManager.shared().setBaseURI(new PropertiesUtil().getPropertyByName(KAFKA_INTERFACE_BASE_URI));
        Map<String, Object> params = new HashMap<>();
        params.put(FIELD_GROUP_ID, groupId);
        params.put(FIELD_TOPIC, topic);

        return doGetRequestWithListParams(params, PATH_KAFKA);
    }

    public Response postKafkaConsumer(String payload, String eventType, String topic) {
        return doPostRequestMapWithQueryParams(payload, createQueryParams(eventType, topic), PATH_KAFKA);
    }

    public Map<String, String> createQueryParams(String eventType, String topic) {
        Map<String, String> params = new HashMap<>();
        params.put(FIELD_EVENT_TYPE, eventType);
        params.put(FIELD_TOPIC, topic);

        return params;
    }

    public Response insertProposalAnalysis(String status, String eventType, String topic) {
        JSONObject payload = new JSONObject();
        payload.put("proposalNumber", RandomStringUtils.randomNumeric(MathUtil.NINE));
        payload.put("proposalType", "CONTA_DIGITAL_ONLINE");
        payload.put("proposalStatus", status);
        payload.put("source", "APPORBI");
        payload.put("cpf", ConductorService.personUtil.getCpf());

        return postKafkaConsumer(payload.toString(), eventType, topic);
    }
}
