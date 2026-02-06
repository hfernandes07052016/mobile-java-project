package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.Dimension;

public class InformeDeRendimentosScreen extends BaseScreen {

    private static final double SIZE_01 = 0.20;
    private static final double SIZE_02 = 0.80;
    private static final String BALANCE_YEAR = "31/12/";

    @iOSXCUITFindBy(accessibility = "Consultar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnConfirm;

    @iOSXCUITFindBy(accessibility = "Ano base")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/customEditText")
    private MobileElement selectIncomeReportYear;

    public void selectYear(String year) {
        selectIncomeReportYear.click();
        findElementByText(year).click();
    }

    public void clickOnConfirm() {
        btnConfirm.click();
    }

    public void checkIncomeInfos(String name, String cpf, String agencia, String conta, String ano) {
        findElementByText("Realize Crédito, Financiamento e Investimento S.A.");
        findElementByText("27.351.731/0001-38");
        findElementByText(name).isDisplayed();
        findElementByText(cpf).isDisplayed();

        Dimension size = driver.manage().window().getSize();
        int xOffsetOrigin = (int) (size.width * SIZE_01);
        int yOffsetOrigin = (int) (size.height * SIZE_02);
        int yOffsetFinal = (int) (size.height * SIZE_01);
        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);

        findElementByText(agencia);
        findElementByText(conta);
        findElementByTextContains(BALANCE_YEAR + ano);
        findElementByTextContains(BALANCE_YEAR + (Integer.parseInt(ano) - 1));
    }
}
