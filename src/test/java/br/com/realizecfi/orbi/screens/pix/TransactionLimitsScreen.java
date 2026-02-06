package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class TransactionLimitsScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Meus limites Pix'")
    @AndroidFindBy(className = "android.widget.TextView")
    private MobileElement titleToolbar;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.bold16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_title")
    private MobileElement titleTv;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_description")
    private MobileElement titleDescription;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemoptionTransferlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconTransferLimits")
    private MobileElement menuTransferLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemoptionWithdrawlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIcoWithdrawLimits")
    private MobileElement menuWithdrawLimits;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuIconTransferLimits")
    private MobileElement menuIconTransferLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Meus limites'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement titleToolbarLimitsTransfer;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Meus limites Pix Saque e Troco'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement titleLimitsWithdrawLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/fragment_my_limits_message_text_view")
    private MobileElement textLimitsTransfer;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextFieldView.currency'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private List<MobileElement> editValueLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odButon.primary'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonAjustLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement titleTvSheet;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement textMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.primaryButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement buttonConfirmLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Existe uma solicitação de aumento de limite em análise com prazo de resposta em até 48 horas.'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_subtitle")
    private MobileElement textTvSubtitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'icnAlertHelp'")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Limites Pix\"]")
    private MobileElement helpIcon;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Limites Pix'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement helptitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpHoursTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvHoursTitle")
    private MobileElement getValidateHoursTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpHourDayLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayTimeTitle")
    private MobileElement getValidateDayTimeTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpHourNightLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightTimeTitle")
    private MobileElement getValidateNightTimeTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitDayLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayMaxLimitTitle")
    private MobileElement getValidateDayMaxLimitTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitNightLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightMaxLimitTitle")
    private MobileElement getValidateNightMaxLimitTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitWithdrawDayLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayMaxWithdrawTitle")
    private MobileElement getValidateDayMaxWithdrawTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitWithdrawNightLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightMaxWithdrawTitle")
    private MobileElement getValidateNightMaxWithdrawTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpHourDayValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayTimeBody")
    private MobileElement getDayTimeBodyLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpHourNightValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightTimeBody")
    private MobileElement getNightTimeBodyLimits;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitDayValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayMaxLimitBody")
    private MobileElement getMyLimitsDayMax;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitNightValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightMaxLimitBody")
    private MobileElement getMyLimitsNightMax;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitWidrawDayValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDayMaxWithdrawBody")
    private MobileElement getMyLimitsDayMaxWithdraw;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpLimitWithdrawNightValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvNightMaxWithdrawBody")
    private MobileElement getMyLimitsNightMaxWithdraw;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpUpdateDeadlineValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDeadlinesBody")
    private MobileElement getMyLimitsHelpDeadlines;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpUpdadeDeadlineFavoriteValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvFavoritesDeadlinesBody")
    private MobileElement getMyLimitsHelpFavoritesDeadlinesBody;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.sub50Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_50")
    private List<MobileElement> clickLimitDayMinNumber50;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.sub100Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_100")
    private List<MobileElement> clickLimitDayMinNumber100;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.sub500Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_500")
    private List<MobileElement> clickLimitDayMinNumber500;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.sub1000Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_1000")
    private List<MobileElement> clickLimitDayMinNumber1000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.sub50Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_50")
    private List<MobileElement> clickLimitNightMinNumber50;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.sub100Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_100")
    private List<MobileElement> clickLimitNightMinNumber100;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.sub500Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_500")
    private List<MobileElement> clickLimitNightMinNumber500;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.sub1000Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_min_1000")
    private List<MobileElement> clickLimitNightMinNumber1000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.add50Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_50")
    private List<MobileElement> clickLimitDayAddNumber50;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.add100Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_100")
    private List<MobileElement> clickLimitDayAddNumber100;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.add500Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_500")
    private List<MobileElement> clickLimitDayAddNumber500;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.dayLimit.add1000Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_1000")
    private List<MobileElement> clickLimitDayAddNumber1000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.add50Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_50")
    private List<MobileElement> clickLimitNightAddNumber50;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.add100Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_100")
    private List<MobileElement> clickLimitNightAddNumber100;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.add500Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_500")
    private List<MobileElement> clickLimitNightAddNumber500;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'adjustLimitView.nightLimit.add1000Button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/number_slider_control_tag_plus_1000")
    private List<MobileElement> clickLimitNightAddNumber1000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpDeadlinesTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDeadlinesQuarantineTitle")
    private MobileElement getValidadeDeadlinesQuarantineTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpUpdateDeadlineLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvDeadlinesTitle")
    private MobileElement getValidadeDeadlinesTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpUpdateDeadlineFavoriteLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvFavoritesDeadlinesTitle")
    private MobileElement getValidadeFavoritesDeadlinesTitle;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpFavoritesTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvFavoritesLimitsTitle")
    private MobileElement getValidadeFavoritesLimitsTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvFavoritesLimitsBody")
    private MobileElement getValidadeFavoritesLimitsBody;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'limitHelpFavoritesValueLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/myLimitsHelp_tvFavoritesLimitsPreDefinedBody")
    private MobileElement getValidadeFavoritesLimitsPreDefinedBody;

    public String validateTitle() {
        return titleToolbar.getText();
    }

    public boolean getTitle() {
        return titleToolbar.isDisplayed();
    }

    public String validateSubTitle() {
        return titleTv.getText();
    }

    public String validateText() {
        return titleDescription.getText();
    }

    public void clickNoMenusLimitsTransfer() {
        waitUntilElementIsClickable(menuTransferLimits);
        menuTransferLimits.click();
    }

    public String validateTitleLimitsTransfer() {
        waitUntilElementIsVisible(titleToolbarLimitsTransfer);

        return titleToolbarLimitsTransfer.getAttribute("content-desc");
    }

    public boolean validateTitleLimitsTransferIos() {
        waitUntilElementIsVisible(titleToolbarLimitsTransfer);

        return titleToolbarLimitsTransfer.isDisplayed();
    }

    public String validateTitleWithdrawLimits() {
        waitUntilElementIsVisible(titleLimitsWithdrawLimits);

        return titleLimitsWithdrawLimits.getText();
    }

    public boolean validateTitleLimitsWithdrawIos() {
        waitUntilElementIsVisible(titleLimitsWithdrawLimits);

        return titleLimitsWithdrawLimits.isDisplayed();
    }

    public String validateTextLimitsTransfer() {
        return textLimitsTransfer.getText();
    }

    public String validateTextLimitsWithdraw() {
        return textLimitsTransfer.getText();
    }

    public void inputValueLimits(int aux, String inputValor) {
        editValueLimits.get(aux).sendKeys(inputValor);
    }

    public void inputValueLimitsIos(int aux, String inputValor) {
        clearFieldIos(editValueLimits.get(aux), MathUtil.SIX);

        editValueLimits.get(aux).sendKeys(inputValor);

        waitUntilElementIsVisible(textLimitsTransfer);
        textLimitsTransfer.click();
    }

    public void clickButtonAjustLimits() {
        waitUntilElementIsClickable(buttonAjustLimits);
        buttonAjustLimits.click();
    }

    public String validateLimitsAtualizado(int aux) {
        return editValueLimits.get(aux).getText();
    }

    public boolean validateLimitsAtualizadoIos(int aux) {
        return editValueLimits.get(aux).isDisplayed();
    }

    public String validateTitleModal() {
        return titleTvSheet.getText();
    }

    public String validateTextModal() {
        waitUntilElementIsClickable(textMessage);

        return textMessage.getText();
    }

    public void clickbuttonConfirmLimits() {
        waitUntilElementIsClickable(buttonConfirmLimits);
        buttonConfirmLimits.click();
    }

    public String validateTextOrderInAnalysis() {
        waitUntilElementIsClickable(textTvSubtitle);

        return textTvSubtitle.getText();
    }

    public String validateTitleHelpLimits() {
        waitUntilElementIsClickable(helptitle);

        return helptitle.getText();
    }

    public String validateHoursTitle() {
        return getValidateHoursTitle.getText();
    }

    public String validateDayTimeTitle() {
        return getValidateDayTimeTitle.getText();
    }

    public String validateNightTimeTitle() {
        return getValidateNightTimeTitle.getText();
    }

    public String validateDayMaxLimitTitle() {
        return getValidateDayMaxLimitTitle.getText();
    }

    public String validateNightMaxLimitTitle() {
        return getValidateNightMaxLimitTitle.getText();
    }

    public String validateDayMaxWithdrawTitle() {
        return getValidateDayMaxWithdrawTitle.getText();
    }

    public String validateNightMaxWithdrawTitle() {
        return getValidateNightMaxWithdrawTitle.getText();
    }

    public void clickNoMenuWithdrawLimits() {
        waitUntilElementIsClickable(menuWithdrawLimits);
        menuWithdrawLimits.click();
    }

    public void clickHelpIconLimits() {
        waitUntilElementIsClickable(helpIcon);
        helpIcon.click();
    }

    public String validateDayTime() {
        return getDayTimeBodyLimits.getText();
    }

    public String validateNightTime() {
        return getNightTimeBodyLimits.getText();
    }

    public String validateMyLimitsDayMax() {
        return getMyLimitsDayMax.getText();
    }

    public String validateMyLimitsDayMaxFormIos() {
        String rawText = getMyLimitsDayMax.getText();

        return formatMonetaryStringFromIosForm(rawText);
    }

    public String validateMyLimitsNightMax() {
        return getMyLimitsNightMax.getText();
    }

    public String validateMyLimitsNightMaxFormIos() {
        String rawText = getMyLimitsNightMax.getText();

        return formatMonetaryStringFromIosForm(rawText);
    }

    public String validateMyLimitsDayMaxWithdraw() {
        return getMyLimitsDayMaxWithdraw.getText();
    }

    public String validateMyLimitsNightMaxWithdraw() {
        return getMyLimitsNightMaxWithdraw.getText();
    }

    public String validateMyLimitsHelpDeadlines() {
        return getMyLimitsHelpDeadlines.getText();
    }

    public String validateDeadlinesQuarantineTitle() {
        return getValidadeDeadlinesQuarantineTitle.getText();
    }

    public String validateDeadlinesTitle() {
        return getValidadeDeadlinesTitle.getText();
    }

    public String validateFavoritesDeadlinesTitle() {
        return getValidadeFavoritesDeadlinesTitle.getText();
    }

    public String validateMyLimitsHelpFavoritesDeadlinesBody() {
        return getMyLimitsHelpFavoritesDeadlinesBody.getText();
    }

    public String validateFavoritesLimitsTitle() {
        return getValidadeFavoritesLimitsTitle.getText();
    }

    public String validateFavoritesLimitsBody() {
        return getValidadeFavoritesLimitsBody.getText();
    }

    public String validateFavoritesLimitsPreDefinedBody() {
        scrollToElement(getValidadeFavoritesLimitsTitle, 0, -MathUtil.HUNDRED);

        return getValidadeFavoritesLimitsPreDefinedBody.getText();
    }

    public String validateFavoritesLimitsPreDefinedBodyIos() {
        String rawText = getValidadeFavoritesLimitsPreDefinedBody.getText();

        return formatMonetaryStringFromIosForm(rawText);
    }

    public void clickButtonLimitMinAndroid() {
        clickLimitDayMinNumber50.get(0).click();
        clickLimitDayMinNumber100.get(0).click();
        clickLimitDayMinNumber500.get(0).click();
        clickLimitDayMinNumber1000.get(0).click();
        clickLimitNightMinNumber50.get(1).click();
        clickLimitNightMinNumber100.get(1).click();
        clickLimitNightMinNumber500.get(1).click();
        clickLimitNightMinNumber1000.get(1).click();
    }

    public void clickButtonLimitMinIos() {
        clickLimitDayMinNumber50.get(0).click();
        clickLimitDayMinNumber100.get(0).click();
        clickLimitDayMinNumber500.get(0).click();
        clickLimitDayMinNumber1000.get(0).click();
        clickLimitNightMinNumber50.get(0).click();
        clickLimitNightMinNumber100.get(0).click();
        clickLimitNightMinNumber500.get(0).click();
        clickLimitNightMinNumber1000.get(0).click();
    }

    public void clickButtonLimitAddAndroid() {
        clickLimitDayAddNumber50.get(0).click();
        clickLimitDayAddNumber100.get(0).click();
        clickLimitDayAddNumber500.get(0).click();
        clickLimitDayAddNumber1000.get(0).click();
        clickLimitNightAddNumber50.get(1).click();
        clickLimitNightAddNumber100.get(1).click();
        clickLimitNightAddNumber500.get(1).click();
        clickLimitNightAddNumber1000.get(1).click();
    }

    public void clickButtonLimitAddIos() {
        clickLimitDayAddNumber50.get(0).click();
        clickLimitDayAddNumber100.get(0).click();
        clickLimitDayAddNumber500.get(0).click();
        clickLimitDayAddNumber1000.get(0).click();
        clickLimitNightAddNumber50.get(0).click();
        clickLimitNightAddNumber100.get(0).click();
        clickLimitNightAddNumber500.get(0).click();
        clickLimitNightAddNumber1000.get(0).click();
    }
}
