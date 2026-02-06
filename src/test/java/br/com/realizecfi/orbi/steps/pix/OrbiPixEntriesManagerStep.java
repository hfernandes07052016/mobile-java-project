package br.com.realizecfi.orbi.steps.pix;

import br.com.realizecfi.orbi.base.datasource.DB.EntriesManagerDB;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import br.com.realizecfi.orbi.screens.pix.KeyCodeTokenScreen;
import br.com.realizecfi.orbi.screens.pix.KeyTokenScreen;
import io.cucumber.java.pt.E;
import java.io.IOException;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;

public class OrbiPixEntriesManagerStep {

    private static final String EMAIL = "EMAIL";

    private static final String BR_CODE = "+55";

    private static final String TOKEN = "Token";

    private static final String IN_COMBINING = "\\p{InCombiningDiacriticalMarks}+";
    KeyCodeTokenScreen keyCodeTokenScreen = new KeyCodeTokenScreen();
    private final KeyTokenScreen keyTokenScreen;
    private final String typeEmail = "E-mail";
    private final String typePhone = "Celular";
    private final String typeNumeroTelefone = "63979743963";
    private final String typeEnderecoEmail = "cobag67222@tipent.com";

    private final PropertiesUtil propertiesUtil;

    public OrbiPixEntriesManagerStep() {
        keyTokenScreen = new KeyTokenScreen();
        propertiesUtil = new PropertiesUtil();
    }

    @E("devo recuperar o token do cliente com {string}")
    public void devoRecuperarTokenDoClienteComChave(String keyType) throws IOException {
        Map<String, Object> testData = new HashMap<>();
        testData.put(typePhone, typeNumeroTelefone);
        testData.put(typeEmail, typeEnderecoEmail);

        String keyValue = "";

        if (typePhone.equals(keyType)) {
            keyValue = BR_CODE + testData.get(typePhone).toString();
        } else if (typeEmail.equals(keyType)) {
            String emailAccent = typeEnderecoEmail;
            String normalized = Normalizer.normalize(emailAccent, Normalizer.Form.NFD);
            String email = normalized.replaceAll(IN_COMBINING, "");
            keyValue = email;
            testData.put(EMAIL, keyValue);
        }

        EntriesManagerDB entriesManagerDb = new EntriesManagerDB();
        Integer token = entriesManagerDb.getToken(keyValue);
        testData.put(TOKEN, token);

        keyCodeTokenScreen.validateKeyCodeToken(testData);
        keyTokenScreen.clickButtonConfirmToken();
    }

    @E("devo recuperar o token do cliente com {string} e {string}")
    public void devoRecuperarTokenDoClienteComChaveTipoChave(String keyType, String valueKey) throws IOException {
        String aux = propertiesUtil.getPropertyByName(valueKey);
        System.out.println("VALOR DA VARIAVEL PROP " + aux);

        Map<String, Object> testData = new HashMap<>();
        testData.put(typePhone, aux);
        testData.put(typeEmail, aux);

        String keyValue = "";

        if (typePhone.equals(keyType)) {
            keyValue = BR_CODE + testData.get(typePhone).toString();
        } else if (typeEmail.equals(keyType)) {
            String emailAccent = aux;
            String normalized = Normalizer.normalize(emailAccent, Normalizer.Form.NFD);
            String email = normalized.replaceAll(IN_COMBINING, "");
            keyValue = email;
            System.out.println("KEY VALUE = " + keyValue);
            testData.put(EMAIL, keyValue);
        }

        EntriesManagerDB entriesManagerDb = new EntriesManagerDB();
        Integer token = entriesManagerDb.getToken(keyValue);
        testData.put(TOKEN, token);

        keyCodeTokenScreen.validateKeyCodeToken(testData);
        keyTokenScreen.clickButtonConfirmToken();
    }
}
