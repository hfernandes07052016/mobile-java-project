package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SimulationResultScreen extends BaseScreen {
    private static final double SIZE_WIDTH = 0.39;
    private static final double SIZE_HEIGHT = 0.61;
    private static final double OFFSETFINAL = 0.39;

    Dimension size;

    @iOSXCUITFindBy(accessibility = "IOF")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_iof")
    private MobileElement labelIof;

    @iOSXCUITFindBy(accessibility = "Parcelas")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_installments")
    private MobileElement labelInstallments;

    @iOSXCUITFindBy(accessibility = "Términodopagamento")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_end_of_payment_date")
    private MobileElement endOfPaymentDate;

    @iOSXCUITFindBy(accessibility = "simulationResultQWFirstInstallmentLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_payment_condition")
    private MobileElement paymentCondition;

    @iOSXCUITFindBy(accessibility = "Vencimento1ªparcela")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_first_installment")
    private MobileElement fistInstallment;

    @iOSXCUITFindBy(accessibility = "Taxadejuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_interest_rate")
    private MobileElement interestRate;

    @iOSXCUITFindBy(accessibility = "Totaldejuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_total_interest")
    private MobileElement totalInterest;

    @iOSXCUITFindBy(accessibility = "Cancelar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_cancel")
    private MobileElement btnCancel;

    @iOSXCUITFindBy(accessibility = "Não")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError1")
    private MobileElement btnNo;

    @iOSXCUITFindBy(accessibility = "simulationResultQWHireButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_next")
    private MobileElement btnNext;

    @iOSXCUITFindBy(accessibility = "Sim")
    private MobileElement btnclickYes;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError2")
    private MobileElement btnYes;

    @iOSXCUITFindBy(accessibility = "alert.modal.textLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtMessageBottomsheetError")
    private MobileElement textBottomSheet;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/rvDetails")
    private MobileElement rvSimulationDetais;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtLabel")
    private MobileElement label;

    @iOSXCUITFindBy(accessibility = "Barra de rolagem vertical, 2 páginas")
    private MobileElement scroll;

    public Boolean isWithdrawValueDisplayed() {
        return verifyDetailElementsDisplayed("Valor do saque", "IOF", "Término do pagamento",
                "Parcelas", "Vencimento 1ª parcela", "Taxa de juros", "Total de juros",
                "Custo Efetivo Total (CET)", "Total a pagar");
    }

    private boolean verifyDetailElementsDisplayed(final String... labelTexts) {
        final List<MobileElement> labelElements = rvSimulationDetais.findElements(
                By.className("android.view.ViewGroup")).stream()
                .map(detailElement -> detailElement.findElement(By.id("br.com.realizecfi.orbi.hml:id/txtLabel")))
                .collect(Collectors.toList());

        final List<String> labelTextList = Arrays.asList(labelTexts);

        return labelElements.stream()
                .allMatch(labelElement -> labelElement.isDisplayed() && labelTextList.contains(labelElement.getText()));
    }

    public void clickYes() {
        btnYes.findElement(By.id("br.com.realizecfi.orbi.hml:id/button")).click();
    }

    public void clickNext() {
        waitUntilElementIsVisible(btnNext);

        btnNext.click();
    }

    public void clickNo() {
        btnNo.click();
    }

    public void clickBtnYes() {
        btnclickYes.click();
    }

    public Boolean isPaymentConditionDisplayed() {
        waitUntilElementIsVisible(paymentCondition);

        return paymentCondition.isDisplayed();
    }

    public Boolean isEndOfPaymentDate() {
        return endOfPaymentDate.isDisplayed();
    }

    public Boolean isIofDisplayed() {
        return labelIof.isDisplayed();
    }

    public Boolean isfistInstallmentDisplayed() {
        return fistInstallment.isDisplayed();
    }

    public Boolean isInstallmentsDisplayed() {
        return labelInstallments.isDisplayed();
    }

    public Boolean isInterestRateDisplayed() {
        return interestRate.isDisplayed();
    }

    public Boolean isTotalInterestDisplayed() {
        return totalInterest.isDisplayed();
    }

    public Boolean isFirstInstallmentDueDateDisplayed() {
        return fistInstallment.isDisplayed();
    }

    public void clickCancel() {
        btnCancel.click();
    }

    public void swipeToDownbtnCancel() {
        size = driver.manage().window().getSize();

        int xOffsetOrigin = (int) (size.width * SIZE_WIDTH);
        int yOffsetOrigin = (int) (size.height * SIZE_HEIGHT);
        int yOffsetFinal = (int) (size.height * OFFSETFINAL);

        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);
    }

    public String textBottomSheet() {
        return textBottomSheet.getText();
    }
}
