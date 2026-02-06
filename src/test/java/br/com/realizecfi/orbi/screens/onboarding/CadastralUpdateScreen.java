package br.com.realizecfi.orbi.screens.onboarding;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.commons.lang3.time.StopWatch;
import org.openqa.selenium.OutputType;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CadastralUpdateScreen extends BaseScreen {

    private static final String NUMBER = "number";
    private static final String COMPLEMENT = "complement";
    private static final int THREE = 3;
    private static final int FIVE_THOUSAND = 5000;
    private static final int FIFTY_FIVE_THOUSAND_FIVE_HUNDRED = 55500;
    private static final int THREE_HUNDRED_THOUSAND = 300000;
    private static final int SEVEN_HUNDRED_FIFTY_THOUSAND = 750000;
    private static final int ONE_MILLION_ONE = 1000001;
    private static final int TIME_SEC_ANALYSIS_PROPOSAL = 70;
    private String[] rgbCinza = "104,104,104".split(",");
    private Color disableButtonRGB = new Color(Integer.valueOf(rgbCinza[0]),
            Integer.valueOf(rgbCinza[1]),
            Integer.valueOf(rgbCinza[2]));
    private int maximumDifferenceRGB = MathUtil.TEN;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirmar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnConfirm;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Bora criar a senha'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnLetsCreatePassword;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Ok, tento daqui a pouco'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnTryLater;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Ok, volto mais tarde'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnBeBackLater;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Continuar\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeTextField'")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
    private List<MobileElement> filds;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'qual o seu celular?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lblTitleUpdatePhone;

    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'qual o seu e-mail?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement lblTitleUpdateEmail;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Precisamos do seu endereço residencial'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_search_title")
    private MobileElement lblTitleUpdateZipCode;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Beleza! Confirma pra gente os demais dados seu endereço'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_form_title")
    private MobileElement lblTitleUpdateAdress;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Qual a sua ocupação atual?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_search_title")
    private MobileElement lblTitleUpdateOcupation;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Em qual faixa encontra-se o seu patrimônio?'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_property_value_title")
    private MobileElement lblTitleUpdatePropertyValue;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/textinput_helper_text")
    private MobileElement lblZipcodeError;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cl_main")
    private MobileElement lblnumberError;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Assalariado(a)'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Assalariado(a)\")")
    private MobileElement lblAssalariado;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Autônomo(a)'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Autônomo(a)\")")
    private MobileElement lblAutonomo;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Profissional Liberal'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Profissional Liberal\")")
    private MobileElement lblProfLiberal;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Outros'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Outros\")")
    private MobileElement lblOutros;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Aposentado(a) Pensionista'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Aposentado(a) Pensionista\")")
    private MobileElement lblAposentado;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Proprietário'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Proprietário\")")
    private MobileElement lblProprietario;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Funcionário Público'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Funcionário Público\")")
    private MobileElement lblFuncionarioPublico;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Universitário'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Universitário\")")
    private MobileElement lblUniversitario;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Até R$ 10.000'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Até R$ 10.000\")")
    private MobileElement lbl10000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'R$ 10.001 até R$ 100.000'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"R$ 10.001 até R$ 100.000\")")
    private MobileElement lbl10001;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'R$ 100.001 até R$ 500.000'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"R$ 100.001 até R$ 500.000\")")
    private MobileElement lbl500000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'R$ 500.001 até R$ 1.000.000'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"R$ 500.001 até R$ 1.000.000\")")
    private MobileElement lbl1000000;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Acima de R$ 1.000.001'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Acima de R$ 1.000.001\")")
    private MobileElement lbl1000001;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Poxa, não conseguimos criar sua conta'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_rejected_proposal_title")
    private MobileElement lblProposalDenied;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Pode abrir um sorriso, sua conta foi aprovada!'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_approved_proposal_title")
    private MobileElement lblProposalApproved;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Tivemos um problema por aqui'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_proposal_generic_error_title")
    private MobileElement lblProposalAnalysis;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'label_title'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_approved_proposal_title")
    private MobileElement lbTitleApprovedProposal;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement lblTitlePopupMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'label_description'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_approved_proposal_subtitle")
    private MobileElement lbSubtitleApprovedProposal;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/subtitle")
    private MobileElement lblSubTitlePopupMessage;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'primary_button'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnLetsGo;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Confirme seus dados pessoais'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_form_title")
    private MobileElement lbCostumerDetails;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Celular\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Celular\")")
    private MobileElement btnCellPhone;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'E-mail'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"E-mail\")")
    private MobileElement btnEmail;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Endereço\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Endereço\")")
    private MobileElement btnAddress;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Ocupação\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Ocupação\")")
    private MobileElement btnOcupation;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Patrimônio\"")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Patrimônio\")")
    private MobileElement btnPropertyValue;

    @iOSXCUITFindBy(id = "odButon.primary")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnSaveAndContinue;

    public void clickTheConfirmButton() {
        waitUntilElementIsClickable(btnConfirm).click();
    }

    public void clickTheContinueButton() {
        waitUntilElementIsClickable(btnContinue).click();
    }

    public boolean validateTheConfirmButton() {
        return btnConfirm.isEnabled();
    }

    public boolean validateTheContinueButton() throws IOException {
        if (platformNameIsIos()) {
            BufferedImage img = ImageIO.read(btnContinue.getScreenshotAs(OutputType.FILE));
            Color color = new Color(img.getRGB(img.getWidth() / 2, img.getHeight() / 2));
            StopWatch timer = new StopWatch();
            timer.start();

            while (timer.getTime(TimeUnit.SECONDS) < MathUtil.TWENTY) {
                if (Math.abs(color.getRed() - disableButtonRGB.getRed()) >= maximumDifferenceRGB
                        || Math.abs(color.getBlue() - disableButtonRGB.getBlue()) >= maximumDifferenceRGB
                        || Math.abs(color.getGreen() - disableButtonRGB.getGreen()) >= maximumDifferenceRGB) {
                    return true;
                }
            }

            return false;
        } else {
            return btnContinue.isEnabled();
        }
    }

    public boolean validateTheConfirmButtonEnabled() throws IOException {
        BufferedImage img = ImageIO.read(btnConfirm.getScreenshotAs(OutputType.FILE));
        Color color = new Color(img.getRGB(img.getWidth() / 2, img.getHeight() / 2));
        StopWatch timer = new StopWatch();
        timer.start();

        while (timer.getTime(TimeUnit.SECONDS) < MathUtil.FIFTEEN) {
            if (Math.abs(color.getRed() - disableButtonRGB.getRed()) >= maximumDifferenceRGB
                    || Math.abs(color.getBlue() - disableButtonRGB.getBlue()) >= maximumDifferenceRGB
                    || Math.abs(color.getGreen() - disableButtonRGB.getGreen()) >= maximumDifferenceRGB) {
                return true;
            }
        }

        return false;
    }

    public void validateTheNumberErrorWarn() {
        waitUntilElementIsVisible(lblnumberError);
    }

    public String getMensageZipCodeError() {
        return lblZipcodeError.getText();
    }

    public void validateLblOcupationSelected() {
        btnOcupation.click();
        waitUntilElementIsVisible(lblTitleUpdateOcupation);
        lblAssalariado.isSelected();
    }

    public void validateOcupationScreen() {
        waitUntilElementIsVisible(btnOcupation);
        btnOcupation.click();
        waitUntilElementIsVisible(lblTitleUpdateOcupation);
    }

    public void validatePropertyValueScreen() {
        waitUntilElementIsVisible(btnPropertyValue);
        btnPropertyValue.click();
        waitUntilElementIsVisible(lblTitleUpdatePropertyValue);
    }

    public void validateLblPropertyValueSelected() {
        waitUntilElementIsVisible(btnPropertyValue);
        btnPropertyValue.click();
        waitUntilElementIsVisible(lblTitleUpdatePropertyValue);
        lbl10000.isSelected();
    }

    public void selectPropertyValue(int patrimonio) {
        waitUntilElementIsVisible(btnPropertyValue);
        btnPropertyValue.click();
        waitUntilElementIsVisible(lblTitleUpdatePropertyValue);

        switch (patrimonio) {
            case FIVE_THOUSAND:
                lbl10000.click();
                break;
            case FIFTY_FIVE_THOUSAND_FIVE_HUNDRED:
                lbl10001.click();
                break;
            case THREE_HUNDRED_THOUSAND:
                lbl500000.click();
                break;
            case SEVEN_HUNDRED_FIFTY_THOUSAND:
                lbl1000000.click();
                break;
            case ONE_MILLION_ONE:
                lbl1000001.click();
                break;
            default:
                throw new RuntimeException("Não foi encontrado o valor desejado");
        }
    }

    public void selectOcupation(String ocupacao) {
        waitUntilElementIsVisible(btnOcupation);
        btnOcupation.click();
        waitUntilElementIsVisible(lblTitleUpdateOcupation);

        switch (ocupacao.toLowerCase()) {
            case "assalariado":
                lblAssalariado.click();
                break;
            case "autonomo":
                lblAutonomo.click();
                break;
            case "prof.liberal":
                lblProfLiberal.click();
                break;
            case "outros":
                lblOutros.click();
                break;
            case "aposentado":
                lblAposentado.click();
                break;
            case "proprietario":
                lblProprietario.click();
                break;
            case "funcionario publico":
                lblFuncionarioPublico.click();
                break;
            case "universitario":
                lblUniversitario.click();
                break;
            default:
                throw new RuntimeException("Não foi encontrada a ocupação desejada");
        }
    }

    public void inputPhone(String phone) {
        btnCellPhone.click();
        waitUntilElementIsVisible(lblTitleUpdatePhone);
        filds.get(0).clear();
        filds.get(0).sendKeys(phone);

        if (platformNameIsIos()) {
            int heightScreen = driver.manage().window().getSize().getHeight();
            int widthScreen = driver.manage().window().getSize().getWidth();
            new TouchAction<>(driver).tap(new PointOption()
                    .withCoordinates(widthScreen / 2, heightScreen / 2)).perform();
        }
    }

    public void inputEmail(String email) {
        waitUntilElementIsVisible(btnEmail);
        btnEmail.click();
        waitUntilElementIsVisible(lblTitleUpdateEmail);
        filds.get(0).clear();
        filds.get(0).sendKeys(email);

        if (platformNameIsIos()) {
            int heightScreen = driver.manage().window().getSize().getHeight();
            int widthScreen = driver.manage().window().getSize().getWidth();
            new TouchAction<>(driver).tap(new PointOption()
                    .withCoordinates(widthScreen / 2, heightScreen / 2)).perform();
        }
    }

    public void inputZipCode(Map<String, String> address) {
        waitUntilElementIsVisible(btnAddress);
        btnAddress.click();
        waitUntilElementIsVisible(lblTitleUpdateZipCode);
        filds.get(0).clear();
        filds.get(0).sendKeys(address.get("zipCode"));

        if (platformNameIsIos()) {
            int heightScreen = driver.manage().window().getSize().getHeight();
            int widthScreen = driver.manage().window().getSize().getWidth();
            new TouchAction<>(driver).tap(new PointOption()
                    .withCoordinates(widthScreen / 2, heightScreen / 2)).perform();
        }
    }

    public void inputNumber(String number) {
        waitUntilElementIsVisible(lblTitleUpdateAdress);
        filds.get(1).clear();
        filds.get(1).sendKeys(number);

        if (platformNameIsIos()) {
            int heightScreen = driver.manage().window().getSize().getHeight();
            int widthScreen = driver.manage().window().getSize().getWidth();
            new TouchAction<>(driver).tap(new PointOption()
                    .withCoordinates(widthScreen / 2, heightScreen / 2)).perform();
        }
    }

    public void inputAdress(Map<String, String> address, boolean isZipCodeUnique) {
        waitUntilElementIsVisible(lblTitleUpdateAdress);

        if (isZipCodeUnique) {
            filds.get(0).sendKeys(address.get("street"));
            filds.get(1).sendKeys(address.get(NUMBER));
            filds.get(2).sendKeys(address.get(COMPLEMENT));
            filds.get(THREE).sendKeys(address.get("neighborhood"));
        } else {
            filds.get(1).sendKeys(address.get(NUMBER));
            filds.get(2).sendKeys(address.get(COMPLEMENT));
        }

        if (platformNameIsIos()) {
            int heightScreen = driver.manage().window().getSize().getHeight();
            int widthScreen = driver.manage().window().getSize().getWidth();
            new TouchAction<>(driver).tap(new PointOption()
                    .withCoordinates(widthScreen / 2, heightScreen / 2)).perform();
        }
    }

    public void validateProposalStatus(String status) {
        switch (status.toUpperCase()) {
            case "APPROVED":
                isElementVisible(lblProposalApproved);
                btnLetsCreatePassword.click();
                break;
            case "DENIED":
                isElementVisible(lblProposalDenied);
                btnBeBackLater.click();
                break;
            case "ANALYSIS":
                isElementVisible(lblProposalAnalysis, TIME_SEC_ANALYSIS_PROPOSAL);
                btnTryLater.click();
                break;
            default:
                System.out.println("proposal type not found");
                break;
        }
    }

    public void waitPollingForAprrovedProposal() throws InterruptedException {
        TimeUnit.SECONDS.sleep(MathUtil.TWENTY_EIGHT);
    }

    public String validateAccountApprovedScreen() {
        waitUntilElementIsVisible(lbTitleApprovedProposal);
        String text = lbSubtitleApprovedProposal.getText();

        return text;
    }

    public String validateAccountApprovedScreenMigration() {
        waitUntilElementIsVisible(lbTitleApprovedProposal);
        String text = lbSubtitleApprovedProposal.getText();

        return text;
    }

    public String validateCancelPopupMessage() {
        waitUntilElementIsVisible(lblTitlePopupMessage);
        String text = lblSubTitlePopupMessage.getText();

        return text;
    }

    public boolean validateAccountAprovedScreenMultipleCard() {
        isElementVisible(lbTitleApprovedProposal);

        return true;
    }

    public void clickBtnLetsGo() {
        btnLetsGo.click();
    }

    public String validateCostumerDetailsTitle() {
        waitUntilElementIsVisible(lbCostumerDetails);
        String text = lbCostumerDetails.getText();

        return text;
    }

    public void clickBtnSaveAndContinue() {
        waitUntilElementIsVisible(btnSaveAndContinue);
        btnSaveAndContinue.click();
    }
}
