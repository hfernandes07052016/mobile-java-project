package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class GeoLocationScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Acesso à localização'")
    @AndroidFindBy(accessibility = "Acesso à localização")
    private MobileElement lbTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_password_subtitle")
    private MobileElement lbGeoLocSubTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Allow Once'")
    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
    private MobileElement btnAlllowPermission;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odButon.primary'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Permitir acesso\")")
    private MobileElement btnPermitirAcesso;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odButon.secondary'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Não permitir\")")
    private MobileElement btnNaoPermitir;

    public boolean validateGeoLocationScreen() {
        return isElementVisible(lbTitle);
    }

    public void clickTheDenyButton() {
        btnNaoPermitir.click();
    }

    public void clickTheAllowButton() {
        btnPermitirAcesso.click();
        btnAlllowPermission.click();
    }

    public String validateSubTitleMessage() {
        String text = lbGeoLocSubTitle.getText();

        return text;
    }
}
