package br.com.realizecfi.orbi.screens.pix;

import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class DeleteKeyPixScreen extends BaseScreen {
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'verticalMenuItemCpflabelTitle'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/verticalMenu")
    public MobileElement selectKeyPix;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Excluir chave'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/buttonDeleteKey")
    public MobileElement buttonDeleteKeyPix;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Sim, quero excluir'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/btnActionBottomshetError2")
    public MobileElement buttonConfirmDelete;

    public void selectKey() {
        selectKeyPix.click();
    }

    public void clickButtonDeleteKeyPix() {
        waitUntilElementIsVisible(buttonDeleteKeyPix);
        buttonDeleteKeyPix.click();
    }

    public void clickButtonConfirmDeleteKeyPix() {
        waitUntilElementIsClickable(buttonConfirmDelete);
        waitUntilElementIsVisible(buttonConfirmDelete);
        buttonConfirmDelete.click();
    }
}
