package br.com.realizecfi.orbi.base.datasource.person;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.AuthenticationService;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PersonService extends BaseService {
    private static final String FIND_PERSON = "v1/person";
    private static final String CNPJ_CPF_FIELD = "cpfCnpj";
    private static final String BASE_URI = "orbi.person.manager.baseURI";
    private static final String PERSON_BY_ID_ENDPOINT = "v1/person/id";
    private static final String DOCK_ID = "dockId";

    private AuthenticationService authenticationService;

    public PersonService() {
        propertiesUtil = new PropertiesUtil();
        authenticationService = new AuthenticationService();
        AppiumDriverManager.shared().setRequest(authenticationService.getAccessTokenBackEnd());
    }

    public String findPersonByCPFOrCNPJ(String cpf) {
        Map queryParams = new LinkedHashMap();
        queryParams.put(CNPJ_CPF_FIELD, cpf);

        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));
        Response response = doGetRequestQuery(queryParams, FIND_PERSON);
        response.then().statusCode(HttpStatus.SC_OK);

        return response.then().extract().path("person[0].id").toString();
    }

    public Response getPersonByCpf(String cpf) {
        Map queryParams = new LinkedHashMap();
        queryParams.put(CNPJ_CPF_FIELD, cpf);

        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));

        return doGetRequestQuery(queryParams, FIND_PERSON);
    }

    public List<String> getResponseFieldAsList(String responseField) {
        List<String> stringAsList = new ArrayList<>();
        List<String> lst = List.of(responseField.split("-"));

        for (int i = 0; i < lst.size(); i++) {
            stringAsList.add(lst.get(i).replaceAll("(^\\[|\\]$)", ""));
        }

        return stringAsList;
    }

    public static String getPersonBirthDate() {
        String birthDate = AppiumDriverManager.shared().getResponse().getBody().jsonPath().getString("person.birthDate");

        return birthDate;
    }

    public Map<String, Object> consultPersonPayload(String cpfCnpj, String dockId) {
        Map<String, Object> payload = new LinkedHashMap();

        if (dockId == null) {
            payload.put(CNPJ_CPF_FIELD, cpfCnpj);
        } else if (cpfCnpj == null) {
            payload.put(DOCK_ID, dockId);
        } else {
            payload.put(CNPJ_CPF_FIELD, cpfCnpj);
            payload.put(DOCK_ID, dockId);
        }

        return payload;
    }

    public Response consultPersonById(String cpf) {
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(BASE_URI));

        return doGetRequestQuery(consultPersonPayload(cpf, null), PERSON_BY_ID_ENDPOINT);
    }
}
