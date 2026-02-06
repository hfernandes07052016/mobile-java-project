package br.com.realizecfi.orbi.screens.beneficios;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class CashbackDaContaScreen extends BaseScreen {

    //CASHBACÔMETRO
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement txtHeaderCashbackometro;

    //Valor exibido dos últimos 12 meses
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvAnnualSumCashbackometro")
    private MobileElement txtAnnualSumCashbackometro;

    //Texto: Recebidos últimos 12 meses
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvAnnualSumLabel")
    private MobileElement txtAnnualSumLabel;

    //Valor exibido total
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTotalSumCashbackometro")
    private MobileElement txtTotalSumCashbackometro;

    //Texto: Recebidos até hoje
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTotalSumLabel")
    private MobileElement txtTotalSumLabel;

    //Texto: Aguardando liberação
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPendingAmountCashbackometro")
    private MobileElement txtPendingAmountCashbackometro;

    //Nome do Parceiro
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement txtTitlePartner;

    //Descrição (Data e Valores)
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/helper")
    private MobileElement txtDescriptionValue;

    //Botão Ver Todos
    @iOSXCUITFindBy(id = "ver todos")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPendingStatement")
    private MobileElement bntSeeAll;

    //Header Lista Aguardando Liberação
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Aguardando liberação\"`]")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/"
           + "android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
           + "android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.ScrollView/"
           + "android.view.ViewGroup/android.view.ViewGroup/android.widget.TextView\n")
    private MobileElement txtHeaderWaitingCashback;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"verical.item.labelTitle\"])[1]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement txtCashbackPartnerWaiting;

    //Extrato de cashback
    @iOSXCUITFindBy (accessibility = "OCBCardCashbackStatementView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/clOpenCashbackStatement")
    private MobileElement bntCashbackExtract;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Extrato de Cashbacks recebidos\"`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvStatementTitle")
    private MobileElement txtReceivedExtractCashback;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == \"OCBCashbackStatementDetailView\"`]/"
            + "XCUIElementTypeTable/XCUIElementTypeCell[36]/XCUIElementTypeOther/XCUIElementTypeOther")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cstRowLayout")
    private MobileElement txtExtractPartner;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(txtHeaderCashbackometro);
    }

    public void waitLoadScreenExtract() {
        waitUntilElementIsVisible(txtReceivedExtractCashback);
    }

    public boolean isTxtHeaderCashbackometroDisplayed() {
        waitLoadScreen();

        return txtHeaderCashbackometro.isDisplayed();
    }

    public boolean isTxtAnnualSumCashbackometroDisplayed() {
        waitLoadScreen();

        return txtAnnualSumCashbackometro.isDisplayed();
    }

    public boolean isTxtAnnualSumLabelDisplayed() {
        waitLoadScreen();

        return txtAnnualSumLabel.isDisplayed();
    }

    public boolean isTxtTotalSumCashbackometroDisplayed() {
        waitLoadScreen();

        return txtTotalSumCashbackometro.isDisplayed();
    }

    public boolean isTxtTotalSumLabelDisplayed() {
        waitLoadScreen();

        return txtTotalSumLabel.isDisplayed();
    }

    public boolean isTxtPendingAmountCashbackometroDisplayed() {
        waitLoadScreen();

        return txtPendingAmountCashbackometro.isDisplayed();
    }

    public boolean isTxtTitlePartnerDisplayed() {
        waitLoadScreen();

        return txtTitlePartner.isDisplayed();
    }

    public boolean isTxtDescriptionValueDisplayed() {
        waitLoadScreen();

        return txtDescriptionValue.isDisplayed();
    }

    public void clickOnSeeAll() {
        bntSeeAll.click();
    }

    public boolean isTxtHeaderWaitingCashbackDisplayed() {
        waitLoadScreen();

        return txtHeaderCashbackometro.isDisplayed();
    }

    public boolean isTxtCashbackPartnerWaiting() {
        waitLoadScreen();

        return txtCashbackPartnerWaiting.isDisplayed();
    }

    public void clickOnCashbackExtract() {
        if (System.getProperty("platformName").equals("iOS")) {
            bntCashbackExtract.click();
        } else {
            scrollToElementyById("br.com.realizecfi.orbi.hml:id/clOpenCashbackStatement");
            bntCashbackExtract.click();
        }
    }

    public boolean isTxtReceivedExtractCashback() {
        waitLoadScreenExtract();

        return txtReceivedExtractCashback.isDisplayed();
    }

    public boolean isTxtExtractPartner() {
        waitLoadScreenExtract();

        return txtExtractPartner.isDisplayed();
    }
}
