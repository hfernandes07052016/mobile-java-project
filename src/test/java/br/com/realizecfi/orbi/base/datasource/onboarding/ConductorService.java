package br.com.realizecfi.orbi.base.datasource.onboarding;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.FileUtil;
import br.com.realizecfi.orbi.base.util.PersonUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

public class ConductorService extends BaseService {
    public static PersonUtil personUtil;
    private static final String ID_PESSOA = "idPessoa";
    private static final String STATE = "state";
    private static final String CITY = "city";
    private static final String ID = "id";
    private static final Integer ID_ORIGEM_COMERCIAL = 5;
    private static final Integer ACCOUNT_PRODUCT_ID = 3;
    private static final String URL_CARTOES = "cartoes/";

    PropertiesUtil propertiesUtil;
    FileUtil fileUtil;

    public ConductorService() {
        propertiesUtil = new PropertiesUtil();
        fileUtil = new FileUtil();
        personUtil = new PersonUtil();
        getAuthenticateToTheConductorAPI();
    }

    public PersonUtil getPerson() {
        return personUtil;
    }

    public void getAuthenticateToTheConductorAPI() {
        RestAssured.baseURI = propertiesUtil.getPropertyByName("authentication.conductor.url");

        RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
        reqBuilder.addHeader(
                "access_token", propertiesUtil.getPropertyByNameBase64("authentication.conductor.accessToken"));
        reqBuilder.addHeader(
                "client_id", propertiesUtil.getPropertyByNameBase64("authentication.conductor.clientId"));
        AppiumDriverManager.shared().setRequest(reqBuilder.build());
    }

    public Response createPerson() {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put("nome", personUtil.getName());
        queryParams.put("tipo", "PF");
        queryParams.put("dataNascimento", personUtil.getBirthDate());
        queryParams.put("cpf", personUtil.getCpf());
        queryParams.put("numeroIdentidade", personUtil.getRg());
        queryParams.put("orgaoExpedidorIdentidade", "SSP");
        queryParams.put("dataEmissaoIdentidade", personUtil.getIdentityIssuanceDate());

        return doPostRequestQuery(queryParams, "/pessoas");
    }

    public Response createPersonDetail(int idPerson) {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put(ID_PESSOA, idPerson);
        queryParams.put("nomeMae", personUtil.getMother());
        queryParams.put("email", personUtil.getEmail());
        queryParams.put("idNaturezaOcupacao", personUtil.getIdOccupationConductor());
        queryParams.put("patrimonioTotal", personUtil.getRangePropertyValue());
        queryParams.put("naturalidadeCidade", personUtil.getAddress().get(CITY));
        queryParams.put("naturalidadeEstado", personUtil.getAddress().get(STATE));
        queryParams.put("salario", personUtil.getRangeIncomeValue());

        return doPostRequestQuery(queryParams, "/pessoas-detalhes");
    }

    public Response createPersonAddress(int idPerson) {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put(ID_PESSOA, idPerson);
        queryParams.put("idTipoEndereco", 2);
        queryParams.put("cep", personUtil.getAddress().get("zipCode"));
        queryParams.put("logradouro", personUtil.getAddress().get("street"));
        queryParams.put("numero", personUtil.getAddress().get("number"));
        queryParams.put("complemento", personUtil.getAddress().get("complement"));
        queryParams.put("bairro", personUtil.getAddress().get("neighborhood"));
        queryParams.put("cidade", personUtil.getAddress().get(CITY));
        queryParams.put("uf", personUtil.getAddress().get(STATE));
        queryParams.put("pais", "BR");
        queryParams.put("flagCorrespondencia", true);

        return doPostRequestQuery(queryParams, "/enderecos");
    }

    public Response createPersonPhone(int idPerson, int idTypePhone) {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put("idTipoTelefone", idTypePhone);
        queryParams.put(ID_PESSOA, idPerson);
        queryParams.put("ddd", "053");
        queryParams.put("telefone", personUtil.getCellPhone());

        return doPostRequestQuery(queryParams, "/telefones");
    }

    public Response createAccountByProductId(int productId) {
        int idPerson = createPerson().then().statusCode(HttpStatus.SC_OK).extract().path(ID);
        createPersonDetail(idPerson).then().statusCode(HttpStatus.SC_OK);
        int personAddressId = createPersonAddress(idPerson).then().statusCode(HttpStatus.SC_OK).extract().path(ID);
        createPersonPhone(idPerson, Integer.parseInt("18")).then().statusCode(HttpStatus.SC_OK);

        JSONObject requestBody = new JSONObject();
        requestBody.put(ID_PESSOA, idPerson);
        requestBody.put("idOrigemComercial", ID_ORIGEM_COMERCIAL);
        requestBody.put("idProduto", productId);
        requestBody.put("diaVencimento", Integer.parseInt("15"));
        requestBody.put("valorRenda", Integer.parseInt("3400"));
        requestBody.put("canalEntrada", "hml");
        requestBody.put("valorPontuacao", 0);
        requestBody.put("idEnderecoCorrespondencia", personAddressId);
        requestBody.put("limiteGlobal", Integer.parseInt("1000"));
        requestBody.put("limiteMaximo", Integer.parseInt("999"));
        requestBody.put("limiteParcelas", Integer.parseInt("500"));
        requestBody.put("limiteConsignado", 0);
        requestBody.put("flagFaturaPorEmail", 1);
        requestBody.put("idPromotorVenda", 0);
        requestBody.put("idStatusConta", 0);

        return doPostRequestJson(requestBody.toString(), "/contas");
    }

    public Response getAccountInfoBy(String idPerson) {
        return doGetRequestOneAttribute("/contas/?idPessoa={cpf}", idPerson);
    }

    public Response createMyCard(String personId, String accountId, String flagId) {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put("idBandeira", flagId);

        return doPostRequestQuery(
                queryParams, "/contas/" + accountId + "/pessoas/" + personId + "/gerar-cartao");
    }

    public Response createAccountFromScratch() {
        //createAccountByProductId(4);
        String personId = createAccountByProductId(Integer.parseInt("4")).getBody().jsonPath().getString(ID_PESSOA);

        return getAccountInfoBy(personId);
    }

    public void updateCardStatus(String cardStatus, String cardID) {
        Map<String, Object> queryParams = new LinkedHashMap();
        queryParams.put(ID, cardStatus);

        doPostRequestMap(queryParams, URL_CARTOES + cardID + "/alterar-estagio")
                .then().statusCode(HttpStatus.SC_OK);
    }

    public void unlockCard(String cardID) {
        doPostRequestNoPayload(URL_CARTOES + cardID + "/desbloquear").then().statusCode(HttpStatus.SC_OK);
    }

    public void createCdtAccountAndMyCard() {
        Response resp = createAccountByProductId(ACCOUNT_PRODUCT_ID);
        String personId = resp.getBody().jsonPath().getString(ID_PESSOA);
        String accountId = resp.getBody().jsonPath().getString(ID);

        Response respCard = createMyCard(personId, accountId, "2");
        respCard.then().statusCode(HttpStatus.SC_OK);
        String idCard = respCard.then().extract().path("idCartao").toString();
        updateCardStatus("5", idCard);
        unlockCard(idCard);
    }
}
