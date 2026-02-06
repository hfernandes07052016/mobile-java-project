package br.com.realizecfi.orbi.screens.account;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AccountCancelCardScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'cancelado'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/collapsingToolbar")
    private MobileElement titleCardCancel;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Fatura'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/contentList_tvTitle")
    private MobileElement subTitleInvoiceCard;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'cadastrou'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/contentList_tvDescription")
    private MobileElement descriptionInvoice;

    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'mesmo assim'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/button")
    private MobileElement btnContinue;

    public boolean isTitleCardCancelVisible() {
        return isElementVisible(titleCardCancel);
    }

    public boolean isSubTitleInvoiceCard() {
        return isElementVisible(subTitleInvoiceCard);
    }

    public boolean isDescriptionInvoice() {
        return isElementVisible(subTitleInvoiceCard);
    }

    public void clickOnContinue() {
        btnContinue.click();
    }
}
