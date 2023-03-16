package android.slc.box.core.notification;

public interface NotificationObserver2<T> extends NotificationObserver,SaxSysNotificationObserver2<T> {

    @Override
    default void receivedNotification(String key, Object... payload) {
        receivedNotificationPlus(key, SaxSysNotificationObserver2.getResultByView(payload));
    }

}