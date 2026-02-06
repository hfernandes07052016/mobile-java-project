package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class RecentContractsScreen extends BaseScreen {

    @iOSXCUITFindBy(className = "odLabel.bold16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_withdraw_value")
    private MobileElement withdrawValue;

    @iOSXCUITFindBy(className = "odLabel.regular12")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_withdraw_date")
    private MobileElement withdrawDate;

    @iOSXCUITFindBy(className = "odLabel.regular14")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ll_date_and_status")
    private MobileElement dateAndStatus;

    public Boolean isWithdrawValue() {
        waitUntilElementIsVisible(withdrawValue);

        return withdrawValue.isDisplayed();
    }

    public Boolean isWithdrawDate() {
        waitUntilElementIsVisible(withdrawDate);

        return withdrawDate.isDisplayed();
    }

    public Boolean isDateAndStatus() {
        waitUntilElementIsVisible(dateAndStatus);

        return dateAndStatus.isDisplayed();
    }
}
