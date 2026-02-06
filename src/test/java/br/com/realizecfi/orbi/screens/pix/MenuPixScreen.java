package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class MenuPixScreen extends BaseScreen {
    public final String pagar = "Pagar";
    //HOME
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Pix'")
    @AndroidFindBy(xpath = "//*[@text='Pix']")
    private MobileElement bntMenuPix;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement onboardingTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement firstBtnProximo;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement lbMinhasChaves;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_title")
    private MobileElement lbTitlePix; //o que gostaria de fazer

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_description")
    private MobileElement lbDescriptionMenuPix;

    @AndroidFindBy(xpath = "br.com.realizecfi.orbi.hml:id/verticalMenuIconPay")
    private MobileElement btnPagar;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemTransferlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconTransfer")
    private MobileElement btnTransferir;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemCopyPastelabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconCopyPaste")
    private MobileElement btnCopiaCola;

    @AndroidFindBy(xpath = "br.com.realizecfi.orbi.hml:id/verticalMenuIconMyKeys")
    private MobileElement bntMinhasChaves;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemMyLimitslabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconLimits")
    private MobileElement btnLimites;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemReportProblemlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconReport")
    private MobileElement buttonIconReport;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnTirarMinhaFoto;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
    private MobileElement btnAndroidPhoto;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnContinuarOtp;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/description")
    private MobileElement btnCpf;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvCreateSuccessMessage")
    private MobileElement lbSucesso;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnSairDoApp;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Próximo'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonNextStep")
    private MobileElement btnProximo;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'É pra já! Cadastrar chaves'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonGoToMyKeys")
    private MobileElement btnEpraJaCadastrarChave;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Ok, entendido'")
    @AndroidFindBy(xpath = "//*[@text='Ok, entendido']")
    private MobileElement btnOkEntendi;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Pix'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtTitleFeatureCarousel")
    private MobileElement botaoPix;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Minhas chaves'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconMyKeys")
    private MobileElement btnMinhasChaves;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odButon.close'")
    @AndroidFindBy(className = "android.widget.ImageButton" + "")
    private MobileElement btnVoltar;

    public boolean validateBtnPix() {
        return isElementVisible(botaoPix);
    }

    public void clickOnMenuMinhasChaves() {
        waitUntilElementIsVisible(btnMinhasChaves);
        btnMinhasChaves.click();
    }

    public void waitBtnMinhasChaves() {
        waitUntilElementIsVisible(btnMinhasChaves);
    }

    public void clickOnMenuPix() {
        bntMenuPix.click();
    }

    public void clickNaOpcaoTransferir() {
        waitUntilElementIsClickable(btnTransferir);
        btnTransferir.click();
    }

    public void clickPixCopiaEcola() {
        waitUntilElementIsClickable(btnCopiaCola);
        btnCopiaCola.click();
    }

    public void clickNaOpcaoMeusLimites() {
        waitUntilElementIsClickable(btnLimites);
        btnLimites.click();
    }

    public void clickReportProblem() {
        waitUntilElementIsClickable(buttonIconReport);
        buttonIconReport.click();
    }

    public void clickNasAcoesDoModal() {
        waitUntilElementIsClickable(btnProximo);
        btnProximo.click();
        btnProximo.click();
        btnEpraJaCadastrarChave.click();
    }

    public void clickVoltarHomePix() {
        waitUntilElementIsVisible(btnVoltar);
        btnVoltar.click();
    }

    public void clickBtnOkEntendido() {
        waitUntilElementIsVisible(btnOkEntendi);
        btnOkEntendi.click();
    }
}
