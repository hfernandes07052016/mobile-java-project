package br.com.realizecfi.orbi.screens.home;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomeTermScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termo_de_condicoes_de_uso_da_conta")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Termo de Condições de Uso da Conta\")")
    private MobileElement titleTermOne;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_politica_de_privacidade_e_de_protecao_de_dados_pessoais")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Política de Privacidade e de Proteção de Dados Pessoais\")")
    private MobileElement titleTermTwo;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termos_de_condicoes_de_uso_do_app_orbi_bank")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Termos de Condições de uso do App Orbi Bank\")")
    private MobileElement titleTermThree;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Termos e condições'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Termos e Condições\")")
    private MobileElement lbtitleTerm;

    @iOSXCUITFindBy(accessibility = "Termos e condições")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnReturn;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termo_de_condicoes_de_uso_da_conta_text")
    private MobileElement textBodyTermOne;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_politica_de_privacidade_e_de_protecao_de_dados_pessoais_text")
    private MobileElement textBodyTermTwo;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termos_de_condicoes_de_uso_do_app_orbi_bank_text")
    private MobileElement textBodyTermThree;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termo_de_condicoes_de_uso_da_conta_title")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"TERMO DE CONDIÇÕES DE USO DA CONTA Olá! Tudo bem? Nós somos a Realize, Crédito, Financiamento\")")
    private MobileElement titleOneTermScreen;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_politica_de_privacidade_e_de_protecao_de_dados_pessoais_title")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Política de Privacidade e de Proteção de Dados Pessoais da Realize Crédito, Financiamento e Investimento\")")
    private MobileElement titleTwoTermScreen;

    @iOSXCUITFindBy(accessibility = "terms_conditions_identifier_termos_de_condicoes_de_uso_do_app_orbi_bank_title")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"TERMO DE CONDIÇÕES DE USO DO APLICATIVO E POLÍTICA DE PRIVACIDADE E DE PROTEÇÃO DE DADOS PESSOAIS\")")
    private MobileElement titleThreeTermScreen;

    public void clickOnReturn() {
        btnReturn.click();
    }

    public boolean validateTitleTermHome() {
        return isElementVisible(lbtitleTerm, MathUtil.FIFTEEN);
    }

    public boolean validateTitleOneTerm() {
        waitUntilElementIsVisible(titleOneTermScreen);

        return true;
    }

    public boolean validateTitleTwoTerm() {
        waitUntilElementIsVisible(titleTwoTermScreen);

        return true;
    }

    public boolean validateTitleThreeTerm() {
        waitUntilElementIsVisible(titleThreeTermScreen);

        return true;
    }

    public void clickOnTitleTermOne() {
        titleTermOne.click(); }

    public void clickOnTitleTermTwo() {
        titleTermTwo.click(); }

    public void clickOnTitleTermThree() {
        titleTermThree.click(); }

    public void isHomeScreenValidateTitleTerm() {
        lbtitleTerm.getText(); }
}
