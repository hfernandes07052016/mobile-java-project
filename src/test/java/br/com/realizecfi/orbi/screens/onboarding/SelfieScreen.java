package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SelfieScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "Voltar")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnBack;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Sim'")
    private MobileElement btnSim;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Parar'")
    @AndroidFindBy(uiAutomator = "UiSelector().resourceId(\"br.com.realizecfi.orbi.hml:id/toolbar\")"
            + ".childSelector(UiSelector().className(\"android.widget.ImageButton\"))")
    private MobileElement btnCloseButton;

    @iOSXCUITFindBy(accessibility = "top_label")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_selfie")
    private MobileElement lbSelfie;

    @iOSXCUITFindBy(accessibility = "next_button")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_selfie")
    private MobileElement btnProximo;

    @iOSXCUITFindBy(iOSNsPredicate = "name = 'Tirar minha foto'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_selfie")
    private MobileElement btnTakeMyPicture;

    @iOSXCUITFindBy(accessibility = "Ok")
    private MobileElement btnOk;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_liked_it")
    private MobileElement btnLikedIt;

    @iOSXCUITFindBy(accessibility = "Voltar")
    @AndroidFindBy(uiAutomator = "UiSelector().resourceId(\"br.com.realizecfi.orbi.hml:id/toolbar\")"
            + ".childSelector(UiSelector().className(\"android.widget.ImageButton\"))")
    private MobileElement backButton;

    public void takeSelfie() {
        wait.until(ExpectedConditions.visibilityOf(lbSelfie));
        btnTakeMyPicture.click();
    }

    public void validateSelfieScreen() {
        wait.until(ExpectedConditions.visibilityOf(lbSelfie));
    }

    public void clickCloseButton() {
        btnCloseButton.click();
    }

    public void clickBtnSim() {
        btnSim.click();
    }

    public void backButton() {
        backButton.click();
    }
}
