package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class LimitAvailableScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "labelDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/titleLimitAvailable")
    private MobileElement txtTitleLimitAvailable;

    @iOSXCUITFindBy(accessibility = "labelAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/valueLimitAvailable")
    private MobileElement txtValueLimitAvailable;

    @iOSXCUITFindBy(accessibility = "labelTotalLimitTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/titleLimitTotal")
    private MobileElement txtTitleLimitTotal;

    @iOSXCUITFindBy(accessibility = "labelTotalLimitAmount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/valueLimitTotal")
    private MobileElement txtValueLimitTotal;

    public LimitAvailableScreen() {
    }

    public void waitLoadScreen() {
        waitUntilElementIsVisible(txtTitleLimitAvailable);
        waitUntilElementIsVisible(txtTitleLimitTotal);
    }

    public void validateLimitAvailableScreen() {
        waitLoadScreen();
        Assert.assertTrue(txtTitleLimitAvailable.isDisplayed());
        Assert.assertTrue(txtValueLimitAvailable.isDisplayed());
        Assert.assertTrue(txtTitleLimitTotal.isDisplayed());
        Assert.assertTrue(txtValueLimitTotal.isDisplayed());
    }

    public String getTitleLimitAvailable() {
        waitLoadScreen();

        return txtTitleLimitAvailable.getText();
    }

    public String getValueLimitAvailable() {
        waitLoadScreen();

        return formatFrontendStringValue(txtValueLimitAvailable.getText());
    }

    public String getTitleLimitTotal() {
        waitLoadScreen();

        return txtTitleLimitTotal.getText();
    }

    public String getValueLimitTotal() {
        waitLoadScreen();

        return formatFrontendStringValue(txtValueLimitTotal.getText());
    }
}
