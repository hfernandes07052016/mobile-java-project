package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.Dimension;

import java.util.List;
import java.util.stream.Collectors;

public class TransactionReceiptScreen extends BaseScreen {

    private static final double SIZE_01 = 0.20;
    private static final double SIZE_02 = 0.80;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeNavigationBar[`name == 'Comprovante'`]/XCUIElementTypeButton[2]")
    @AndroidFindBy(accessibility = "Compartilhar comprovante")
    private MobileElement applyButtonShare;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'Ver comprovante'`]")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement seeReceipt;

    public boolean checkTransactionData(List<String> receiptData) {
        List<String> dataNotFound = receiptData.stream()
                .filter(info -> !findElementByText(info).isDisplayed())
                .collect(Collectors.toList());

        return dataNotFound.isEmpty();
    }

    public boolean checkOriginAccountData(List<String> receiptData) {
        swipeToTheEndDoc();

        return checkTransactionData(receiptData);
    }

    private void swipeToTheEndDoc() {
        Dimension size = driver.manage().window().getSize();
        int xOffsetOrigin = (int) (size.width * SIZE_01);
        int yOffsetOrigin = (int) (size.height * SIZE_02);
        int yOffsetFinal = (int) (size.height * SIZE_01);
        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);
    }

    public void checkBtnShare() {
        waitUntilElementIsVisible(applyButtonShare);
        applyButtonShare.isEnabled();
    }

    public void checkBtnSeeReceipt() {
        waitUntilElementIsVisible(seeReceipt);
        seeReceipt.isEnabled();
    }

    public void clickBtnShare() {
        waitUntilElementIsVisible(applyButtonShare);
        applyButtonShare.click();
    }

    public void clickBtnSeeReceipt() {
        waitUntilElementIsVisible(seeReceipt);
        seeReceipt.click();
    }
}
