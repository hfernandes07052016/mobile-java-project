package br.com.realizecfi.orbi.screens.hangout;

import br.com.realizecfi.orbi.base.ProjectSettings;
import br.com.realizecfi.orbi.base.util.FileUtil;
import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.commons.lang3.time.StopWatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.openqa.selenium.Point;
import org.openqa.selenium.TimeoutException;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AssistantVirtualScreen extends BaseScreen {

    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'msg-textarea')]")
    private MobileElement messageInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Fica a dica: Pergunte de forma objetiva\")")
    private MobileElement ficaADica;

    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"É só vir aqui dar um “oi” pra gente\")")
    private MobileElement endOfConversation;

    @AndroidFindBy(xpath = "//android.view.View[contains(@resource-id, 'blip-send-message')]")
    private MobileElement sendMessageButton;

    @AndroidFindBy(xpath = "//android.view.View[contains(@resource-id, 'blipVideo')]")
    private MobileElement viewerVideo;

    @AndroidFindBy(xpath = "new UiSelector().textContains(\"Como colocar dinheiro na conta Orbi Bank?\")")
    private MobileElement depositCard;

    @AndroidFindBy(xpath = "new UiSelector().textContains(\"Ainda não cadastrou as suas chaves Pix na conta Orbi Bank?\")")
    private MobileElement registrationPixCard;

    @AndroidFindBy(xpath = "//android.widget.ImageButton")
    private MobileElement buttonback;
    
    private FileUtil fileUtil;

    private final String texts = "texts";
    private final String returnFalse = "false";
    private final String stringMethod = "String";
    private final int number10 = 10;
    private final int number15000 = 15000;
    private final String skipLine = " \n\n";

    public AssistantVirtualScreen() {
        fileUtil = new FileUtil();
    } 
    
    public void sendMessage(String text) throws InterruptedException {
        isElementVisible(ficaADica);
        
        messageInput.click();
        messageInput.setValue(text);
        
        isDisplayed(sendMessageButton);
        sendMessageButton.click();

        Assert.assertTrue(findElementByText(text).isDisplayed());
    }

    public void endofconversation() {
        isElementVisible(endOfConversation);
    }

    public void depositCard() {
        isElementVisible(depositCard);
    }

    public void registrationPixCard() {
        isElementVisible(registrationPixCard);
    } 
    
    public void botaovoltar() {
        buttonback.click();
    } 
    
    public void sendMessageButton(String button) {
        try {
            waitUntilElementIsVisible(findElementByText(button));

            MobileElement clickButton = findElementByText(button);

            Point buttonMin = clickButton.getLocation();
            try {
                MobileElement buttonNext = findElementByContentDesc(".");

                if (isElementVisible(findElementByContentDesc("❯"))) {
                    Point buttonNextMin = buttonNext.getLocation();

                    if ((buttonNextMin.x - buttonMin.x) > 0 && clickButton.isDisplayed()) {
                        Point buttonL = clickButton.getLocation();
                        clickTo(buttonL.x - number10, buttonL.y);
                        Assert.assertTrue(clickButton.isDisplayed());
                    } else {
                        buttonNext.click();

                        MobileElement clickButtonNext = findElementByText(button);

                        if (clickButtonNext.isDisplayed()) {
                            Point nextButtonL = clickButtonNext.getLocation();
                            clickTo(nextButtonL.x - number10, nextButtonL.y);
                            Assert.assertTrue(clickButtonNext.isDisplayed());
                        }
                    }
                }
            } catch (TimeoutException e) {
                if (clickButton.isDisplayed()) {
                    Point buttonL = clickButton.getLocation();

                    clickTo(buttonL.x - number10, buttonL.y);

                    Assert.assertTrue(clickButton.isDisplayed());
                }
            }
        } catch (TimeoutException e) {
            System.out.println("Erro: " + e);
        }
    }

    public JSONObject getMessagesFromJsonFile(String filePath, String message) throws IOException {
        String jsonFileMessages = fileUtil.generateStringFromResource(filePath);
        JSONArray messageArray = new JSONArray(jsonFileMessages);

        for (int i = 0; i < messageArray.length(); i++) {
            JSONObject messageJson = messageArray.getJSONObject(i);

            if (messageJson.getString("type").equals(message)) {
                return messageJson.getJSONObject("messages");
            } 
            
        } 
        
        return null;
    } 

    private boolean searchElementsInPageSource(String[] textElement, int timeOutSeconds) {
        List<List<String>> stringsExtraidas = new ArrayList<>();
        for (int i = 0; i < textElement.length; i++) {
            stringsExtraidas.add(List.of(textElement[i], returnFalse));
        }

        StopWatch timer = new StopWatch();
        timer.start();
        
        while (timer.getTime(TimeUnit.SECONDS) < timeOutSeconds) {
            for (int i = 0; i < stringsExtraidas.size(); i++) {
                List<String> stringAValidar = stringsExtraidas.get(i);
                String pageSource = driver.getPageSource().toLowerCase();
                
                if (!Boolean.parseBoolean(stringAValidar.get(1)) && pageSource.contains(stringAValidar.get(0))) {
                    stringsExtraidas.get(i).set(1, "true");
                } 
                
            } 
            
            if (!stringsExtraidas.contains(returnFalse)) {
                return true;
            } 
            
        } 
        
        return false;
    }

    public void getMessage(String user, String type) throws IOException {
        try {
            JSONObject messages = getMessagesFromJsonFile(
                    ProjectSettings.DATA + "hangoutcommands//chatbotmessages.json", type);
            
            JSONArray messagesTexts = messages.getJSONArray(texts);

            List<String> messagesReplaced = new ArrayList<>();
            
            messagesTexts.forEach(text -> messagesReplaced.add(text.toString().replace(stringMethod, user)));

            List<String> textsValid = new ArrayList<>();

            for (int i = 0; i < messagesReplaced.size(); i++) {
                if (i == 0 && searchElementsInPageSource(messagesReplaced.get(i).split(skipLine), MathUtil.FORTY)) {
                    textsValid.add(messagesReplaced.get(i));
                    break;
                } else if (searchElementsInPageSource(messagesReplaced.get(i).split(skipLine), 0)) {
                    textsValid.add(messagesReplaced.get(i));
                    break;
                } 
            } 
            
            retornarTodosElementosVisiveis(driver);
        } catch (TimeoutException e) {
            System.out.println("Não encontrou o elemento" + e);
        }
    }

    public void retornarTodosElementosVisiveis(AppiumDriver<MobileElement> driver) {
        String caminho = "target\\HierarquiaElementosVisiveis.txt";
        List<String> tmpHierarquia = Arrays.asList(driver.getPageSource().split("\n"));
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            for (String linha : tmpHierarquia) {
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public void viewerVideo() {
        waitUntilElementIsVisible(viewerVideo);
        Assert.assertFalse(!Boolean.parseBoolean(viewerVideo.getAttribute("Displayed")));
    }
}
