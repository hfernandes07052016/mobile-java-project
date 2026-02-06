package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class RemuneratedAccountNoticeScreen extends BaseScreen {
    private static final String ACCOUNT_INFORMATION_TERMS = "Atualizamos os termos";

    @iOSXCUITFindBy(id = "odLabel.regular20")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtToolBar;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonOkGotIt")
    private MobileElement btnAccountIncomeOk;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"É seguro e gratuito\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/contentList_tvTitle")
    private MobileElement lbSafeAndFree;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Melhor que a poupança\"`]")
    private MobileElement lbBetherThanSavings;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Sempre disponível\"`]")
    private MobileElement lbAlwaysAvailable;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeImage[`name == \"odIconViewicnAlertSuccess\"`]/XCUIElementTypeOther")
    private MobileElement icnAlertSucess;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeImage[`name == \"odIconViewicnSendMoney\"`]/XCUIElementTypeOther")
    private MobileElement icnSendMoney;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeImage[`name == \"odIconViewicnMoneyWithdraw\"`]/XCUIElementTypeOther")
    private MobileElement icnMoneyWithDraw;

    public void accountIncomeInformationScreen() {
        waitUntilElementIsVisible(txtToolBar);

        if (presenceOfElementByTextContains(ACCOUNT_INFORMATION_TERMS)) {
            btnAccountIncomeOk.click();
        }
    }

    public String getLblSafeAndFree() {
        waitUntilElementIsVisible(lbSafeAndFree);

        return lbSafeAndFree.getText();
    }

    public String getLblBetherThanSavings() {
        waitUntilElementIsVisible(lbBetherThanSavings);

        return lbBetherThanSavings.getText();
    }

    public String getLblAlwaysAvailable() {
        waitUntilElementIsVisible(lbAlwaysAvailable);

        return lbAlwaysAvailable.getText();
    }

    public void verifyIconAlertSucess() {
        waitUntilElementIsVisible(icnAlertSucess);
    }

    public void verifyIconSendMoney() {
        waitUntilElementIsVisible(icnSendMoney);
    }

    public void verifyIconMoneyWithDraw() {
        waitUntilElementIsVisible(icnMoneyWithDraw);
    }
}
