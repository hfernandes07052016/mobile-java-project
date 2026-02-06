package br.com.realizecfi.orbi.screens.quickWithDrawal;

import br.com.realizecfi.orbi.screens.BaseScreen;
import com.google.common.collect.Sets;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ResultOfHiringScreen extends BaseScreen {
    private static final double SIZE_WIDTH = 0.20;
    private static final double SIZE_HEIGHT = 0.80;
    private static final double OFFSETFINAL = 0.20;
    private static final int VISIBLE_ELEMENTS_SCOUNT = 5;

    Dimension size;
    @iOSXCUITFindBy(accessibility = "Finalizar a contratação")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_conclude")
    private MobileElement btnConclude;

    @iOSXCUITFindBy(accessibility = "Detalhes do Custo Efetivo Total (CET)")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_cet_details")
    private MobileElement cetDetails;

    @iOSXCUITFindBy(accessibility = "withdrawalConditionsQWAgreementSwitch")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cb_read_and_accepted")
    private MobileElement accepted;

    @iOSXCUITFindBy(accessibility = "withdrawalConditionsQWSimulateAgainButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_simulate_again")
    private MobileElement simulateAgain;

    @iOSXCUITFindBy(accessibility = "Taxadejuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_interest_rate")
    private MobileElement interestRate;

    @iOSXCUITFindBy(accessibility = "ValordoIOF")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_iof")
    private MobileElement labelIof;

    //detalhes cet

    @iOSXCUITFindBy(accessibility = "cetDetailsQWPaymentInfoLabel")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_debt_details")
    private MobileElement labelDebtDetails;

    @iOSXCUITFindBy(accessibility = "IOF(c²)")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_iof")
    private MobileElement labelIofCet;

    @iOSXCUITFindBy(accessibility = "TarifadeRetiradanoPaís(c¹)")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_tariff")
    private MobileElement labelTariff;

    @iOSXCUITFindBy(accessibility = "Despesasdeconcessão(c¹+c²)")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_debt_concession")
    private MobileElement labelDebtConcession;

    @iOSXCUITFindBy(accessibility = "Totaldejuros")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_total_interest")
    private MobileElement labelTotalInterest;

    @iOSXCUITFindBy(accessibility = "Totalapagar")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_label_total_to_pay")
    private MobileElement labelTotalPay;

    //@iOSXCUITFindBy(accessibility ="")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement close;

    @iOSXCUITFindBy(accessibility = "cetDetailsQWCloseBottomButton")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btn_close")
    private MobileElement btnClose;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/rvResult")
    private MobileElement rvResult;
    // tela validação de senha
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/title")
    private MobileElement titlePassword;

    public void waitBtnConclude() {
        waitUntilElementIsVisible(btnConclude);
    }

    public Boolean isBtnConcludeDisplayed() {
        waitBtnConclude();

        return btnConclude.isDisplayed();
    }

    public Boolean isCetDetailsDisplayed() {
        return cetDetails.isDisplayed();
    }

    public Boolean isLabelDebtConcessionDisplayed() {
        return labelDebtConcession.isDisplayed();
    }

    public Boolean isLabelTotalInterestDisplayed() {
        return labelTotalInterest.isDisplayed();
    }

    public Boolean isLabelTotalPayDisplayed() {
        return labelTotalPay.isDisplayed();
    }

    public void swipeToDownCetDetails() {
        size = driver.manage().window().getSize();

        int xOffsetOrigin = (int) (size.width * SIZE_WIDTH);
        int yOffsetOrigin = (int) (size.height * SIZE_HEIGHT);
        int yOffsetFinal = (int) (size.height * OFFSETFINAL);
        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);
    }

    public Boolean isReadAndAcceptedDisplayed() {
        waitUntilElementIsVisible(accepted);

        return accepted.isDisplayed();
    }

    public Boolean isLabelTariffisDisplayed() {
        return labelTariff.isDisplayed();
    }

    public void clickSimulateAgain() {
        simulateAgain.click();
    }

    public void clickCetDetails() {
        cetDetails.click();
    }

    public void clickAccepted() {
        waitUntilElementIsVisible(accepted);
        accepted.click();
    }

    public void clickBtnConclude() {
        btnConclude.click();
    }

    public void validateTextPassaword(String text) {
        Assert.assertTrue(titlePassword.getText().contains(text));
    }

    public Boolean isDetailsCetDisplayed() {
        Set<String> labels = Sets.newHashSet(
                "Valor devido na contratação (a)",
                "Valor do saque (b)",
                "Tarifa de Retirada no País (c¹)",
                "IOF (c²)",
                "Despesas de concessão (c¹+c²)",
                "Parcelas",
                "Vencimento 1ª parcela",
                "Término do pagamento",
                "Taxa de juros",
                "Total de juros",
                "CET",
                "Total a pagar");

        Set<String> detailElements = findDetailElements();

        return detailElements.equals(labels);
    }

    private Set<String> findDetailElements() {
        List<MobileElement> visibleElements = getGroups()
                .limit(VISIBLE_ELEMENTS_SCOUNT)
                .collect(Collectors.toList());

        List<String> visibleLabels = visibleElements.stream()
                .map(this::getLabelText)
                .collect(Collectors.toList());

        swipeToDownCetDetails();

        List<String> visibleAfterSwipeLabels = getGroups()
                .filter(element -> !visibleElements.contains(element))
                .map(this::getLabelText)
                .collect(Collectors.toList());

        return Stream.concat(visibleLabels.stream(), visibleAfterSwipeLabels.stream())
                .collect(Collectors.toSet());
    }

    private Stream<MobileElement> getGroups() {
        return rvResult.findElements(By.className("android.view.ViewGroup")).stream();
    }

    private String getLabelText(MobileElement parent) {
        return parent.findElement(By.id("br.com.realizecfi.orbi.hml:id/txtLabel")).getText();
    }
}
