package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBys;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;
import java.util.Map;

public class KeyCodeTokenScreen extends BaseScreen {

    @AndroidFindBys({@AndroidBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")})
    private List<MobileElement> inputTokens;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.0'")
    private MobileElement viewDigitZero;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.1'")
    private MobileElement viewDigitOne;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.2'")
    private MobileElement viewDigitTwo;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.3'")
    private MobileElement viewDigitThree;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.4'")
    private MobileElement viewDigitFour;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'view.digit.5'")
    private MobileElement viewDigitFive;

    public void validateKeyCodeToken(Map<String, Object> testData) {
        String tokenRecebido = testData.get("Token").toString();

        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(inputTokens.get(0));
            inputTokens.get(0).sendKeys(Character.toString(tokenRecebido.charAt(0)));
            inputTokens.get(1).sendKeys(Character.toString(tokenRecebido.charAt(1)));
            inputTokens.get(2).sendKeys(Character.toString(tokenRecebido.charAt(2)));
            inputTokens.get(MathUtil.THREE).sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.THREE)));
            inputTokens.get(MathUtil.FOUR).sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.FOUR)));
            inputTokens.get(MathUtil.FIVE).sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.FIVE)));
        } else {
            waitUntilElementIsClickable(viewDigitZero);
            viewDigitZero.sendKeys(Character.toString(tokenRecebido.charAt(0)));
            viewDigitOne.sendKeys(Character.toString(tokenRecebido.charAt(1)));
            viewDigitTwo.sendKeys(Character.toString(tokenRecebido.charAt(2)));
            viewDigitThree.sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.THREE)));
            viewDigitFour.sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.FOUR)));
            viewDigitFive.sendKeys(Character.toString(tokenRecebido.charAt(MathUtil.FIVE)));
        }
    }
}
