package android.slc.box.core.scope;

import android.slc.box.core.virtual_android.Bundle;
import cn.hutool.core.util.SerializeUtil;
import de.saxsys.mvvmfx.Scope;
import de.saxsys.mvvmfx.utils.notifications.NotificationObserver;

import java.util.List;

/**
 * 意图空间
 */
public class IntentScope implements Scope {
    public static String EVENT_LIST_REFRESH = "listRefresh";
    public static String EVENT_VIEW_RESULT = "viewResult";
    private List<String> stylesheets;
    private Bundle bundle;

    public IntentScope() {
    }

    public IntentScope(List<String> stylesheets, Bundle bundle) {
        this.stylesheets = stylesheets;
        this.bundle = bundle;
    }

    public void setStylesheets(List<String> stylesheets) {
        this.stylesheets = SerializeUtil.clone(stylesheets);
    }

    public List<String> getStylesheets() {
        return this.stylesheets;
    }

    public Bundle getBundle() {
        if (this.bundle == null) {
            this.bundle = new Bundle();
        }
        return this.bundle;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = SerializeUtil.clone(bundle);
    }

    public void notifyRefreshList(Object... payload) {
        publish(EVENT_LIST_REFRESH, payload);
    }

    public void subscribeRefreshList(NotificationObserver notificationObserver) {
        subscribe(EVENT_LIST_REFRESH, notificationObserver);
    }

    public void unSubscribeRefreshList(NotificationObserver notificationObserver) {
        unsubscribe(EVENT_LIST_REFRESH, notificationObserver);
    }

    public void notifyResultView(Object... payload) {
        publish(EVENT_VIEW_RESULT, payload);
    }

    public void subscribeResultView(NotificationObserver notificationObserver) {
        subscribe(EVENT_VIEW_RESULT, new NotificationObserver() {
            @Override
            public void receivedNotification(String key, Object... payload) {
                notificationObserver.receivedNotification(key, payload);
                //暂时不解绑
                //unsubscribe(this);
            }
        });
    }

    public static <T> T getResultByView(Object... payload) {
        return (T) payload[0];
    }
}
