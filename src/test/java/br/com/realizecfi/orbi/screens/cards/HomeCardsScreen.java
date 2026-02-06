package br.com.realizecfi.orbi.screens.cards;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.junit.Assert;
import org.openqa.selenium.Dimension;
import java.util.ArrayList;
import java.util.List;

public class HomeCardsScreen extends BaseScreen {

    private static final double SIZE_WIDTH = 0.40;
    private static final double SIZE_HEIGHT = 0.50;
    private static final double OFFSETFINAL = 0.31;

    Dimension size;

    @iOSXCUITFindBy(iOSNsPredicate = "label == \"Virtual da conta\"")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement txtVirtualCardDescription;

    @iOSXCUITFindBy(accessibility = "label_avaliable_amount_limit")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvAvailableLimit")
    private MobileElement txtAvaliableLimit;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTypeInvoiceResume")
    private MobileElement txtLimiteDispo;

    @iOSXCUITFindBy(accessibility = "label.open.amount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceInformationValue")
    private MobileElement txtValorFaturaAberta;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/accountInvoiceInformation")
    private MobileElement lbInvoiceOpenInformation;

    @iOSXCUITFindBy(accessibility = "label.expiration")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceInformationMonth")
    private MobileElement txtDescriptionOpenedInvoiceDate;

    @iOSXCUITFindBy(accessibility = "verical.item.labelTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/label")
    private MobileElement txtVirtualCreditCardTitle;

    @iOSXCUITFindBy(accessibility = "verical.item.labelDescription")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/description")
    private MobileElement txtVirtualCreditCardDescription;

    @iOSXCUITFindBy(accessibility = "verical.item.iconView")
    private MobileElement iconVirtualCreditCard;

    @iOSXCUITFindBy(accessibility = "closed_invoice_amount")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceResumeValue")
    private MobileElement txtValorFaturaFechada;

    @iOSXCUITFindBy(accessibility = "closed_invoicebutton_pay")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnButton")
    private MobileElement btnPagarFatura;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/progressba")
    private MobileElement progressLimitBar;

    @iOSXCUITFindBy(accessibility = "closed_invoice_title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTypeInvoiceResume")
    private MobileElement txtFaturaFechada;

    @iOSXCUITFindBy(accessibility = "closed_invoicedue_date")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvInvoiceResumeDate")
    private MobileElement txtDescriptionClosedInvoiceDate;

    @iOSXCUITFindBy(accessibility = "horizontal_menu")
    private MobileElement horizontalMenuElement;

    //CARROSEL CARTOES

    @iOSXCUITFindBy(accessibility = "Meu Cartão")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardView")
    private MobileElement meuCartaoElement;

    @iOSXCUITFindBy(accessibility = "imageCardFlag")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/imgBrandCard")
    private MobileElement txtCardFlag;

    @iOSXCUITFindBy(accessibility = "labelCardName")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDescriptionTypeCard")
    private MobileElement txtCardName;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='odImageView'])[2]")
    private MobileElement iconCardBlocked;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cardView")
    private MobileElement cardView;

    @iOSXCUITFindBy(accessibility = "downloadInvoiceButton")
    @AndroidFindBy(accessibility = "Recibo")
    private MobileElement invoicePDF;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDescriptionTypeCard")
    private MobileElement typeCard;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Meu Cartão\")")
    private MobileElement textMyCard;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDescriptionTypeCard")
    private MobileElement textOrbiBank;

    @iOSXCUITFindBy(accessibility = "labelCardNumber")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvNumberCard")
    private MobileElement txtMCFinalNumber;

    @iOSXCUITFindBy(accessibility = "iconView.empty.state")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/ic_icon_alert")
    private MobileElement informationSymbol;

    @iOSXCUITFindBy(accessibility = "labelTitle.empty.state")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvTitleCardNotAvailable")
    private MobileElement txtNoAvailableCard;

    @iOSXCUITFindBy(accessibility = "labelDescription.empty.state")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvDescription")
    private MobileElement txtNoAvailableCardDescription;

    // Texto Ver Fatura
    @iOSXCUITFindBy(accessibility = "Ver fatura")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvViewInvoice")
    private MobileElement txtVerFatura;

    // CARD FATURA
    @iOSXCUITFindBy(id = "horizontal_menu_card_title")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/txtTitleFeatureCarousel")
    private List<MobileElement> btnCarouselInvoice;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Fatura Fechada'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/viewInvoiceResume")
    private MobileElement blocoFaturaFechada;

    @iOSXCUITFindBy(accessibility = "lblTransactionTitle")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/transactionsList")
    private MobileElement itemTransacaoRecente;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='lblTransactionAmount'])")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvValueTransactionItem")
    private List<MobileElement> valorTransacoes;

    @iOSXCUITFindBy(accessibility = "button_show_hide_amount")
    @AndroidFindBy(accessibility = "Orbi-AUTOMATION-HML")
    private MobileElement btnShowHidenObriInformation;

    // TODO VER ELEMENTO
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText['label == R$ 584,78']")
    private MobileElement valorLimite;

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBestPurchaseDay")
    private MobileElement bestShoppingDayNumber;

    @iOSXCUITFindBy(id = "label_best_buy_date_description")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tvBestPurchaseDay")
    private MobileElement bestShoppingDay;

    private void waitLoadScreen() {
        waitUntilElementIsVisible(horizontalMenuElement);
        //TODO Home de Cards esta quebrando para clientes novos que nao possuem fatura fechada
        // temos tarefa comprometida para ajustar na task-225644
        //waitUntilElementIsVisible(txtFaturaFechada);
        //waitUntilElementIsVisible(btnPagarFatura);
    }

    public void openVirtualCardActiovationScreen() {
        waitLoadScreen();
        txtVirtualCardDescription.click();
    }

    public Boolean isAvaliableLimitDisplayed() {
        return txtAvaliableLimit.isDisplayed();
    }

    public void validateAvaliableLimit() {
        waitLoadScreen();
        Assert.assertTrue(txtAvaliableLimit.isEnabled());
    }

    public Boolean isInvoiceOpenedAmountVisible() {
        waitLoadScreen();

        return isElementVisible(txtValorFaturaAberta);
    }

    public Boolean isAvaliableLimitVisible() {
        waitLoadScreen();

        return isElementVisible(txtAvaliableLimit);
    }

    public Boolean isValueInvoiceClosedVisible() {
        waitLoadScreen();

        return isElementVisible(txtValorFaturaFechada);
    }

    public Boolean isRecentTransactionsVisible() {
        return isElementVisible(itemTransacaoRecente);
    }

    public String getValueAvaliableLimit() {
        waitLoadScreen();

        return txtAvaliableLimit.getText();
    }

    public String getOpenedInvoiceTotalValue() {
        waitLoadScreen();

        return txtValorFaturaAberta.getText();
    }

    public String getClosedInvoiceTotalValue() {
        waitLoadScreen();

        return txtValorFaturaFechada.getText();
    }

    public String getDateDescriptionOpenedInvoice() {
        waitLoadScreen();

        return txtDescriptionOpenedInvoiceDate.getText();
    }

    public String getDateDescriptionClosedInvoice() {
        waitLoadScreen();

        return txtDescriptionClosedInvoiceDate.getText();
    }

    public void validateScreenCardHome() {
        waitLoadScreen();
    }

    public void validateValueInvoiceOpened() {
        waitLoadScreen();
        Assert.assertTrue(txtValorFaturaAberta.isDisplayed());
    }

    public void validateValueInvoiceClosed() {
        waitLoadScreen();
        Assert.assertTrue(txtValorFaturaFechada.isDisplayed());
    }

    public void validateInvoiceClosingDate() {
        waitLoadScreen();
        Assert.assertTrue(txtDescriptionOpenedInvoiceDate.isDisplayed());
    }

    public void validateTitleInvoiceClosed(String labelInvoceClosed) {
        waitLoadScreen();
        Assert.assertTrue(txtFaturaFechada.isDisplayed());
        Assert.assertEquals(labelInvoceClosed, txtFaturaFechada.getText());
    }

    public void validateInvoiceClosedDate() {
        waitLoadScreen();
        Assert.assertTrue(txtDescriptionClosedInvoiceDate.isDisplayed());
    }

    public void validateInvoiceCarouseliIsVisible() {
        waitLoadScreen();
        Assert.assertTrue(btnCarouselInvoice.get(0).isDisplayed());
    }

    public List<String> getInvoiceCarouselTitle() {
        waitLoadScreen();
        List<String> lista = new ArrayList<>();

        for (int i = 0; i < btnCarouselInvoice.size(); i++) {
            lista.add(btnCarouselInvoice.get(i).getText());
        }

        return lista;
    }

    public Boolean isCardNameDisplayed() {
        waitLoadScreen();

        return txtCardName.isDisplayed();
    }

    public Boolean isCardViewDisplayed() {
        waitLoadScreen();

        return cardView.isDisplayed();
    }

    public Boolean isInvoicePDFDownload() {
        waitLoadScreen();

        return isElementVisible(invoicePDF);
    }

    public Boolean isTypeCardDisplayed() {
        waitLoadScreen();

        return typeCard.isDisplayed();
    }

    public Boolean isTextCardDisplayed() {
        waitLoadScreen();

        return textMyCard.isDisplayed();
    }

    public Boolean isTextCardOrbiBankDisplayed() {
        waitLoadScreen();

        return textOrbiBank.isDisplayed();
    }

    public Boolean isCardFlagDisplayed() {
        waitLoadScreen();

        return txtCardFlag.isEnabled();
    }

    public Boolean isCardFinalNumberDisplayed() {
        waitLoadScreen();

        return txtMCFinalNumber.isDisplayed();
    }

    public String getCardName() {
        waitLoadScreen();

        return txtCardName.getText();
    }

    public String getCardLastFourDigits() {
        waitLoadScreen();

        return txtMCFinalNumber.getText();
    }

    public void validateFinalNumberMCCard(String finalNumberMcCard) {
        waitLoadScreen();
        Assert.assertTrue(meuCartaoElement.isDisplayed());
        Assert.assertEquals(finalNumberMcCard, txtMCFinalNumber.getText());
    }

    public void openInvoiceClosedScreen() {
        waitLoadScreen();
        Assert.assertTrue(btnPagarFatura.isDisplayed());
        blocoFaturaFechada.click();
    }

    public void openInvoicePaymentScreen() {
        waitLoadScreen();
        btnPagarFatura.click();
    }

    public void validateTransactionsScreen() {
        waitLoadScreen();
        Assert.assertTrue(itemTransacaoRecente.isDisplayed());
    }

    public List<String> getRecentTransactionsAmount() {
        waitLoadScreen();
        swipeToRecentTransactions();

        List<String> lista = new ArrayList<>();

        for (int i = 0; i < valorTransacoes.size(); i++) {
            lista.add(valorTransacoes.get(i).getText());
        }

        return lista;
    }

    public List<String> getTopRecentsTransactionsAmount(List<Object> listRecentTransactionsFromBackend) {
        List<String> listTopRecentTransactions = new ArrayList<>(MathUtil.THREE);

        for (int i = 0; i < listRecentTransactionsFromBackend.size(); i++) {
            listTopRecentTransactions.add(listRecentTransactionsFromBackend.get(i).toString());

            if (listTopRecentTransactions.size() == MathUtil.FOUR) {
                break;
            }
        }

        return listTopRecentTransactions;
    }

    private void swipeToRecentTransactions() {
        size = driver.manage().window().getSize();

        int xOffsetOrigin = (int) (size.width * SIZE_WIDTH);
        int yOffsetOrigin = (int) (size.height * SIZE_HEIGHT);
        int yOffsetFinal = (int) (size.height * OFFSETFINAL);

        swipeTo(xOffsetOrigin, yOffsetOrigin, xOffsetOrigin, yOffsetFinal);
    }

    public void openInvoiceView() {
        waitLoadScreen();
        txtVerFatura.click();
    }

    public void clickShowHidenInformationButton() {
        waitLoadScreen();
        btnShowHidenObriInformation.click();
    }

    public void isBestShoppingDayNumberVisible() {
        waitLoadScreen();
        Assert.assertTrue(bestShoppingDayNumber.isDisplayed());
    }

    public void isBestShoppingDayVisible() {
        waitLoadScreen();
        Assert.assertTrue(bestShoppingDay.isEnabled());
    }

    public String getBestShoppingDayText() {
        waitLoadScreen();

        return bestShoppingDay.getText();
    }

    public String getBestShoppingDayNumber() {
        waitLoadScreen();

        return bestShoppingDayNumber.getText();
    }

    public Boolean isVirtualCreditCardTitleDisplayed() {
        waitLoadScreen();

        return txtVirtualCreditCardTitle.isEnabled();
    }

    public Boolean isVirtualCreditCardDescriptionDisplayed() {
        waitLoadScreen();

        return txtVirtualCreditCardDescription.isDisplayed();
    }

    public String getVirtualCreditCardTitle() {
        waitLoadScreen();

        return txtVirtualCreditCardTitle.getText();
    }

    public String getVirtualCreditCardDescription() {
        waitLoadScreen();

        return txtVirtualCreditCardDescription.getText();
    }

    public void clickGenerateVirtualCreditCard() {
        waitLoadScreen();
        txtVirtualCreditCardTitle.click();
    }

    public boolean isInformationSymbolEnabled() {
        waitLoadScreen();

        return informationSymbol.isEnabled();
    }

    public boolean validateNoCardText() {
        waitLoadScreen();

        return txtNoAvailableCard.isDisplayed();
    }

    public String validateNoCardTextDescription() {
        waitLoadScreen();

        return txtNoAvailableCardDescription.getText();
    }

    public Boolean isIconCardBlockedDisplayed() {
        return isEnabled(iconCardBlocked);
    }
}
