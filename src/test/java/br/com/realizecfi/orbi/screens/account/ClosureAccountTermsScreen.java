package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class ClosureAccountTermsScreen extends BaseScreen {

    private static final String IOS = "iOS";
    private static final String PLATFORM = "platformName";

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Solicito o encerramento'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvClosureTerms")
    private MobileElement txtClosureTerms;

    @iOSXCUITFindBy(accessibility = "switch_accept")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cbClosureTerms")
    private MobileElement checkboxAcceptTerms;

    public boolean isTxtClosureTermsDisplayed() {
        return txtClosureTerms.isDisplayed();
    }

    public Boolean isCheckboxChecked() {
        boolean returnAttribute;

        if (System.getProperty(PLATFORM).equals(IOS)) {
            returnAttribute = Boolean.parseBoolean(checkboxAcceptTerms.getAttribute("value"));
        } else {
            returnAttribute = Boolean.parseBoolean(checkboxAcceptTerms.getAttribute("checked"));
        }

        return returnAttribute;
    }

    public void setCheckboxEncerramento() {
        waitUntilElementIsClickable(checkboxAcceptTerms);
        checkboxAcceptTerms.click();
    }
}
