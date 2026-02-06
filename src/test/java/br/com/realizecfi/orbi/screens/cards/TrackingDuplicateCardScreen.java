package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class TrackingDuplicateCardScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    @iOSXCUITFindBy(id = "unblockStatusTrackingLabelTitle")
    private MobileElement txtTrackingDuplicateCardTitle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/duplicate_description")
    @iOSXCUITFindBy(accessibility = "unblockStatusTrackingDescriptionLabel")
    private MobileElement txtTrackingDuplicateCardDescription;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/duplicate_tracker")
    @iOSXCUITFindBy(accessibility = "unblockStatusTrackingView")
    private MobileElement txtTrackingDuplicateCardSteps;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"odLabel.regular14\"])")
    private List<MobileElement> listTrackingDuplicateCardSteps;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    @iOSXCUITFindBy(accessibility = "unblockStatusTrackingButton")
    private MobileElement btnUnblockDuplicateCard;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(txtTrackingDuplicateCardTitle);
        waitUntilElementIsVisible(txtTrackingDuplicateCardDescription);
        waitUntilElementIsVisible(txtTrackingDuplicateCardSteps);
        waitUntilElementIsVisible(btnUnblockDuplicateCard);
    }

    public boolean txtTrackingDuplicateCardTitleIsDisplayed() {
        waitLoadScreen();

        return txtTrackingDuplicateCardTitle.isDisplayed();
    }

    public boolean txtTrackingDuplicateCardDescriptionIsDisplayed() {
        return txtTrackingDuplicateCardDescription.isDisplayed();
    }

    public boolean txtTrackingDuplicateCardStepsIsDisplayed() {
        return txtTrackingDuplicateCardSteps.isDisplayed();
    }

    public boolean btnUnblockDuplicateCardIsDisplayed() {
        return btnUnblockDuplicateCard.isDisplayed();
    }

    public String getTxtTrackingDuplicateCardTitle() {
        if (platformNameIsAndroid()) {
            return txtTrackingDuplicateCardTitle.getAttribute("content-desc");
        } else {
            return txtTrackingDuplicateCardTitle.getText();
        }
    }

    public String getTxtTrackingDuplicateCardDescription() {
        return txtTrackingDuplicateCardDescription.getText();
    }

    public List<String> getTrackingDuplicateCardSteps() {
        List<String> lista = new ArrayList<>();

        if (platformNameIsAndroid()) {
            String baseXpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget"
                + ".LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.widget.FrameLayout/android.view"
                + ".ViewGroup/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.widget.FrameLayout[";
            String stepNumberXpath = "]/android.view.ViewGroup/android.widget.TextView[1]";
            String stepDescriptionXpath = "]/android.view.ViewGroup/android.widget.TextView[2]";
            String txtDescriptioStep;
            String txtNumberStep;
            MobileElement stepNumber;
            MobileElement stepDescription;

            for (int i = 1; i <= MathUtil.FOUR; i++) {
                stepNumber = (MobileElement) driver.findElement(By.xpath(baseXpath + i + stepNumberXpath));
                stepDescription = (MobileElement) driver.findElement(By.xpath(baseXpath + i + stepDescriptionXpath));
                txtNumberStep = stepNumber.getText();
                txtDescriptioStep = stepDescription.getText();
                lista.add(txtNumberStep + " " + txtDescriptioStep);
            }
        } else {
            for (WebElement element : listTrackingDuplicateCardSteps) {
                lista.add(element.getText());
            }
        }

        return lista;
    }

    public String getbtnUnblockDuplicateCardTxt() {
        return btnUnblockDuplicateCard.getText();
    }

    public boolean btnUnblockDuplicateCardDisplayed() {
        return btnUnblockDuplicateCard.isDisplayed();
    }

    public void clickBtnUnblockDuplicateCard() {
        btnUnblockDuplicateCard.click();
    }
}
