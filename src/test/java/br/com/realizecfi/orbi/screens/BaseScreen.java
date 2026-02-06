package br.com.realizecfi.orbi.screens;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.util.FileUtil;
import br.com.realizecfi.orbi.base.util.MathUtil;
import com.google.common.collect.Lists;
import io.appium.java_client.*;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.messages.internal.com.google.common.collect.ImmutableMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class BaseScreen extends RemoteWebElement {

    public static final String ANDROID_PLATFORM = "android";
    public static final String IOS_PLATFORM = "ios";
    private static final String STRING_NOT_LOADED = " não foi carregado.";
    private static final String PROCESSING_SITUATION_INVOICE_CLOSED = "CLOSED";
    private static final String PROCESSING_SITUATION_INVOICE_OPENED = "OPENED";
    private static final String PLATFORM_NAME = "platformName";
    private static final String ACCOUNT_SCREEN = "Conta";
    private static final String ELEMENT = "Elemento ";
    private static final String REAL_WITH_SPACE = "R$ ";
    private static final String COMMA = ",";
    private static final String DOT = ".";
    private static final String RIGHT_BRACKET = "']";
    private static final String BACKSLASH = "\"";
    private static final String BACKSLASH_WITH_PARENTHESIS = "\")";
    private static final String LINE_BREAK = "\n";
    private static final String LABEL_CONTAINS = "label CONTAINS \"";
    private static final String UISELECTOR_TEXT = "new UiSelector().text(\"";
    private static final String UISELECTOR_TEXTCONTAINS = "new UiSelector().textContains(\"";
    private static final String TEXT_LOG = "label == \"";
    private static final String LABEL_ASSIGNMENT = " não foi encontrado. Log: ";
    private static final double SIZE_WIDTH_01 = 0.95;
    private static final double SIZE_WIDTH_02 = 0.10;
    private static final double SIZE_HEIGHT_01 = 0.31;
    private static final double SIZE_HEIGHT_02 = 0.40;

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    protected TouchAction touchAction;
    Actions actions;

    Dimension size;
    private final FileUtil fileUtil;

    @AndroidFindBy(id = "android:id/date_picker_header_year")
    private MobileElement yearCalendar;

    @AndroidFindBy(accessibility = "Next month")
    private MobileElement nextMonth;

    @AndroidFindBy(accessibility = "Previous month")
    private MobileElement previousMonth;

    @iOSXCUITFindBy(accessibility = "Ok")
    @AndroidFindBy(id = "android:id/button1")
    private MobileElement applyDate;

    public BaseScreen() {
        driver = AppiumDriverManager.shared().getDriver();
        wait = new WebDriverWait(driver, MathUtil.FIFTEEN);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        actions = new Actions(driver);
        touchAction = new TouchAction(driver);
        fileUtil = new FileUtil();
    }

    public boolean isElementVisible(MobileElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));

            return true;
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public boolean isElementVisible(MobileElement element, int timeout) {
        WebDriverWait waitLocal;
        try {
            waitLocal = new WebDriverWait(driver, timeout);
            waitLocal.until(ExpectedConditions.visibilityOf(element));

            return true;
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public boolean isElementInvisible(MobileElement element, int timeout) {
        WebDriverWait waitLocal;
        try {
            waitLocal = new WebDriverWait(driver, timeout);
            waitLocal.until(ExpectedConditions.invisibilityOfAllElements(element));

            return true;
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public void waitUntilElementIsVisible(MobileElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            System.out.println(e);
        }
    }

    public boolean isDisplayed(MobileElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public boolean isEnabled(MobileElement element) {
        try {
            return element.isEnabled();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public void waitUntilTheElementIsClickable(MobileElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            throw new RuntimeException(ELEMENT + element + STRING_NOT_LOADED);
        }
    }

    public MobileElement waitUntilElementIsClickable(MobileElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));

            return element;
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            throw new RuntimeException(ELEMENT + element + STRING_NOT_LOADED);
        }
    }

    public MobileElement waitUntilElementIsClickable(MobileElement element, int timeOut) {
        try {
            WebDriverWait waitLocal = new WebDriverWait(driver, timeOut);
            waitLocal.until(ExpectedConditions.elementToBeClickable(element));

            return element;
        } catch (NoSuchElementException | TimeoutException | StaleElementReferenceException e) {
            throw new TimeoutException(ELEMENT + element + STRING_NOT_LOADED);
        }
    }

    public boolean isNotSelected(MobileElement element) {
        try {
            wait.until(ExpectedConditions.elementSelectionStateToBe(element, false));

            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitForThePBarToBeInvisible() {
        try {
            MobileElement element = (MobileElement) driver.findElement(By.id("br.com.realizecfi.orbi.hml:id/pBar"));
            FluentWait<AppiumDriver> fluentWait = new AppiumFluentWait<>(driver)
                    .pollingEvery(MathUtil.FIVE_HUNDRED, TimeUnit.MILLISECONDS)
                    .withTimeout(MathUtil.FIFTEEN, TimeUnit.SECONDS)
                    .ignoring(NoSuchElementException.class);
            fluentWait.until(ExpectedConditions.invisibilityOf(element));

            return true;
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public boolean waitForElementToBeInvisible(String elemento) {
        try {
            MobileElement element = (MobileElement) driver.findElement(By.id(elemento));
            FluentWait<AppiumDriver> fluentWait = new AppiumFluentWait<>(driver)
                    .pollingEvery(MathUtil.FIVE_HUNDRED, TimeUnit.MILLISECONDS)
                    .withTimeout(MathUtil.FIFTEEN, TimeUnit.SECONDS)
                    .ignoring(NoSuchElementException.class);
            fluentWait.until(ExpectedConditions.invisibilityOf(element));

            return true;
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public MobileElement findElementByText(String text) {
        try {
            if (platformNameIsIos()) {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        MobileBy.iOSNsPredicateString(LABEL_CONTAINS + text + BACKSLASH)));

                return (MobileElement) driver.findElement(MobileBy
                        .iOSNsPredicateString(LABEL_CONTAINS + text + BACKSLASH));
            } else {
                wait.until(ExpectedConditions.presenceOfElementLocated(MobileBy.AndroidUIAutomator(
                        UISELECTOR_TEXT + text + BACKSLASH_WITH_PARENTHESIS)));

                return (MobileElement) driver.findElement(
                        MobileBy.AndroidUIAutomator(UISELECTOR_TEXT + text + BACKSLASH_WITH_PARENTHESIS));
            }
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            throw new RuntimeException(
                    ELEMENT + text + TEXT_LOG + Arrays.toString(e.getStackTrace()));
        }
    }

    public MobileElement findElementByTextContains(String text) {
        try {
            if (platformNameIsIos()) {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        MobileBy.iOSNsPredicateString(LABEL_CONTAINS + text + BACKSLASH)));

                return (MobileElement) driver.findElement(MobileBy
                        .iOSNsPredicateString(LABEL_CONTAINS + text + BACKSLASH));
            } else {
                wait.until(ExpectedConditions.presenceOfElementLocated(MobileBy.AndroidUIAutomator(
                        UISELECTOR_TEXTCONTAINS + text + BACKSLASH_WITH_PARENTHESIS)));

                return (MobileElement) driver.findElement(
                        MobileBy.AndroidUIAutomator(UISELECTOR_TEXTCONTAINS + text + BACKSLASH_WITH_PARENTHESIS));
            }
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            throw new RuntimeException(
                    ELEMENT + text + TEXT_LOG + Arrays.toString(e.getStackTrace()));
        }
    }

    public Boolean presenceOfElementByTextContains(String text) {
        try {
            if (platformNameIsIos()) {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        MobileBy.iOSNsPredicateString(LABEL_CONTAINS + text + BACKSLASH)));

                return true;
            } else {
                wait.until(ExpectedConditions.presenceOfElementLocated(MobileBy.AndroidUIAutomator(
                        UISELECTOR_TEXTCONTAINS + text + BACKSLASH_WITH_PARENTHESIS)));

                return true;
            }
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public void inputTextAndEnter(MobileElement element, String value) {
        element.sendKeys(value + LINE_BREAK);
    }

    public void inputText(MobileElement element, String value) {
        element.click();
        actions.sendKeys(value).perform();

        if (platformNameIsIos()) {
            driver.getKeyboard().pressKey(LINE_BREAK);
        }
    }

    public void inputTextBackspace(MobileElement element, String value) {
        element.click();
        element.sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE);
        actions.sendKeys(value).perform();

        if (platformNameIsIos()) {
            driver.getKeyboard().pressKey(LINE_BREAK);
        }
    }

    public void tapOn(MobileElement element) {
        touchAction.tap(TapOptions.tapOptions().withElement(ElementOption.element(element))).perform();
    }

    /**
     * Turn Network On Off
     *
     * @param type   wifi/data
     * @param option enable/disable
     */
    public void turnNetworkOnOff(String type, String option) {
        try {
            Map<String, Object> args = new HashMap<>();
            args.put("command", "svc");
            args.put("args", Lists.newArrayList(type, option));
            driver.executeScript("mobile: shell", args);
        } catch (NoSuchElementException | UnsupportedOperationException | TimeoutException e) {
            System.out.println(e);
        }
    }

    public void clickTo(int xOffsetOrigin, int yOffsetOrigin) {
        new TouchAction<>(driver).tap(PointOption.point(xOffsetOrigin, yOffsetOrigin)).release().perform();
    }

    public void swipeTo(int xOffsetOrigin, int yOffsetOrigin, int xOffsetFinal, int yOffsetFinal) {
        new TouchAction<>(driver).press(PointOption.point(xOffsetOrigin, yOffsetOrigin))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(MathUtil.TWO_HUNDRED)))
                .moveTo(PointOption.point(xOffsetFinal, yOffsetFinal)).release().perform();
    }

    public MobileElement findElementByContentDesc(String text) {
        MobileElement element = null;
        try {
            element = (MobileElement) driver.findElementByXPath("//*[@content-desc='" + text + RIGHT_BRACKET);
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            System.out.println(e);
            throw new RuntimeException(ELEMENT + text + " não foi encontrado");
        }

        return element;
    }

    public String getMessageFromJsonJile(String filePath, String message) throws IOException {
        String jsonFileMessages = fileUtil.generateStringFromResource(filePath);
        JSONArray messageArray = new JSONArray(jsonFileMessages);

        for (int i = 0; i < messageArray.length(); i++) {
            JSONObject messageJson = messageArray.getJSONObject(i);

            if (messageJson.getString("type").equals(message)) {
                return messageJson.getString("message");
            }
        }

        return null;
    }

    public void grantPermissionForTheApp() {
        if (platformNameIsIos()) {
            driver.executeScript("mobile: alert", ImmutableMap.of("action", "accept"));
            //applyDate.click();
        }
    }

    public void clickItemShortcut(String shortcut, String screen) {
        int cont = 0;
        int i = 0;
        int centerElementY;
        List<MobileElement> item;

        while (true) {
            try {
                if (platformNameIsAndroid()) {
                    item = driver.findElements(
                            By.id("br.com.realizecfi.orbi.hml:id/txtTitleFeatureCarousel"));
                } else if (ACCOUNT_SCREEN.equals(screen)) {
                    item = driver.findElements(By.xpath("//XCUIElementTypeCollectionView//XCUIElementTypeStaticText"));
                } else {
                    item = driver.findElements(By
                            .xpath("//XCUIElementTypeStaticText[@name=\"horizontal_menu_card_title\"]"));
                }

                centerElementY = item.get(0).getCenter().y;

                String shortcutScreen = item.get(cont).getText();

                if (shortcutScreen.equals(shortcut)) {
                    Assert.assertEquals(shortcutScreen, shortcut);
                    item.get(cont).click();
                    break;
                }

                cont++;

                if (item.size() == cont) {
                    swipeToShortcut(screen, centerElementY);
                    i++;

                    if (i > MathUtil.FIVE) {
                        break;
                    }

                    cont = 0;
                }
            } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    public void swipeToShortcut(String screen, int centerElementY) {
        size = driver.manage().window().getSize();

        int xOffsetOrigin = (int) (size.width * SIZE_WIDTH_01);
        int xOffsetFinal = (int) (size.width * SIZE_WIDTH_02);

        if ("home".equals(screen) || ACCOUNT_SCREEN.equals(screen)) {
            int yOffsetOrigin = centerElementY;
            swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetFinal, yOffsetOrigin);
        } else {
            int yOffsetOrigin = centerElementY;
            swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetFinal, yOffsetOrigin);
        }
    }

    public void swipeToLeft(MobileElement element, int xOffsetOrigin, int yOffsetOrigin, int xOffsetFinal,
                            int yOffsetFinal) {
        TouchAction action = new TouchAction(driver);
        action.press(ElementOption.element(element, xOffsetOrigin, yOffsetOrigin))
                .waitAction()
                .moveTo(ElementOption.element(element, xOffsetFinal, yOffsetFinal))
                .release()
                .perform();
    }

    public void swipeToLeftIos(MobileElement element, int endX, int endY) {
        TouchAction action = new TouchAction(driver);
        action.longPress(ElementOption.element(element))
                .moveTo(PointOption.point(endX, endY))
                .release()
                .perform();
    }

    public String formatFrontendStringValue(String textFromScreen) {
        return textFromScreen.replaceAll("[.]", "")
                .replace(',', '.').replace(REAL_WITH_SPACE, "R$")
                .replace("&nbsp", "");
    }

    // Remove R
    public String formatMonetaryStringFromIos(String textFromScreen) {
        return textFromScreen.replace("R$ ", "").replace(REAL_WITH_SPACE, "").replace(COMMA, DOT);
    }

    public String formatMonetaryStringFromIosForm(String textFromScreen) {
        return textFromScreen.replace("R$ ", "").replace(REAL_WITH_SPACE, "");
    }

    public String removePercentFromString(String text) {
        return text.replace("%", "").replace(COMMA, DOT);
    }

    // Implementar metodo para receber uma lista de regex/Replacement
    public String replaceAllByRegex(String stringToReplace, String stringRegex, String replacement) {
        return stringToReplace.replace(stringRegex, replacement);
    }

    public void scrollToElementyById(String element) {
        driver.findElement(MobileBy.AndroidUIAutomator("new UiScrollable(new UiSelector()"
                + ".scrollable(true).instance(0)).scrollIntoView(new UiSelector().resourceId(\"" + element
                + BACKSLASH_WITH_PARENTHESIS + ".instance(0));"));
    }

    public void scrollToElement(MobileElement element, int endX, int endY) {
        int startX = element.getLocation().getX() + (element.getSize().getWidth() / 2);
        int startY = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        TouchAction action = new TouchAction(driver);
        action.press(PointOption.point(startX, startY))
                .moveTo(PointOption.point(endX, endY))
                .release()
                .perform();
    }

    public void tapToCoordinate(int x, int y) {
        TouchAction action = new TouchAction(driver);
        action.press(PointOption.point(x, y))
                .release()
                .perform();
    }

    public void inputDatePicker(String date) throws ParseException {
        if ("".equals(date)) {
            return;
        }

        String[] dates = date.split("/");

        if (platformNameIsIos()) {
            Date dateAux = new SimpleDateFormat("dd/MM/yyyy").parse(date);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateAux);
            String month = new SimpleDateFormat("MMMM", new Locale("pt", "BR")).format(dateAux);

            List<MobileElement> pickers = driver.findElements(By.className("XCUIElementTypePickerWheel"));
            int day = Integer.parseInt(dates[0]);
            pickers.get(0).sendKeys(String.valueOf(day));
            pickers.get(1).sendKeys(month);
            pickers.get(2).sendKeys(dates[2]);
            applyDate.click();

            return;
        }

        yearCalendar.click();
        driver.findElement(By.xpath("*//android.widget.TextView[contains(@text, '" + dates[2] + "') "
                + "and @resource-id='android:id/text1']")).click();

        String today = driver.findElement(By.id("android:id/date_picker_header_date")).getAttribute("name");

        today = today.substring(MathUtil.FIVE, MathUtil.EIGHT);

        Date dateAux = new SimpleDateFormat("MMM", Locale.ENGLISH).parse(today);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateAux);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        int monthChanges = Integer.parseInt(dates[1]) - currentMonth;

        if (monthChanges > 0) {
            for (int i = 0; i < monthChanges; i++) {
                nextMonth.click();
            }
        } else if (monthChanges < 0) {
            monthChanges = monthChanges * -1;
            for (int i = 0; i < monthChanges; i++) {
                previousMonth.click();
            }
        }

        driver.findElement(By
                .xpath("//android.view.View[@text='" + Integer.parseInt(dates[0]) + RIGHT_BRACKET)).click();
        applyDate.click();
    }

    public List<String> returnListValueByWebElement(List<MobileElement> mobileElementList) {
        List<String> listStringTotalValueInvoiceHistory = new ArrayList<>();
        for (WebElement element : mobileElementList) {
            listStringTotalValueInvoiceHistory.add(element.getText());
        }

        return listStringTotalValueInvoiceHistory;
    }

    public List<String> convertProcessingSitutationStatus(List<String> list) {
        Collections.replaceAll(list, "Fatura aberta", PROCESSING_SITUATION_INVOICE_OPENED);
        Collections.replaceAll(list, "Fatura fechada", PROCESSING_SITUATION_INVOICE_CLOSED);
        Collections.replaceAll(list, "Fatura paga", PROCESSING_SITUATION_INVOICE_CLOSED);

        return list;
    }

    public boolean platformNameIsIos() {
        return driver.getPlatformName().equalsIgnoreCase(IOS_PLATFORM);
    }

    public boolean platformNameIsAndroid() {
        return driver.getPlatformName().equalsIgnoreCase(ANDROID_PLATFORM);
    }

    public void clearFieldIos(MobileElement field, int quantLettersToErase) {
        field.click();
        for (int i = 0; i < quantLettersToErase; i++) {
            driver.getKeyboard().sendKeys(Keys.BACK_SPACE);
        }
    }

    public void writeCodeAndContinueIOS(String code, MobileElement firstDigit) {
        firstDigit.click();

        for (int i = 0; i < code.length(); i++) {
            char digit = code.charAt(i);
            firstDigit.sendKeys(String.valueOf(digit));

            if (i < code.length() - 1) {
                MobileElement nextDigit = (MobileElement)
                        driver.findElementByAccessibilityId("view.digit." + (i + 1));
                nextDigit.click();
            }
        }
    }

    public void writeCodeAndContinueAndroid(String code) {
        List<MobileElement> digitFields = driver.findElements(By.id("br.com.realizecfi.orbi.hml:id/customEditText"));

        for (MobileElement digitField : digitFields) {
            char digit = code.charAt(digitFields.indexOf(digitField));
            digitField.click();
            digitField.sendKeys(String.valueOf(digit));
        }
    }

    public void dragAndDropElementForList(List<MobileElement> elements, int fromPosition, int toPosition) {
        if (elements.size() > fromPosition && elements.size() > toPosition) {
            MobileElement fromElement = elements.get(fromPosition);
            MobileElement toElement = elements.get(toPosition);

            new TouchAction(driver)
                    .longPress(ElementOption.element(fromElement))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(MathUtil.FIVE)))
                    .moveTo(ElementOption.element(toElement))
                    .release()
                    .perform();
        }
    }
}
