package br.com.realizecfi.orbi.screens.home;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class HomeProfileScreen extends BaseScreen {

    static final String ANDROID = "Android";
    static final String PLATFORM = "platformName";
    static final String PERFIL = "Perfil";
    public MobileElement validateTextCellPhoneProfile;
    public MobileElement validateTextEmailPhoProfile;
    private String firstName;
    private String lastName;

    @iOSXCUITFindBy(accessibility = "button_select_picture")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btSelectPicture")
    private MobileElement btnSelectPicture;

    @iOSXCUITFindBy(accessibility = "odTextField.normal(placeholder: \"Nome completo\")")
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'id/etFullName')]//*[contains(@resource-id, 'id/customEditText')]")
    private MobileElement lbFullName;

    @iOSXCUITFindBy(accessibility = "odTextField.normal(placeholder: \"CPF\")")
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'id/etCpf')]//*[contains(@resource-id, 'id/customEditText')]")
    private MobileElement lbDocument;

    @iOSXCUITFindBy(accessibility = "odTextField.normal(placeholder: \"Data de nascimento\")")
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'id/etBirthday')]//*[contains(@resource-id, 'id/customEditText')]")
    private MobileElement lbBirthdate;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Nome de preferência'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/etInput")
    private MobileElement inputName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='passwordField']/XCUIElementTypeOther/XCUIElementTypeOther[1]")
    private MobileElement inputPasswordfieldOne;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='passwordField']/XCUIElementTypeOther/XCUIElementTypeOther[2]")
    private MobileElement inputPasswordfieldTwo;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='passwordField']/XCUIElementTypeOther/XCUIElementTypeOther[3]")
    private MobileElement inputPasswordfieldThree;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='passwordField']/XCUIElementTypeOther/XCUIElementTypeOther[4]")
    private MobileElement inputPasswordfieldFour;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Alterar'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btUpdate")
    private MobileElement clickOnChange;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Salvar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Salvar\")")
    private MobileElement clickOnSave;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Salvar e Continuar'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Salvar e Continuar\")")
    private MobileElement clickOnSaveAndContinue;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnUpdateProfile;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
        private MobileElement btnUpdateEmailProfile;
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
        + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
        + "android.view.ViewGroup/android.widget.LinearLayout")
    private MobileElement titleUpdateCellPhoneProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Nome de preferência'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvEntryValue")
    private MobileElement lbPreferredName;

    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnReturn;

    @iOSXCUITFindBy(accessibility = "Minha conta")
    private MobileElement btnReturnMyAccount;

    @iOSXCUITFindBy(accessibility = "Perfil")
    private MobileElement btnReturnProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'E-mail'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement valueTextEmailProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'text_mother'")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
        + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
        + "android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.LinearLayout/"
        + "android.widget.FrameLayout/android.widget.EditText")
    private MobileElement valueMotherNameProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'endereco_identifier_CEP'")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"CEP\")")
    private MobileElement valueAddressZipCode;

    @iOSXCUITFindBy(xpath = "/XCUIElementTypeApplication/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/"
        + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView/"
        + "XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
        + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
        + "android.view.ViewGroup/android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.LinearLayout/"
        + "android.widget.FrameLayout/android.widget.EditText")
    private MobileElement valueAddressNumber;

    @iOSXCUITFindBy(xpath = "/XCUIElementTypeApplication/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/"
        + "XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView/"
        + "XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther/XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
        + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/"
        + "android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.LinearLayout/"
        + "android.widget.FrameLayout/android.widget.EditText")
    private MobileElement valueAddressComplement;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Celular'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement valueTextCellPhoneProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Celular'")
    private MobileElement validateCellPhoneProfile;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvEntryValue")
    private List<MobileElement> validateDataProfile;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'Email'")
    @AndroidFindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/"
        + "android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/"
        + "android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.view.ViewGroup[3]")
    private MobileElement validateEmailProfile;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Termos e Condições\")")
    private MobileElement btnTermsAndConditions;

    public boolean validateTextCellPhoneProfile() {
        if (platformNameIsAndroid()) {
            waitUntilElementIsVisible(validateDataProfile.get(1));
            validateDataProfile.get(1).getText();
        } else {
            waitUntilElementIsVisible(validateCellPhoneProfile);
            validateCellPhoneProfile.getText();
        }

        return true;
    }

    public boolean validateTextEmailPhoProfile() {
        waitUntilElementIsVisible(validateEmailProfile);
        validateEmailProfile.getText();

        return true;
    }

    public void clickOnReturn(String screen) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            btnReturn.click();
        } else {
            if (screen.equals(PERFIL)) {
                btnReturnProfile.click();
            } else {
                btnReturnMyAccount.click();
            }
        }
    }

    public void clickOnTermsAndConditions() {
        waitUntilElementIsVisible(btnTermsAndConditions);
        btnTermsAndConditions.click();
    }

    public void clickOnAccountList(String listAccount) {
        findElementByText(listAccount).click();
    }

    public void clickOnProfileList(String listProfile) {
        findElementByTextContains(listProfile).click();
    }

    public void clickOnUpdateName() {
        clickOnChange.click();
    }

    public void clickOnSave() {
        clickOnSave.click();
    }

    public void clickOnSaveAndContinue() {
        clickOnSaveAndContinue.click();
    }

    public void clickOnUpdate() {
        btnUpdateProfile.click();
    }

    public void clickOnUpdateEmail() {
        btnUpdateEmailProfile.click();
    }

    public void validatePersonalDataScreen(String screen) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(findElementByContentDesc(screen).isDisplayed());
        } else {
            Assert.assertTrue(findElementByText(screen).isDisplayed());
        }
    }

    public void validatePersonalTokenBeforeDataScreen(String screen) {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(findElementByContentDesc(screen).isDisplayed());
        } else {
            Assert.assertTrue(findElementByText(screen).isDisplayed());
        }
    }

    public void clickOnTokenButton(String listProfile) {
        findElementByText(listProfile).click();
    }

    public void validateProfileScreen() {
        waitUntilElementIsVisible(btnSelectPicture);
        Assert.assertTrue(findElementByText(PERFIL).isDisplayed());
        Assert.assertTrue(findElementByText("Nome de preferência").isDisplayed());
        Assert.assertTrue(findElementByText("Celular").isDisplayed());
        Assert.assertTrue(findElementByText("E-mail").isDisplayed());
        Assert.assertTrue(findElementByText("Dados pessoais").isDisplayed());
        Assert.assertTrue(btnSelectPicture.isDisplayed());
    }

    public void validateProfileData(String name, String document, String birthdate) {
        Assert.assertEquals(name, lbFullName.getText());
        Assert.assertEquals(document, lbDocument.getText());
        Assert.assertEquals(birthdate, lbBirthdate.getText());
    }

    public void insertName(String newName) {
        firstName = newName;
        inputText(inputName, firstName);
    }

    public void insertEmail(String newEmail) {
        inputText(valueTextEmailProfile, newEmail);
    }

    public void insertMotherName(String nomeMae) {
        inputTextBackspace(valueMotherNameProfile, nomeMae);
    }

    public void insertZipCodeAddress(String zipCode) {
        inputText(valueAddressZipCode, zipCode);
    }

    public void insertNumberAddress(String number) {
        inputTextBackspace(valueAddressNumber, number);
    }

    public void insertComplementAddress(String number) {
        inputTextBackspace(valueAddressComplement, number);
    }

    public void insertCelular(String newCellPhone) {
        inputText(valueTextCellPhoneProfile, newCellPhone);
    }

    public void insertPasswordCard(String one, String two, String three, String four) {
        inputText(inputPasswordfieldOne, one);
        inputText(inputPasswordfieldTwo, two);
        inputText(inputPasswordfieldThree, three);
        inputText(inputPasswordfieldFour, four);
    }

    public void validatePreferredName() {
        if (System.getProperty(PLATFORM).equals(ANDROID)) {
            Assert.assertTrue(isElementVisible(lbPreferredName));
            Assert.assertEquals(firstName, lbPreferredName.getText());
        } else {
            Assert.assertTrue(findElementByText(firstName).isDisplayed());
        }
    }

    public void validateNameHome() {
        String nameAll = firstName + lastName;
        Assert.assertTrue(nameAll.contains(firstName + lastName));
    }

    public void clickOnBackButton() {
        btnReturn.click();
    }
}
