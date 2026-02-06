package br.com.realizecfi.orbi.screens.generic;

import br.com.realizecfi.orbi.base.ProjectSettings;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import org.junit.Assert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GenericScreen extends BaseScreen {

    public boolean validateScreenTitle(String screenTitle) {
        MobileElement element = findElementByText(screenTitle);

        if (!element.isDisplayed()) {
            wait.until(ExpectedConditions.visibilityOf(element));
        }

        return findElementByText(screenTitle).isDisplayed();
    }

    public boolean validateButtonOnScreen(String buttonText) {
        return findElementByText(buttonText).isEnabled();
    }

    public void compareScreenTextsWithJson(String message) throws IOException {
        String atributos = getMessage(message);
        Assert.assertTrue(findElementByText(atributos).isDisplayed());
    }

    public void comparePartOfTextsWithJson(String message) throws IOException {
        String atributos = getMessage(message);
        Assert.assertTrue(findElementByTextContains(atributos).isDisplayed());
    }

    public void waitToLoadPBar() {
        waitForThePBarToBeInvisible();
    }

    public String getMessage(String message) throws IOException {
        return getMessageFromJsonJile(ProjectSettings.DATA + "messages//appmessages.json", message);
    }

    public List<String> transformationListStringInUpperCase(List<String> receiptData) {
        List<String> listInUpperCase = new ArrayList<>();

        for (var i = 0; i < receiptData.size(); i++) {
            listInUpperCase.add(receiptData.get(i).toUpperCase());
        }

        return listInUpperCase;
    }

    public void swipeToTheEnd(double size01, double size02, double size03) {
        Dimension size = driver.manage().window().getSize();

        int xOffsetOrigin = (int) (size.width * size01);
        int yOffsetOrigin = (int) (size.height * size02);
        int yOffsetFinal = (int) (size.height * size03);

        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);
    }
}
