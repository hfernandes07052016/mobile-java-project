package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OrbiTermsAndConditionsScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Termos de Condições de uso do App Orbi Bank'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Termos de Condições de uso do App Orbi Bank\")")
    private MobileElement termsOrbiBank;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Termo de Condições de Uso da Conta'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Termo de Condições de Uso da Conta\")")
    private MobileElement termsConditonsUseAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Termos de Uso do Programa de Benefícios Estilo Orbi'")
    @AndroidFindBy(uiAutomator = "new UiSelector()"
            + ".textContains(\"Termos de Uso do Programa de Benefícios Estilo Orbi\")")
    private MobileElement termsEstiloOrbiUsage;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Política de Privacidade e de Proteção de Dados Pessoais'")
    @AndroidFindBy(uiAutomator = "new UiSelector()"
            + ".textContains(\"Política de Privacidade e de Proteção de Dados Pessoais\")")
    private MobileElement privacyTermsOfAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ir para próximo termo'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Ir para próximo termo\")")
    private MobileElement nextTerm;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ir para final do texto'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Ir para o final do texto\")")
    private MobileElement endOfTerm;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Parar'")
    @AndroidFindBy(uiAutomator = "UiSelector().resourceId(\"br.com.realizecfi.orbi.hml:id/toolbar\")"
            + ".childSelector(UiSelector().className(\"android.widget.ImageButton\"))")
    private MobileElement btnCloseButton;

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeSwitch'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odCheckbox")
    private List<MobileElement> switchTerms;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Continuar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_continue")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(accessibility = "Voltar")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnBack;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'antes de prosseguir'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement termsScreen;

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeSwitch'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Li e concordo com todos os termos mencionados acima\")")
    private MobileElement btnReadTerms;

    public boolean validateTermsScreen() throws InterruptedException {
        TimeUnit.SECONDS.sleep(MathUtil.SIX);

        return isElementVisible(termsScreen);
    }

    public void checkAllTermsAbove() {
        btnReadTerms.click();
    }

    public void validateNextTermsAndClickEndOfTerm() {
        try {
            wait.until(ExpectedConditions.visibilityOf(privacyTermsOfAccount));
        } catch (TimeoutException e) {
            wait.until(ExpectedConditions.visibilityOf(termsOrbiBank));
        }
    }

    public void validateTheBtnContinueIsDisabled() {
        assertFalse(!btnContinue.isEnabled());
    }

    public boolean validateTerms() {
        List<MobileElement> el = List.of(privacyTermsOfAccount, termsOrbiBank,
                termsConditonsUseAccount, termsEstiloOrbiUsage);
        for (int i = 0; i < el.size(); i++) {
            if (!isElementVisible(el.get(i), 1)) {
                return false;
            }
        }

        return true;
    }

    public void switchBtnTerms() {
        for (MobileElement element : switchTerms) {
            element.click();
        }
    }

    public boolean validateSwitchBtnTermsNotSelected() {
        try {
            return isNotSelected(switchTerms.get(0)) && isNotSelected(switchTerms.get(1));
        } catch (IndexOutOfBoundsException e) {
            return isNotSelected(switchTerms.get(0));
        }
    }

    public void switchBtnTermsIos() {
        switchTerms.get(0).click();
    }

    public void switchOrbiBankTerms() {
        switchTerms.get(0).click();
    }

    public void clickOnTheBtnContinue() {
        tapOn(btnContinue);
    }

    public void validateBackAndContinueButton() {
        assertTrue(isDisplayed(btnBack));
        assertTrue(isDisplayed(btnContinue));
    }

    public void backToCpfScreen() {
        btnBack.click();
    }

    public void clickOnTerm(String term) {
        findElementByText(term).click();
    }

    public boolean validateStretchTerm(String stretch) {
        return presenceOfElementByTextContains(stretch);
    }
}
