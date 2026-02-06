package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class RegisteredKeyScreen extends BaseScreen {
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'createKeySuccessTitleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement tlSuccess;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvKeyName")
    private MobileElement txTpKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvKeyValue")
    private MobileElement txKeyValue;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvCreateSuccessMessage")
    private MobileElement txSuccess;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnInsertNewKey;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private List<MobileElement> buttonList;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnFinish")
    private MobileElement buttonConclude;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnFinish")
    private MobileElement buttonFinish;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvCreateSuccessMessage")
    private MobileElement lbSuccessMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'createKeySuccessTitleLabel'")
    private MobileElement createKeySuccessTitleLabel;

    public void buttonFinishKey() {
        buttonFinish.click();
    }

    public String getMsgSuccess() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(lbSuccessMessage);

            return tlSuccess.getAttribute("content-desc");
        } else {
            waitUntilElementIsVisible(createKeySuccessTitleLabel);

            return createKeySuccessTitleLabel.getAttribute("value");
        }
    }
}
