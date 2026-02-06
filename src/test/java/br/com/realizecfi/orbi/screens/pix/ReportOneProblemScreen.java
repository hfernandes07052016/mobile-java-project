package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class ReportOneProblemScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Reportar um problema'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement getTitleReportProblem;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemSaclabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private List<MobileElement> getTitles;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/helper")
    private List<MobileElement> getHelpers;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemSacLabelDescription'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/description")
    private List<MobileElement> getDescriptions;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemOnbudsmanlabelTitle'")
    private MobileElement getTitleOmbudsmanIos;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemOnbudsmanLabelDescription'")
    private MobileElement getDescriptionOmbudsmanIos;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemBcblabelTitle'")
    private MobileElement getTitleBcbIos;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemBcbLabelDescription'")
    private MobileElement getDescriptionBcbIos;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemSaclabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuSac")
    private MobileElement clickMenuSac;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemOnbudsmanlabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuOmbudsman")
    private MobileElement clickMenuOmbudsman;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemreportProblemBcblabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenuCentralBank")
    private MobileElement clickMenuCentralBank;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'reportProblemBcbRegulationLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvCentralBankOrientation")
    private MobileElement getTextBcbRegulation;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.titleLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement getTitleBottomSheet;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.textLabel'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement getTextBottomSheet;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.secondaryButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement clickBottomSheetError1;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'alert.modal.primaryButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError2")
    private MobileElement clickBottomSheetError2;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'icnClose'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgCloseBottomsheetError")
    private MobileElement clickIcnClose;

    public String validateTitleReportProblem() {
        waitUntilElementIsVisible(getTitleReportProblem);

        return getTitleReportProblem.getText();
    }

    public String validateTitleAndroid(int aux) {
        return getTitles.get(aux).getText();
    }

    public String validateHelperAndroid(int aux) {
        return getHelpers.get(aux).getText();
    }

    public String validateDescriptionAndroid(int aux) {
        return getDescriptions.get(aux).getText();
    }

    public String validateTitleSacIos() {
        return getTitles.get(0).getText();
    }

    public String validateDescriptionsSacIos() {
        return getDescriptions.get(0).getText();
    }

    public String validateTitleOmbudsmanIos() {
        return getTitleOmbudsmanIos.getText();
    }

    public String validateDescriptionOmbudsmanIos() {
        return getDescriptionOmbudsmanIos.getText();
    }

    public String validateTitleBcbIos() {
        return getTitleBcbIos.getText();
    }

    public String validateDescriptionBcbIos() {
        return getDescriptionBcbIos.getText();
    }

    public String validateTextBcbRegulation() {
        return getTextBcbRegulation.getText();
    }

    public void clickVerticalMenuSac() {
        clickMenuSac.click();
    }

    public void clickMenuOmbudsman() {
        clickMenuOmbudsman.click();
    }

    public void clickMenuCentralBank() {
        clickMenuCentralBank.click();
    }

    public String validateTitleBottomSheet() {
        waitUntilElementIsVisible(getTitleBottomSheet);

        return getTitleBottomSheet.getText();
    }

    public String validateTextBottomsheet() {
        waitUntilElementIsVisible(getTextBottomSheet);

        return getTextBottomSheet.getText();
    }

    public void clickBottomSheetBcbOuv() {
        clickBottomSheetError1.click();
    }

    public void clickBottomSheetBcb() {
        clickBottomSheetError1.click();
    }

    public void clickIcnCloseCentralBank() {
        waitUntilElementIsClickable(clickIcnClose);

        clickIcnClose.click();
    }
}
