package android.slc.box.core.notification;

import android.slc.box.commonlibrary.compat.ValueWrap;
import android.slc.box.core.property.WrapDataChangeListener;
import javafx.beans.property.ReadOnlyProperty;
import javafx.beans.value.ObservableValue;

public interface NotificationObserver extends WrapDataChangeListener<Object[]>, de.saxsys.mvvmfx.utils.notifications.NotificationObserver {

    @Override
    default void changed(ObservableValue<? extends ValueWrap<Object[]>> observable, ValueWrap<Object[]> oldValue, ValueWrap<Object[]> newValue) {
        WrapDataChangeListener.super.changed(observable, oldValue, newValue);
        if (observable instanceof ReadOnlyProperty) {
            ReadOnlyProperty<?> readOnlyProperty = (ReadOnlyProperty<?>) observable;
            receivedNotification(readOnlyProperty.getName(), newValue == null ? null : newValue.getData());
        } else {
            receivedNotification(null, newValue == null ? null : newValue.getData());
        }
    }

    @Override
    default void onChanged(Object[] value) {

    }

    static boolean ensureProtectedNotificationObserver(de.saxsys.mvvmfx.utils.notifications.NotificationObserver notificationObserver) {
        if (notificationObserver instanceof NotificationObserver) {
            return true;
        }
        throw new RuntimeException("请使用ProtectedViewModel.NotificationObserver");
    }

    static <T> T getResultByView(Object... payload) {
        return (T) payload[0];
    }
}