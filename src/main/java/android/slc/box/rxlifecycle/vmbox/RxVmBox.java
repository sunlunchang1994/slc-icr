package android.slc.box.rxlifecycle.vmbox;

import android.slc.box.core.ui.VmBox;
import android.slc.box.rxlifecycle.RxLifecycleDelegate;
import com.trello.rxlifecycle4.LifecycleTransformer;

import java.lang.ref.WeakReference;

public class RxVmBox extends VmBox {
    private WeakReference<RxLifecycleDelegate> rxLifecycleDelegateWeakReference;

    /**
     * 设置 RxLifecycleDelegate
     *
     * @param rxLifecycleDelegate
     */
    public void setRxLifecycleDelegate(RxLifecycleDelegate rxLifecycleDelegate) {
        this.rxLifecycleDelegateWeakReference = new WeakReference<>(rxLifecycleDelegate);
    }

    /**
     * 绑定生命周期
     *
     * @param <T>
     * @return
     */
    public <T> LifecycleTransformer<T> bindToLifecycle() {
        return getRxLifecycleDelegate().bindToLifecycle();
    }

    /**
     * 获取rxLifecycleDelegate
     *
     * @return
     */
    public RxLifecycleDelegate getRxLifecycleDelegate() {
        return rxLifecycleDelegateWeakReference.get();
    }
}
