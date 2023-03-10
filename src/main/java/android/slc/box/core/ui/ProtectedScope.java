package android.slc.box.core.ui;

import android.slc.box.core.property.WrapDataChangeListener;
import de.saxsys.mvvmfx.Scope;
import de.saxsys.mvvmfx.utils.notifications.NotificationObserver;

public interface ProtectedScope extends Scope {

    void publish(String messageName, Object payload);

    void subscribe(String messageName, WrapDataChangeListener<Object> dataChangeListener);

    void subscribeWeak(String messageName, WrapDataChangeListener<Object> dataChangeListener);

    void unsubscribe(String messageName, WrapDataChangeListener<Object> dataChangeListener);

    void unsubscribe(WrapDataChangeListener<Object> dataChangeListener);

    default void publish(String messageName, Object... payload) {
        throwNotificationFun();
    }

    default void subscribe(String messageName, NotificationObserver observer) {
        throwNotificationFun();
    }

    default void unsubscribe(String messageName, NotificationObserver observer) {
        throwNotificationFun();
    }

    default void unsubscribe(NotificationObserver observer) {
        throwNotificationFun();
    }

    default void throwNotificationFun() {
        throw new RuntimeException("不要调用此方法");
    }
}
