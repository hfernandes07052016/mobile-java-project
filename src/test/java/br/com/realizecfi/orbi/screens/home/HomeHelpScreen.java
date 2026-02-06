package br.com.realizecfi.orbi.screens.home;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

public class HomeHelpScreen extends BaseScreen {

    static final String ANDROID = "Android";
    static final String PLATFORM = "platformName";

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ivIllustration")
    private MobileElement imgHelp;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/toolbar")
    private MobileElement titleHelpElement;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textHelpBody;

    @AndroidFindBy(accessibility = "O que é a conta Orbi?")
    private MobileElement titleHelpElementOne;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement titleHelpElementTwo;

    @iOSXCUITFindBy(accessibility = "FAQ_identifier_O que é Orbi Bank?")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"O que é Orbi Bank?\")")
    private MobileElement titleHelpFaqOne;

    @iOSXCUITFindBy(accessibility = "FAQ_identifier_Como fazer um Pix?")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Como fazer um Pix?\")")
    private MobileElement titleHelpFaqTwo;

    @iOSXCUITFindBy(accessibility = "FAQ_identifier_Como acessar o cartão virtual do Meu Cartão?")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Como acessar o cartão virtual do Meu Cartão?\")")
    private MobileElement titleHelpFaqThree;

    @iOSXCUITFindBy(accessibility = "FAQ_identifier_O que é cashback?")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"O que é cashback?\")")
    private MobileElement titleHelpFaqFour;

    @iOSXCUITFindBy(accessibility = "FAQ_identifier_Como utilizar o saldo da conta do Orbi Bank para compras?")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Como utilizar o saldo da conta do Orbi Bank para compras?\")")
    private MobileElement titleHelpFaqFive;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_O que é Orbi Bank?")
    @AndroidFindBy(accessibility = "O que é Orbi Bank?")
    private MobileElement titleOneHelpScreen;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como fazer um Pix?")
    @AndroidFindBy(accessibility = "Como fazer um Pix?")
    private MobileElement titleTwoHelpScreen;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como acessar o cartão virtual do Meu Cartão?")
    @AndroidFindBy(accessibility = "Como acessar o cartão virtual do Meu Cartão?")
    private MobileElement titleThreeHelpScreen;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_O que é cashback?")
    @AndroidFindBy(accessibility = "O que é cashback?")
    private MobileElement titleFourHelpScreen;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como utilizar o saldo da conta do Orbi Bank para compras?")
    @AndroidFindBy(accessibility = "Como utilizar o saldo da conta do Orbi Bank para compras?")
    private MobileElement titleFiveHelpScreen;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_O que é Orbi Bank?_answer")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textBodyHelpOne;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como fazer um Pix?_answer")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textBodyHelpTwo;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como acessar o cartão virtual do Meu Cartão?_answer")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textBodyHelpThree;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_O que é cashback?_answer")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textBodyHelpFour;

    @iOSXCUITFindBy(accessibility = "FAQ_detail_Como utilizar o saldo da conta do Orbi Bank para compras?_answer")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvFaqBody")
    private MobileElement textBodyHelpFive;

    @iOSXCUITFindBy(accessibility = "open_chatbot")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btOpenChat")
    private MobileElement btnChat;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ajuda'")
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'id/toolbar')]/android.widget.TextView")
    private MobileElement lbtitleHelp;

    @iOSXCUITFindBy(accessibility = "Ajuda")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnReturn;

    public void clickOnReturn() {
        btnReturn.click();
    }

    public void clickOnOpenChat() {
        btnChat.click();
    }

    public void validateHelpList(String listText) {
        Assert.assertTrue(findElementByText(listText).isDisplayed());
    }

    public void validateTitleHelpHome(String lbTitleHelpHome) {
        waitUntilElementIsVisible(lbtitleHelp);
        Assert.assertEquals(lbTitleHelpHome, lbtitleHelp.getText());
        Assert.assertTrue(isElementVisible(btnChat));
    }

    public void clickOnHelpList(String listText) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            findElementByContentDesc(listText);
        } else {
            findElementByText(listText).click();
        }
    }

    public void clickOnTitleHelpOne() {
        titleHelpFaqOne.click();
    }

    public void clickOnTitleHelpTwo() {
        titleHelpFaqTwo.click();
    }

    public void clickOnTitleHelpThree() {
        titleHelpFaqThree.click();
    }

    public void clickOnTitleHelpFour() {
        titleHelpFaqFour.click();
    }

    public void clickOnTitleHelpFive() {
        titleHelpFaqFive.click();
    }

    public void validateHelpData(String textHelp) {
        String textBody = textBodyHelpOne.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }

    public void validateHelpDataOneIos(String titleHelp, String textHelp) {
        Assert.assertEquals(titleHelp, titleOneHelpScreen.getText());
        String textBody = textBodyHelpOne.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }

    public void validateHelpDataTwoIos(String titleHelp, String textHelp) {
        Assert.assertEquals(titleHelp, titleTwoHelpScreen.getText());
        String textBody = textBodyHelpTwo.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }

    public void validateHelpDataThreeIos(String titleHelp, String textHelp) {
        Assert.assertEquals(titleHelp, titleThreeHelpScreen.getText());
        String textBody = textBodyHelpThree.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }

    public void validateHelpDataFourIos(String titleHelp, String textHelp) {
        Assert.assertEquals(titleHelp, titleFourHelpScreen.getText());
        String textBody = textBodyHelpFour.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }

    public void validateHelpDataFiveIos(String titleHelp, String textHelp) {
        Assert.assertEquals(titleHelp, titleFiveHelpScreen.getText());
        String textBody = textBodyHelpFive.getText();
        Assert.assertTrue(textHelp, textBody.contains(textHelp));
    }
}
