package android.slc.box.core.ui;

import de.saxsys.mvvmfx.MvvmFX;
import de.saxsys.mvvmfx.ViewModel;

public class VmBox {

    private Object publishX;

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
        MvvmFX.getNotificationCenter().publish(System.identityHashCode(publishX), messageName, payload);
    }

    public void clear() {
        this.publishX = null;
    }
}
