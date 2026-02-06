package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.junit.Assert;

public class InserirValorTransferenciaScreen extends BaseScreen {

    private static final String DASH = "-";
    private static final int BALANCE_NUMBER = 3;
    private String balanceText;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement titleValorTranferencia;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtBalanceBalanceCardView")
    private MobileElement balance;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement customEditValor;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgHideShowBalanceCardView")
    private MobileElement btnShowBalance;

    public void validateTitleValueTransaction(String title) {
        Assert.assertTrue(isElementVisible(titleValorTranferencia));
        Assert.assertEquals(title, titleValorTranferencia.getAttribute("content-desc"));
    }

    public void validateBalance(String balanceExpected) {
        balanceText = this.balance.getText();
        int cont = 1;

        while (balanceText.contains(DASH) & cont <= BALANCE_NUMBER) {
            cont = cont + 1;
            clickOnShowBalance();
            balanceText = this.balance.getText();
        }

        Assert.assertEquals(balanceExpected, balanceText);
    }

    public void verifyBalanceIsVisible() {
        waitUntilElementIsVisible(balance);
        balanceText = this.balance.getText();
        int cont = 1;

        while (balanceText.contains(DASH) & cont <= BALANCE_NUMBER) {
            cont = cont + 1;
            clickOnShowBalance();
            balanceText = this.balance.getText();
        }

        Assert.assertFalse("Não retornou o valor do saldo", balanceText.contains(DASH));
    }

    public void clickOnShowBalance() {
        btnShowBalance.click();
    }

    public void validateValueVisible() {
        Assert.assertTrue(isElementVisible(customEditValor));
    }

    public String inputValue(String valor) {
        inputText(customEditValor, valor);

        return valor;
    }
}
