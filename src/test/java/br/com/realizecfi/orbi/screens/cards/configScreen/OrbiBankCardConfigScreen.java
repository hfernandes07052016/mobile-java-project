package br.com.realizecfi.orbi.screens.cards.configScreen;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class OrbiBankCardConfigScreen extends BaseScreen {

    private static final String FORGOT_PASSWORD_OPTION = "Esqueci minha senha";

    private static final String DUE_DATE_OPTION = "Vencimento da fatura";
    @iOSXCUITFindBy(accessibility = "Configurações Cartão Orbi Bank")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement screenTitle;

    @iOSXCUITFindBy(accessibility = "Esqueci minha senha")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/listConfig")
    private MobileElement configOptionForgotPassword;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
            + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/androidx.recyclerview.widget"
            + ".RecyclerView/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view"
            + ".ViewGroup/android.view.ViewGroup/android.widget.Switch")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"settings.tableView\"]/XCUIElementTypeTable/XCUIElementTypeCell[1]/XCUIElementTypeSwitch")
    private MobileElement btnBlockContactless;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
            + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/androidx.recyclerview.widget"
            + ".RecyclerView/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.Switch")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"settings.tableView\"]/XCUIElementTypeTable/XCUIElementTypeCell[2]/XCUIElementTypeSwitch")
    private MobileElement btnBlockTempPhysicalMultApp;

    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget"
            + ".FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android"
            + ".widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[2]/android.widget.FrameLayout/"
            + "android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.Switch")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"settings.tableView\"]/XCUIElementTypeTable/XCUIElementTypeCell[3]/XCUIElementTypeSwitch")
    private MobileElement btnTravelWarning;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ativar\")")
    private MobileElement btnAtive;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Desativar\")")
    private MobileElement btnDesative;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.secondaryButton'")
    private MobileElement btnActionBottom;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    private MobileElement titleModalConfigAtiveDesative;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    private MobileElement messageModalConfigAtiveDesative;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='odLabel.regular12'])[4]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'DIA')]")
    private MobileElement dueDateText;

    public void waitScreenLoad() {
        waitUntilElementIsVisible(screenTitle);
    }

    public Boolean isForgotPasswordOptionDisplayed() {
        return configOptionForgotPassword.isDisplayed();
    }

    public Boolean isConfigOptionByNameDisplayed(String configOptionName) {
        return findElementByText(configOptionName).isDisplayed();
    }

    public String getForgotPasswordOptionText() {
        return configOptionForgotPassword.getText();
    }

    public String getTitleModalAtiveDesativeText() {
        return titleModalConfigAtiveDesative.getText();
    }

    public String getMessageModalAtiveDesativeText() {
        return messageModalConfigAtiveDesative.getText();
    }

    public void clickConfigurationOption(String configOption) throws Exception {
        if (configOption.equals(FORGOT_PASSWORD_OPTION)) {
            findElementByText(configOption).click();
        } else if (configOption.equals(DUE_DATE_OPTION)) {
            findElementByText(configOption).click();
        } else {
            throw new Exception("Informar opcao correta");
        }
    }

    public void clickSwitchBlockContactless() {
        btnBlockContactless.click();
    }

    public void clickSwitchBlockTempPhysicalMultApp() {
        waitUntilElementIsVisible(btnBlockTempPhysicalMultApp);
        btnBlockTempPhysicalMultApp.click();
    }

    public void clickSwitchTravelWarning() {
        waitUntilElementIsVisible(btnTravelWarning);
        btnTravelWarning.click();
    }

    public void clickAtiveAndDesativeConfig() {
        waitUntilElementIsVisible(btnActionBottom);
        btnActionBottom.click();
    }

    public Boolean isDueDateDisplayed() {
        return dueDateText.isEnabled();
    }

    public String getDueDateText() {
        waitScreenLoad();

        return dueDateText.getText();
    }
}
