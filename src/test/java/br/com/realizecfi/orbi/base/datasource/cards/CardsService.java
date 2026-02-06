package br.com.realizecfi.orbi.base.datasource.cards;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.datasource.BaseService;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class CardsService extends BaseService {

    private static final String RESOURCE_CARDS_BY_TYPE_VIRTUAL_CREDIT = "/v1/card/cards?cardType=VIRTUAL_CREDIT";
    private static final String ORBI_BFF_MOBILE_CARDS_BASEURI = "orbi.bff.mobile.cards.baseURI";
    private static final String RESOURCE_CARDS = "/v1/card/";
    private static final String RESOURCE_CONTROL_SETTINGS = "/control-settings";
    private static final String FILTER_CARD_TYPE = "?cardType=";
    private static final String PAYLOAD_INVOICE_DUE_DATE_FIELD = "invoiceDueDate";

    private static final String PAYLOAD_CONTROL_SETTINGS_CREDIT_CONFIG_ID = "creditConfigId";

    private static final String PAYLOAD_CONTROL_SETTINGS_DEBIT_CONFIG_ID = "debitConfigId";

    private static final String PAYLOAD_CONTROL_SETTINGS_CARD_STATUS = "cardStatus";

    private static final String PAYLOAD_CONTROL_SETTINGS_ALLOW_CONTACTLESS = "allowContactless";

    private static final String PAYLOAD_CONTROL_SETTINGS_ALLOW_PURCHASE = "allowInternationalPurchase";

    public CardsService() {
        propertiesUtil = new PropertiesUtil();
        AppiumDriverManager.shared().setBaseURI(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));
    }

    public Response getHomeCards() {
        return doGetWithoutParameters("/v1/card/home");
    }

    public Response getInvoiceHistory() {
        return doGetWithoutParameters("/v1/card/invoice/history");
    }

    public Response getInstallmentPlans(String invoiceDueDate) {
        return doGetWithoutParameters("v1/card/invoice/" + invoiceDueDate + "/campaign-installment-plans");
    }

    public Response getFutureInvoice() {
        return doGetWithoutParameters("v1/card/invoice/future");
    }

    public Response getCards() {
        return doGetWithoutParameters("/v1/card/cards");
    }

    public Response getCardByCardType(String cardType) {
        return doGetWithoutParameters(RESOURCE_CARDS + FILTER_CARD_TYPE + cardType);
    }

    public Response getControlSettings(String cardId) {
        return doGetWithoutParameters(RESOURCE_CARDS + cardId + RESOURCE_CONTROL_SETTINGS);
    }

    public Response updateControlSettings(String cardId, Integer creditConfigId, Integer debitConfigId, String cardStatus,
                                          Boolean allowContactless, Boolean allowInternationalPurchase) {
        Map<String, Object> params = new HashMap<>();
        params.put(PAYLOAD_CONTROL_SETTINGS_CREDIT_CONFIG_ID, creditConfigId);
        params.put(PAYLOAD_CONTROL_SETTINGS_DEBIT_CONFIG_ID, debitConfigId);
        params.put(PAYLOAD_CONTROL_SETTINGS_CARD_STATUS, cardStatus);
        params.put(PAYLOAD_CONTROL_SETTINGS_ALLOW_CONTACTLESS, allowContactless);
        params.put(PAYLOAD_CONTROL_SETTINGS_ALLOW_PURCHASE, allowInternationalPurchase);

        return doPatchRequestMap(params, RESOURCE_CARDS + cardId + RESOURCE_CONTROL_SETTINGS);
    }

    public Response updateAutomaticLimitIncrease(String value) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("automaticLimitIncrease", value);
        setBaseUri(propertiesUtil.getPropertyByName(ORBI_BFF_MOBILE_CARDS_BASEURI));

        return doPostRequestMap(payload, "/v1/card/account/automatic-limit-consent");
    }

    public Response getVirtualCreditCard() {
        return doGetWithoutParameters(RESOURCE_CARDS_BY_TYPE_VIRTUAL_CREDIT);
    }

    public String getVirtualCardId() {
        AppiumDriverManager.shared().setResponse(getCards());

        return AppiumDriverManager.shared().getResponse().jsonPath().getString("content.id[1]");
    }

    public Response patchUpdateCardStatus(String cardStatus, String cardId) {
        Map<String, String> params = new HashMap<>();
        params.put(PAYLOAD_CONTROL_SETTINGS_CARD_STATUS, cardStatus);

        return doPatchRequestWithQueryParam(params, RESOURCE_CARDS + cardId + "/update-status");
    }

    public Response getCardRealData(String cardId) {
        return doGetWithoutParameters(RESOURCE_CARDS + cardId + "/real-data");
    }

    public Response getInvoiceByDueDate(String invoiceDueDate) {
        Map<String, String> params = new HashMap<>();
        params.put(PAYLOAD_INVOICE_DUE_DATE_FIELD, invoiceDueDate);

        return doGetRequestWithPathParams(params, "/v1/card/invoice/{invoiceDueDate}");
    }

    public Response getPaymentsByInvoiceDueDate(String invoiceDueDate) {
        Map<String, String> params = new HashMap<>();
        params.put(PAYLOAD_INVOICE_DUE_DATE_FIELD, invoiceDueDate);

        return doGetRequestWithPathParams(params, "/v1/card/invoice/{invoiceDueDate}/payments");
    }

    public Response getInvoiceInvoiceSummaryByInvoiceDudeDateBilletId(String invoiceDueDate, String billetId) {
        Map<String, String> params = new HashMap<>();
        params.put(PAYLOAD_INVOICE_DUE_DATE_FIELD, invoiceDueDate);
        params.put("billetId", billetId);

        return doGetRequestWithPathParams(params, "/v1/card/invoice/{invoiceDueDate}/payments/billet/{billetId}");
    }

    public List<BigDecimal> getListBigDecimalValueFromJsonBody(String responseBody, String jsonPath) {
        List<Double> list = JsonPath.read(responseBody, jsonPath);
        List<BigDecimal> bigDecimalList = new LinkedList<>();
        for (Double value : list) {
            bigDecimalList.add(new BigDecimal(value).setScale(2, RoundingMode.HALF_EVEN));
        }

        return bigDecimalList;
    }

    public List<String> getListStringFromJsonBody(String responseBody, String jsonPath) {
        List<String> list = JsonPath.read(responseBody, jsonPath);

        return list;
    }

    public Response createCard(String cardType, String isBlocked) {
        Map header = new LinkedHashMap();
        header.put("transaction-pass", "0001");
        AppiumDriverManager.shared().setHeaders(header);

        return doPostRequestNoPayload("v1/card?cardType=" + cardType + "&isBlocked=" + isBlocked);
    }

    public Response checkPassword(String cardId) {
        return doGetWithoutParameters(RESOURCE_CARDS + cardId + "/password");
    }
}
