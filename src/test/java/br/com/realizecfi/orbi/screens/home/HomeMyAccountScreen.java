package br.com.realizecfi.orbi.screens.home;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class HomeMyAccountScreen extends BaseScreen {

    @iOSXCUITFindBy(accessibility = "account_name")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvName")
    private MobileElement lbName;

    @iOSXCUITFindBy(accessibility = "account_agency")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBranch")
    private MobileElement lbBranch;

    @iOSXCUITFindBy(accessibility = "account_account_Number")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvAccount")
    private MobileElement lbAccount;

    @iOSXCUITFindBy(accessibility = "account_bank")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBank")
    private MobileElement lbBank;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Meu Orbi'")
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'id/toolbar')]/android.widget.TextView")
    private MobileElement lbtitleAccountHome;

    @AndroidFindBy(xpath = "br.com.realizecfi.orbi.hml:id/ivUserPicture")
    private MobileElement lbPicture;

    @iOSXCUITFindBy(accessibility = "account_share_data_info")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btShare")
    private MobileElement btnShare;

    @AndroidFindBy(id = "android:id/content_preview_text")
    private MobileElement lbTextShare;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Sair do app'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement btnLogoutConfirm;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Você sempre poderá entrar novamente.'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement lbMessageLogout;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Sair do aplicativo\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement btnLogout;

    @iOSXCUITFindBy(accessibility = "Voltar")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnReturn;

    @iOSXCUITFindBy(accessibility = "Informe de rendimentos")
    @AndroidFindBy(xpath = "//*[@text='Informe de rendimentos']")
    private MobileElement btnIncomeReport;

    @iOSXCUITFindBy(accessibility = "odIconViewicnNotification")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/img_icon")
    private MobileElement notificationIcon;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Notificações'")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Notificações\")")
    private MobileElement btnNotification;

    public void clickOnReturn() {
        btnReturn.click();
    }

    public void clickOnBtnShare() {
        btnShare.click();
    }

    public void clickOnLogoutConfirm() {
        btnLogoutConfirm.click();
    }

    public void clickOnLogout() {
        if (System.getProperty("platformName").equals("Android")) {
            findElementByText("Sair do aplicativo").click();
        } else {
            btnLogout.click();
        }
    }

    public void validateTextShare(String text) {
        String lbText = lbTextShare.getText();
        String lbTextString = lbText.replaceAll("\n", " ");
        Assert.assertEquals(text, lbTextString);
    }

    public void validatePersonAccountHomeData(String name, String branch, String account, String bank) {
        Assert.assertEquals(name, lbName.getText());
        Assert.assertEquals(branch, lbBranch.getText());
        Assert.assertEquals(account, lbAccount.getText());
        Assert.assertEquals(bank, lbBank.getText());
    }

    public String validateTitleMyAccountHome() {
        waitUntilElementIsVisible(lbtitleAccountHome);

        return lbtitleAccountHome.getText();
    }

    public String validateMessageLogout() {
        waitUntilElementIsVisible(lbMessageLogout);

        return lbMessageLogout.getText();
    }

    public void clickOnInformeDeRendimentos() {
        btnIncomeReport.click();
    }

    public void clickOnNotification() {
        waitUntilElementIsVisible(notificationIcon);
        btnNotification.click();
    }
}
