package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;

import java.util.List;

public class TransferBankAccountScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Não tenho a chave do destinatário'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonTransferBankAccount")
    private MobileElement btnTransferBankAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.numeric(placeholder: \"Agência\")'")
    private MobileElement inputAgency;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Tipo de conta'")
    private MobileElement inputAccountType;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Conta pagamento'")
    private MobileElement paymentAccountValue;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.numeric(placeholder: \"Conta e dígito\")'")
    private MobileElement inputAccount;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.document'")
    private MobileElement inputCpfCnpj;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odTextField.normal(placeholder: \"Nome completo\")'")
    private MobileElement inputFullName;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.bold16'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTitle")
    private MobileElement titleListBank;

    @iOSXCUITFindBy(iOSNsPredicate = "value CONTAINS 'Buscar pelo nome ou código'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/search_field")
    private MobileElement inputSearch;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Realize CFI 27351731'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement selectBank;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeTable/XCUIElementTypeCell")
    private MobileElement selectCurrentBank;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Preencha os dados da conta'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement titleToolbar;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private List<MobileElement> inputAccountData;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/legend")
    private List<MobileElement> selectAccountType;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'manualTransferAccountContinueButton'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Preencha os dados da conta'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement tlTittle;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private List<MobileElement> btnSeeReceipt;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvMessage")
    private MobileElement tvMsg;

    public void clickOnButtonTransferBankAccount() {
        btnTransferBankAccount.click();
        waitUntilElementIsVisible(titleListBank);
    }

    public void inputBank(String bankName) {
        inputSearch.sendKeys(bankName);
    }

    public void clickBankSelect() {
        if (platformNameIsAndroid()) {
            selectBank.click();
        } else {
            selectCurrentBank.click();
        }
    }

    public void clickTittle() {
        titleToolbar.click();
    }

    public void setValueAccount(int aux, String value) {
        inputAccountData.get(aux).sendKeys(value);
    }

    public void selectfield(int aux) {
        inputAccountData.get(aux).click();
    }

    public void selectValueAccountType(int aux, int value) {
        inputAccountData.get(aux).click();
        selectAccountType.get(value).click();
    }

    public void verifyContinueBtn() {
        btnContinue.isDisplayed();
        Assert.assertTrue(btnContinue.isEnabled());
    }

    public void continueTransaction() {
        btnContinue.click();
    }

    public String getTitle() {
        waitUntilElementIsVisible(tlTittle);

        if (platformNameIsAndroid()) {
            return tlTittle.getAttribute("content-desc");
        } else {
            return tlTittle.getText();
        }
    }

    public MobileElement getTitleElement() {
        waitUntilElementIsVisible(tlTittle);

        return tlTittle;
    }

    public String getListBank() {
        waitUntilElementIsVisible(titleListBank);

        return titleListBank.getText();
    }

    public String getSelectBank() {
        waitUntilElementIsVisible(selectBank);

        return selectBank.getText();
    }

    public void verificarBtnComprovante() {
        waitUntilElementIsVisible(btnSeeReceipt.get(0));
    }

    public void clickReceiptBtn() {
        btnSeeReceipt.get(0).click();
        waitUntilElementIsVisible(tvMsg);
    }

    public void setValueAgency(String value) {
        waitUntilElementIsClickable(inputAgency);
        inputAgency.click();
        inputAgency.sendKeys(value);
    }

    public void setValueAccountNumber(String value) {
        waitUntilElementIsClickable(inputAccount);
        inputAccount.sendKeys(value);
    }

    public void setValueCpfCnpj(String value) {
        inputCpfCnpj.sendKeys(value);
    }

    public void setValueName(String value) {
        inputFullName.sendKeys(value);
    }

    public void selectAccountType() {
        //a iteração com o input acontece depois do segundo clique
        inputAccountType.click();
        inputAccountType.click();
        waitUntilElementIsClickable(paymentAccountValue);
        paymentAccountValue.click();
    }

    public void setBtnSeeReceipt(List<MobileElement> btnSeeReceipt) {
        this.btnSeeReceipt = btnSeeReceipt;
    }
}
