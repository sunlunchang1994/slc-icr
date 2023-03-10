package android.slc.box.core.ui;

import de.saxsys.mvvmfx.MvvmFX;
import de.saxsys.mvvmfx.ViewModel;
import de.saxsys.mvvmfx.utils.notifications.NotificationObserver;

import java.util.HashSet;
import java.util.Set;

public class VmBox {

    private Object publishX;
    private Set<NotificationObserver> publishXNotificationObserver = new HashSet<>();

    public final void registerLiveEventFromVm(ViewModel publishX) {
        if (this.publishX != null) {
            return;
        }
        this.publishX = publishX;
    }

    public void publish(String messageName, Object... payload) {
        if (publishX == null) {
            throw new NullPointerException("publishX为空，请注册本VmBox");
        }
        if (publishX instanceof ViewModel) {
            ViewModel viewModel = (ViewModel) publishX;
            viewModel.publish(messageName, payload);
        } else {
            MvvmFX.getNotificationCenter().publish(System.identityHashCode(publishX), messageName, payload);
        }
    }

    public void subscribe(String messageName, NotificationObserver observer) {
        if (publishX == null) {
            throw new NullPointerException("publishX为空，请注册本VmBox");
        }
        publishXNotificationObserver.add(observer);
        if (publishX instanceof ViewModel) {
            ViewModel viewModel = (ViewModel) publishX;
            viewModel.subscribe(messageName, observer);
        } else {
            MvvmFX.getNotificationCenter().subscribe(System.identityHashCode(publishX), messageName, observer);
        }
    }

    public void clear() {
        if (publishX instanceof ViewModel) {
            ViewModel viewModel = (ViewModel) publishX;
            publishXNotificationObserver.forEach(notificationObserver -> {
                if (notificationObserver != null) {
                    viewModel.unsubscribe(notificationObserver);
                }
            });
        } else {
            publishXNotificationObserver.forEach(notificationObserver -> {
                if (notificationObserver != null) {
                    MvvmFX.getNotificationCenter().unsubscribe(System.identityHashCode(publishX), notificationObserver);
                }
            });
        }
        this.publishX = null;
    }
}
