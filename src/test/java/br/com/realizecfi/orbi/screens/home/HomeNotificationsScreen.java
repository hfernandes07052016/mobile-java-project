package br.com.realizecfi.orbi.screens.home;

import br.com.realizecfi.orbi.base.util.MathUtil;
import br.com.realizecfi.orbi.screens.BaseScreen;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

import java.util.List;

public class HomeNotificationsScreen extends BaseScreen {

    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/rv_notifications")
    private MobileElement listNotifications;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.bold14'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/cl_content")
    private List<MobileElement> msgNotification;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'odLabel.regular13'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_notification_hour")
    private List<MobileElement> lbHourNotification;

    @iOSXCUITFindBy(accessibility = "odLabel.regular16")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/tv_notification_message")
    private MobileElement lbMessageNotification;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Notificações'")
    @AndroidFindBy(className = "android.widget.TextView")
    private MobileElement lbNotificationScreenTitle;

    @iOSXCUITFindBy(accessibility = "Notificações")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnReturn;

    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Remover notificação'")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/view_delete")
    private MobileElement btnDeleteMessage;

    @iOSXCUITFindBy(accessibility = "odLabel.regular14")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/odEmptyState_tvState")
    private MobileElement lbEmptyMessageList;

    @iOSXCUITFindBy(accessibility = "user.image")
    @AndroidFindBy(id = "br.com.realizecfi.orbi.hml:id/profile")
    private MobileElement btnMyOrbi;

    @iOSXCUITFindBy(accessibility = "Voltar")
    @AndroidFindBy(className = "android.widget.ImageButton")
    private MobileElement btnBack;

    public void selectMessageForList() {
        msgNotification.get(0).click();
    }

    public String getHourNotification() {
        waitUntilElementIsVisible(lbHourNotification.get(0));

        return lbHourNotification.get(0).getText();
    }

    public String getMessageNotification() {
        waitUntilElementIsVisible(lbMessageNotification);

        return lbMessageNotification.getText();
    }

    public boolean notificationLabel() {
        waitUntilElementIsVisible(lbNotificationScreenTitle);

        return lbNotificationScreenTitle.isDisplayed();
    }

    public void clickBackButton() {
        btnReturn.click();
    }

    public void deleteFirstMessageNotification() {
        if (platformNameIsIos()) {
            swipeToLeftIos(msgNotification.get(0), -MathUtil.SEVENTY, MathUtil.ONE_HUNDRED_TWENTY_EIGHT);
        } else {
            swipeToLeft(msgNotification.get(0), MathUtil.TWO_HUNDRED_FIFTY, MathUtil.TWO_HUNDRED, 0, MathUtil.TWO_HUNDRED);
        }

        waitUntilElementIsClickable(btnDeleteMessage);
        btnDeleteMessage.click();
    }

    public boolean isDisplayedMessageListEmpty() {
        return msgNotification.isEmpty();
    }

    public String getTextFromEmptyMessageList() {
        return lbEmptyMessageList.getText();
    }

    public void refreshNotifications() {
        btnMyOrbi.click();
        btnBack.click();
    }
}
