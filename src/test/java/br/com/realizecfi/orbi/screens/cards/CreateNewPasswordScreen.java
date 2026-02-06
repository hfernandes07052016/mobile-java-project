package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.Keys;
import java.util.List;

public class CreateNewPasswordScreen extends BaseScreen {

    private static final Integer PASSWORD_INPUT_TEXT_SIZE = 4;

    @iOSXCUITFindBy(accessibility = "odLabel.regular20")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement screenTitle;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/passwordLegend")
    private MobileElement screenDescription;

    @iOSXCUITFindBy(accessibility = "change.password.primaryButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnChangePassword;

    @iOSXCUITFindBy(accessibility = "Como criar uma senha válida e segura")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/showTips")
    private MobileElement toolTipSafetyPassword;

    @iOSXCUITFindBy(accessibility = "odLabel.regular14")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odTvError")
    private MobileElement invalidPasswordTxt;

    //Modal Sucesso Troca Senha
    @iOSXCUITFindBy(accessibility = "image.alert.modal.image")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imageView")
    private MobileElement modalImageSuccessPasswordChanged;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/headingBottomSheet_tvTitle")
    private MobileElement modalTitlePasswordChanged;

    @iOSXCUITFindBy(accessibility = "image.alert.modal.text")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement modalTextPasswordChanged;

    @iOSXCUITFindBy(accessibility = "icnClose")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgCloseBottomsheetError")
    private MobileElement btnCloseModal;

    /*
     * TELA BIOMETRIA - SO ANDROID - VAI SER REMOVIDA
     */
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnBiometria;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement txtBiometria;

    public void waitLoadScreen() {
        waitUntilElementIsVisible(screenDescription);
    }

    public Boolean isScreenTitleDisplayed() {
        waitLoadScreen();

        return screenTitle.isDisplayed();
    }

    public Boolean isBtnChangePasswordDisplayed() {
        return btnChangePassword.isDisplayed();
    }

    public Boolean isToolTipSafetyPasswordDisplayed() {
        return toolTipSafetyPassword.isDisplayed();
    }

    public Boolean isInvalidPasswordMessageDisplayed() {
        return invalidPasswordTxt.isDisplayed();
    }

    public String getInvalidPasswordText() {
        return invalidPasswordTxt.getText().replace("\n", " ");
    }

    public Boolean isImageModalPasswordChangedDisplayed() {
        return modalImageSuccessPasswordChanged.isEnabled();
    }

    public Boolean isModalTitlePasswordChangedDisplayed() {
        return modalTitlePasswordChanged.isDisplayed();
    }

    public String getModalTitlePasswordChangedText() {
        return modalTitlePasswordChanged.getText();
    }

    public Boolean isModalTextPasswordChangedDisplayed() {
        return modalTextPasswordChanged.isDisplayed();
    }

    public String getModalTextPasswordChangedText() {
        return modalTextPasswordChanged.getText();
    }

    public void closeModalPasswordChanged() {
        btnCloseModal.click();
    }

    public void clickChangePasswwordBtn() {
        btnChangePassword.click();
    }

    public void inputPasswordAsList(List<String> listPassword) {
        for (int i = 0; i < listPassword.size(); i++) {
            driver.getKeyboard().sendKeys(listPassword.get(i));
        }
    }

    public void clearPasswordInput() {
        int passwordInputText = PASSWORD_INPUT_TEXT_SIZE;
        for (int i = 0; i < passwordInputText; i++) {
            driver.getKeyboard().sendKeys(Keys.BACK_SPACE);
        }
    }

    public static List<String> getBirthYearAsList(String birthDate, List<String> listaDataNascimento) throws Exception {
        List<String> listAnoNascimento;

        if ("year".equals(birthDate)) {
            listAnoNascimento = List.of(listaDataNascimento.get(0));
        } else if ("month".equals(birthDate)) {
            listAnoNascimento = List.of(listaDataNascimento.get(1));
        } else if ("day".equals(birthDate)) {
            listAnoNascimento = List.of(listaDataNascimento.get(2));
        } else {
            throw new Exception("Informar opcao correta");
        }

        return listAnoNascimento;
    }

    public static List<String> getBirthDateAsList(List<String> listBirthDate) {
        List<String> birthDateAsList = List.of(listBirthDate.get(0).split("(?<=\\G.{" + 1 + "})"));

        return birthDateAsList;
    }

    public void clickOnTakePicture() {
        waitUntilElementIsVisible(txtBiometria);
        btnBiometria.click();
    }
}
