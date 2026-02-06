package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class ReceiptScreen extends BaseScreen {

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'label.description.'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/textList_tvValue")
    private List<MobileElement> receiptInformationList;

    public String validateReceiptInfo(int aux) {
        return receiptInformationList.get(aux).getText();
    }
}
