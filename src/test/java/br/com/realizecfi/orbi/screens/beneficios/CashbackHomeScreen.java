package br.com.realizecfi.orbi.screens.beneficios;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CashbackHomeScreen extends BaseScreen {

    static final String IOS = "iOS";
    static final String PLATFORM = "platformName";

    @iOSXCUITFindBy(accessibility = "Benefícios")
    @AndroidFindBy(accessibility = "Benefícios")
    private MobileElement bntMenuBenefits;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Fechar\"`]")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Fechar\")")
    private MobileElement bntCloseModal;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Cashbackômetro\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivEmptyCashbackometro")
    private MobileElement txtHeaderCashbackometroHome;

    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Orbi Bank Shop\")")
    private MobileElement bntOrbiBankShop;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvOrbiShopSeeAll")
    private MobileElement bntVerTudoOrbiBankShop;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivOrbiShopBanner")
    private MobileElement bntBannerOrbiBankShop;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvOrbiShopTitle")
    private MobileElement txtOrbiBankShopTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvOrbiShopTitle")
    private MobileElement txtOrbiBankShopDescription;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPendingAmountCashbackometro")
    private MobileElement txtSaldoEmCashback;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvCBPendingHeader")
    private MobileElement txtAwaitingRelease;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvOpenCashbackStatement")
    private MobileElement txtExtractCashback;

    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvNoCashbackHistory")
    private MobileElement txtNoCashbackHistory;

    @iOSXCUITFindBy(accessibility = "Quero entender melhor")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnNeedToKnow")
    private MobileElement bntNeedToKnow;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Ok, entendi\"`]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]/"
            + "android.view.ViewGroup/android.widget.Button")
    private MobileElement bntOKIUnderstood;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Kabum\"`]")
    @AndroidFindBy(accessibility = "\tIcone da loja parceira")
    private MobileElement bntPartnerStoreHome;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Continuar para a loja\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement bntGoPartnerStore;

    @iOSXCUITFindBy(accessibility = "button_see_all_partner_stores")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnAllPartnersStores")
    private MobileElement bntSeeAllPartnerStores;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"de cashback\"`][1]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstPartnerStoreItem")
    private MobileElement bntBiggestPartnerCashback;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Kabum\"`]")
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Orbi Bank Shop\")")
    private MobileElement bntPartnerOrbiShopping;

    @iOSXCUITFindBy(accessibility = "button_check_my_cashback")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement bntCheckMyCashback;

    @iOSXCUITFindBy(accessibility = "Saiba os cashbacks por categoria")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
            + "android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/"
            + "android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
            + "android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]/"
            + "android.view.ViewGroup/android.widget.Button")
    private MobileElement bntCashbackCategorie;

    @iOSXCUITFindBy(accessibility = "OCBVeloeBannerView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/veloeBanner")
    private MobileElement bntBannerVeloe;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Solicitação enviada!\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvHeaderRequestSent")
    private MobileElement txtRequestSend;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Você já possui um cadastro\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvRegisteredHeader")
    private MobileElement txtHaveRegistration;

    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Orbi\")")
    private MobileElement txtBannerEnvironmentBravium;

    @iOSXCUITFindBy(accessibility = "www.veloe.com.br")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvVeloeLink")
    private MobileElement bntSiteVeloe;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement bntCloseCarousel;

    public void clickOnMenuBenefits() {
        waitUntilElementIsClickable(bntMenuBenefits).click();
    }

    public void clickOnCloseModal() {
        bntCloseModal.click();
    }

    public void clickOnMenuOrbiBankShop() {
        waitUntilElementIsClickable(bntOrbiBankShop).click();
    }

    public void clickOnBntVerTudoOrbiBankShop() {
        scrollToElementyById("br.com.realizecfi.orbi.hml:id/tvOrbiShopSeeAll");
        waitUntilElementIsClickable(bntVerTudoOrbiBankShop).click();
    }

    public void clickOnBannerOrbiBankShop() {
        scrollToElementyById("br.com.realizecfi.orbi.hml:id/ivOrbiShopBanner");
        waitUntilElementIsClickable(bntBannerOrbiBankShop).click();
    }

    public void clickOnPartnerStoreHome() {
        bntPartnerStoreHome.click();
    }

    public void clickOnGoPartnerStore() {
        bntGoPartnerStore.click();
    }

    public void clickOnBiggestPartnerCashback() {
        bntBiggestPartnerCashback.click();
    }

    public void clickOnSeeAllPartnerStores() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            bntSeeAllPartnerStores.click();
        } else {
            scrollToElementyById("br.com.realizecfi.orbi.hml:id/btnAllPartnersStores");
            bntSeeAllPartnerStores.click();
        }
    }

    public void clickOnCheckMyCashback() {
        bntCheckMyCashback.click();
    }

    public void clickOnNeedToKnow() {
        bntNeedToKnow.click();
    }

    public void clickOnCashbackCategorie() {
        bntCashbackCategorie.click();
    }

    public void waitLoadScreen() {
        waitUntilElementIsVisible(txtHeaderCashbackometroHome);
    }

    public boolean istxtHeaderCashbackometroHomeDisplayed() {
        waitLoadScreen();

        return txtHeaderCashbackometroHome.isDisplayed();
    }

    public boolean istxtNoCashbackHistoryDisplayed() {
        waitLoadScreen();

        return txtNoCashbackHistory.isDisplayed();
    }

    public boolean istxtSaldoEmCashbackDisplayed() {
        waitLoadScreen();

        return txtSaldoEmCashback.isDisplayed();
    }

    public boolean istxtAwaitingReleaseDisplayed() {
        waitLoadScreen();

        return txtAwaitingRelease.isDisplayed();
    }

    public boolean istxtExtractCashbackDisplayed() {
        waitLoadScreen();

        return txtExtractCashback.isDisplayed();
    }

    public void clickOnBannerVeloe() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            bntBannerVeloe.click();
        } else {
            scrollToElementyById("br.com.realizecfi.orbi.hml:id/veloeBanner");
            bntBannerVeloe.click();
        }
    }

    public boolean isTxtRequestSendDisplayed() {
        txtRequestSend.isDisplayed();

        return txtRequestSend.isDisplayed();
    }

    public void clickOnSiteVeloe() {
        bntSiteVeloe.click();
    }

    public boolean isTxtHaveRegistrationDisplayed() {
        txtHaveRegistration.isDisplayed();

        return txtHaveRegistration.isDisplayed();
    }

    public boolean isTxtBannerEnvBravium() {
        txtBannerEnvironmentBravium.isDisplayed();

        return txtBannerEnvironmentBravium.isDisplayed();
    }

    public void clickOnCarousel() {
        waitUntilElementIsVisible(bntCloseCarousel);
        waitUntilElementIsClickable(bntCloseCarousel).click();
    }
}
