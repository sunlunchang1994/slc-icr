package android.slc.box.core.notification;

public interface SaxSysNotificationObserver2<T> extends de.saxsys.mvvmfx.utils.notifications.NotificationObserver {
    @Override
    default void receivedNotification(String key, Object... payload) {
        receivedNotificationPlus(key, getResultByView(payload));
    }

    void receivedNotificationPlus(String key, T payload);


    static <T> T getResultByView(Object... payload) {
        return (T) payload[0];
    }
}