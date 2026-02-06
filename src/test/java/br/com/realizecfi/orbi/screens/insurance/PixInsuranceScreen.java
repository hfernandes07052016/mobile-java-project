package br.com.realizecfi.orbi.screens.insurance;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import java.time.Duration;
import java.util.List;

import static br.com.realizecfi.orbi.base.util.MathUtil.*;

public class PixInsuranceScreen extends BaseScreen {

    static final String BASIC_PLAN = "Plano Básico";
    static final String COMPLETE_PLAN = "Plano Completo";
    static final String PREMIUM_PLAN = "Plano Premium";
    static final String IOS = "iOS";
    static final String PLATFORM = "platformName";
    Dimension size;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Seguro Pix\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement titlePixIsurance;

    @iOSXCUITFindBy(accessibility = "ButtomExit")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnExit")
    private MobileElement btnExit;

    @iOSXCUITFindBy(accessibility = "ButtomWebSite")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnContract")
    private MobileElement btnContract;

    @iOSXCUITFindBy(accessibility = "PlansTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPixInsurancePlans")
    private MobileElement txtPixInsurancePlans;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Plano Básico\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Plano Básico\")")
    private MobileElement basicPlanLabel;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Plano Completo\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Plano Completo\")")
    private MobileElement completPlanLabel;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Plano Premium\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Plano Premium\")")
    private MobileElement premiumPlanLabel;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Ver coberturas\"`][1]")
    private MobileElement btnBasicCovarageIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Ver coberturas\"`][2]")
    private MobileElement btnCompletCovarageIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == \"Ver coberturas\"`][3]")
    private MobileElement btnPremiumCovarageIos;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnCoverages")
    private List<MobileElement> btnCoveragesAndroid;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Cyber\"`][1]")
    private MobileElement btnCyberAssistanceBasicPlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Cyber\"`][2]")
    private MobileElement btnCyberAssistanceCompletePlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Cyber\"`][3]")
    private MobileElement btnCyberAssistancePremiumPlanIos;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Assistência Cyber\")")
    private MobileElement btnCyberAssistanceAndroid;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Vítima ao Crime\"`][1]")
    private MobileElement btnCrimeVictimAssistanceCompletePlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Vítima ao Crime\"`][2]")
    private MobileElement btnCrimeVictimAssistancePremiumPlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Vítima ao Crime\"`][3]")
    private MobileElement btnCrimeVictimAssistanceBasicPlanIos;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Assistência Vítima ao Crime\")")
    private MobileElement btnCrimeVictimAssistanceAndroid;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Funeral\"`][1]")
    private MobileElement btnFuneralAssistanceBasicPlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Funeral\"`][2]")
    private MobileElement btnFuneralAssistanceCompletePlanIos;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == \"Assistência Funeral\"`][3]")
    private MobileElement btnFuneralAssistancePremiumPlanIos;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Assistência Funeral\")")
    private MobileElement btnFuneralAssistanceAndroid;

    //Coberturas Plano Básico, Completo e Premium
    @iOSXCUITFindBy(accessibility = "alert.modal.titleLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private List<MobileElement> titleHeadingBottomSheetPlan;

    @iOSXCUITFindBy(accessibility = "alert.modal.primaryButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private List<MobileElement> btnCloseBottomSheet;

    @iOSXCUITFindBy(accessibility = "icnClose")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgCloseBottomsheetError")
    private List<MobileElement> imgCloseBottomSheet;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther"
           + "/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther"
           + "/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther"
           + "/XCUIElementTypeScrollView/XCUIElementTypeScrollView")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/rvCardPlan")
    private MobileElement carrosselCardPlan;

    @iOSXCUITFindBy(accessibility = "PlansTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvPixInsurancePlans")
    private MobileElement labelPixInsurancePlans;

    public PixInsuranceScreen() {
    }

    private void waitLoadScreen() {
        waitUntilElementIsVisible(titlePixIsurance);
    }

    public boolean txtTitleIsDisplayed() {
        waitLoadScreen();

        return titlePixIsurance.isDisplayed();
    }

    public void scrollToBottomOfScreen() {
        scrollToElementyById("br.com.realizecfi.orbi.hml:id/btnExit");
    }

    public void clickBtnCyberAssistance(String plan) {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            if (plan.equals(BASIC_PLAN)) {
                btnCyberAssistanceBasicPlanIos.click();
            }

            if (plan.equals(COMPLETE_PLAN)) {
                btnCyberAssistanceCompletePlanIos.click();
            }

            if (plan.equals(PREMIUM_PLAN)) {
                btnCyberAssistancePremiumPlanIos.click();
            }
        } else {
            scrollToBottomOfScreen();
            btnCyberAssistanceAndroid.click();
        }
    }

    public void clickBtnCrimeVictimAssistance(String plan) {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            if (plan.equals(BASIC_PLAN)) {
                btnCrimeVictimAssistanceBasicPlanIos.click();
            }

            if (plan.equals(COMPLETE_PLAN)) {
                btnCrimeVictimAssistanceCompletePlanIos.click();
            }

            if (plan.equals(PREMIUM_PLAN)) {
                btnCrimeVictimAssistancePremiumPlanIos.click();
            }
        } else {
            scrollToBottomOfScreen();
            btnCrimeVictimAssistanceAndroid.click();
        }
    }

    public void clickBtnFuneralAssistance(String plan) {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            if (plan.equals(BASIC_PLAN)) {
                btnFuneralAssistanceBasicPlanIos.click();
            }

            if (plan.equals(COMPLETE_PLAN)) {
                btnFuneralAssistanceCompletePlanIos.click();
            }

            if (plan.equals(PREMIUM_PLAN)) {
                btnFuneralAssistancePremiumPlanIos.click();
            }
        } else {
            scrollToBottomOfScreen();
            btnFuneralAssistanceAndroid.click();
        }
    }

    public String getTextTitleAssistense(int index) {
        return titleHeadingBottomSheetPlan.get(index).getText();
    }

    public String getTextBasicPlanLabel() {
        return basicPlanLabel.getText();
    }

    public String getTextCompletPlanLabel() {
        return completPlanLabel.getText();
    }

    public String getTextPremiumPlanLabel() {
        return premiumPlanLabel.getText();
    }

    public void clickBtnExit() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            btnExit.click();
        } else {
            scrollToBottomOfScreen();
            btnExit.click();
        }
    }

    public void clickBtnContract() {
        if (System.getProperty(PLATFORM).equals(IOS)) {
            btnContract.click();
        } else {
            scrollToBottomOfScreen();
            btnContract.click();
        }
    }

    public String getTxtTitleBottomSheetPlan(int index) {
        return titleHeadingBottomSheetPlan.get(index).getText();
    }

    public String getTxtLabelPixInsurancePlans() {
        return labelPixInsurancePlans.getText();
    }

    public void clickBtnCloseBottomSheet(int index) {
        btnCloseBottomSheet.get(index).click();
    }

    public void clickBtnCovarages(String plan) {
        if (plan.equals(BASIC_PLAN)) {
            if (System.getProperty(PLATFORM).equals(IOS)) {
                btnBasicCovarageIos.click();
            } else {
                scrollToBottomOfScreen();
                btnCoveragesAndroid.get(0).click();
            }
        } else if (plan.equals(COMPLETE_PLAN)) {
            if (System.getProperty(PLATFORM).equals(IOS)) {
                btnCompletCovarageIos.click();
            } else {
                scrollToBottomOfScreen();
                btnCoveragesAndroid.get(0).click();
            }
        } else {
            if (System.getProperty(PLATFORM).equals(IOS)) {
                btnPremiumCovarageIos.click();
            } else {
                scrollToBottomOfScreen();
                btnCoveragesAndroid.get(0).click();
            }
        }
    }

    public void swipeToCardPlan(int millis) {
        size = driver.manage().window().getSize();
        Point cardPlanLocation = carrosselCardPlan.getLocation();
        int cardPlanWidth = carrosselCardPlan.getSize().getWidth();
        int xOffsetOrigin = cardPlanLocation.getX() + cardPlanWidth - TEN;
        int yOffsetOrigin = cardPlanLocation.getY();
        int xOffsetFinal = cardPlanLocation.getX() + TEN;
        int yOffsetFinal = yOffsetOrigin;
        TouchAction action = new TouchAction(driver);
        action.press(PointOption.point(xOffsetOrigin, yOffsetOrigin))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(millis)))
                .moveTo(PointOption.point(xOffsetFinal, yOffsetFinal))
                .release()
                .perform();
    }

    public void swipeToPremiumCard() {
        swipeToCardPlan(FIVE_HUNDRED);
    }

    public void swipeToCompletCard() {
        swipeToCardPlan(FIVE_THOUSAND);
    }
}
