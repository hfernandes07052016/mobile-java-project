package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.datasource.DB.EntriesManagerDB;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.io.IOException;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;

public class MyKeysScreen extends BaseScreen {
    private static final String EMAIL = "EMAIL";
    private static final String TOKEN = "Token";

    private final String typeEmail = "E-mail";
    private final String typePhone = "Celular";

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Cadastrar chave Pix'")
    @AndroidFindBy(xpath = "//*[@text='Cadastrar chave Pix']")
    private MobileElement buttonRegisteredKey;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Cadastrar nova chave'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonRegisterNewKey;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Pix'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnBackMenuPix;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Reivindicar posse'")
    @AndroidFindBy(xpath = "//*[@text='Reivindicar posse']")
    private MobileElement claimBtn;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Solicitação enviada'")
    @AndroidFindBy(xpath = "//*[@text='Reivindicar posse']")
    private MobileElement claimSucessMsg;

    @iOSXCUITFindBy(iOSNsPredicate = "class == 'Reivindicar posse'")
    @AndroidFindBy(xpath = "//*[@text='Solicitação enviada']")
    private MobileElement closeModalClaim;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ok, entendido'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement clickOkGotIt;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Estou ciente, quero avançar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonIKnow;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular14'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odEmptyState_tvState")
    private MobileElement notHaveKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement validateTypeKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvChoosePixTitle")
    private MobileElement validatePixTitle;

    @AndroidFindBy(xpath = "//*[@class='android.widget.ImageButton']")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'claimKeySuccessCloseButton'")
    private MobileElement closeClaimSucess;

    public String validatePixTitleMyKey() {
        return validatePixTitle.getText();
    }

    public void clickButtonRegisteredKey() {
        clickOkGotIt();
        waitUntilElementIsClickable(buttonRegisteredKey);
        buttonRegisteredKey.click();
    }

    public void clickButtonIKnow() {
        waitUntilElementIsVisible(buttonIKnow);
        buttonIKnow.click();
    }

    public void clickOkGotIt() {
        waitUntilElementIsVisible(clickOkGotIt);
        clickOkGotIt.click();
    }

    public String validateListKey(String tipoChave) {
        return validateTypeKey.getText();
    }

    public String validateMgsNotHaveKey() {
        waitUntilElementIsVisible(notHaveKey);
        waitUntilElementIsClickable(notHaveKey);

        if (platformNameIsAndroid()) {
            return notHaveKey.getText();
        } else {
            return notHaveKey.getAttribute("value");
        }
    }

    public String devoRetornarTokenDoClienteComChave(String keyType, String pixKeyValue) throws IOException {
        Map<String, Object> testData = new HashMap<>();
        testData.put(typePhone, pixKeyValue);
        testData.put(typeEmail, pixKeyValue);

        String keyValue = "";

        if (typePhone.equals(keyType)) {
            keyValue = "+55" + testData.get(typePhone).toString();
        } else if (typeEmail.equals(keyType)) {
            String emailAccent = pixKeyValue;
            String normalized = Normalizer.normalize(emailAccent, Normalizer.Form.NFD);
            String email = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
            keyValue = email;
            testData.put(EMAIL, keyValue);
        }

        EntriesManagerDB entriesManagerDb = new EntriesManagerDB();
        Integer token = entriesManagerDb.getToken(keyValue);
        testData.put(TOKEN, token);

        return testData.get(TOKEN).toString();
    }

    public void clickClaimBtn() {
        waitUntilElementIsVisible(claimBtn);
        claimBtn.click();
    }

    public void verifyClaimBtn() {
        waitUntilElementIsVisible(claimBtn);
    }

    public void fechoModalSolicitacaoReivi() {
        claimSucessMsg.click();
        waitUntilElementIsVisible(buttonRegisterNewKey);
    }

    public void validateClaimSucessMsg() {
        waitUntilElementIsVisible(claimSucessMsg);
    }

    public void backMenuPix() {
        btnBackMenuPix.click();
    }

    public void waitBtnBackMenuPix() {
        waitUntilElementIsVisible(btnBackMenuPix);
    }
}
