package android.slc.box.core.ui;

import android.slc.box.commonlibrary.compat.ValueWrap;
import android.slc.box.core.property.WrapDataChangeListener;
import android.slc.box.core.scope.IntentScope;
import android.slc.box.rxlifecycle.RxLifecycleDelegate;
import android.slc.box.rxlifecycle.RxLifecycleDelegateImp;
import android.slc.box.rxlifecycle.vmbox.RxVmBox;
import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import com.trello.rxlifecycle3.LifecycleTransformer;
import de.saxsys.mvvmfx.InjectScope;
import de.saxsys.mvvmfx.SceneLifecycle;
import de.saxsys.mvvmfx.ViewModel;
import javafx.beans.property.ReadOnlyProperty;
import javafx.beans.value.ObservableValue;

import java.util.ArrayList;
import java.util.List;

/**
 * 此处需要拿到窗口关闭事件监听，然后通过RxJava生命周期绑定来解除该节目的操作
 *
 * @author slc
 * @date 2022/03/21 下午 1:42
 */
public class BaseViewModel implements ViewModel, SceneLifecycle {
    protected final static Log LOG = LogFactory.get();
    public final static String EVENT_ON_VIEW_ADDED = "onViewAdded";
    public final static String EVENT_ON_VIEW_REMOVED = "onViewRemoved";
    public final static String EVENT_ON_VIEW_DESTROY = "onViewDestroy";
    public final static String EVENT_FINISH_WINDOW = "finishWindow";
    public final static String EVENT_FINISH_VIEW = "finishView";

    /**
     * 直男的方式来销毁界面
     * 当监听到remove时，调用销毁
     */
    private boolean straightManDestroyType = true;
    /**
     * 是否清除
     */
    private volatile boolean cleared = false;

    /**
     * intent空间
     */
    @InjectScope
    private IntentScope intentScope;

    /**
     * 生命周期代理
     */
    private RxLifecycleDelegate rxLifecycleDelegate;

    /**
     * vmBox列表
     */
    protected final List<VmBox> vmBoxList = new ArrayList<>();

    protected final WrapDataChangeListener<Object> loadIntentScopeChangeListener = new WrapDataChangeListener<Object>() {
        @Override
        public void changed(ObservableValue<? extends ValueWrap<Object>> observable, ValueWrap<Object> oldValue, ValueWrap<Object> newValue) {
            WrapDataChangeListener.super.changed(observable, oldValue, newValue);
            if (observable instanceof ReadOnlyProperty) {
                ReadOnlyProperty<?> readOnlyProperty = (ReadOnlyProperty<?>) observable;
                onLoadIntentScopeChange(readOnlyProperty.getName(), newValue == null ? null : newValue.getData());
            }else{
                onLoadIntentScopeChange(null, newValue == null ? null : newValue.getData());
            }
        }

        @Override
        public void onChanged(Object value) {

        }
    };


    /**
     * 初始化，由框架自动调用
     */
    public final void initialize() {
        //创建RxJava
        this.rxLifecycleDelegate = RxLifecycleDelegateImp.create();
        this.rxLifecycleDelegate.onCreate();
        this.straightManDestroyType = this.setStraightManDestroyType();
        //
        LOG.debug("ViewModel.initialize");
    }

    public boolean setStraightManDestroyType() {
        return straightManDestroyType;
    }

    public final boolean isStraightManDestroyType() {
        return straightManDestroyType;
    }

    public IntentScope getIntentScope() {
        return this.intentScope;
    }

    private void onLoadIntentScopeChange(String key, Object payload) {
        if (IntentScope.EVENT_VIEW_RESULT.equals(key)) {
            onIntentResultView(payload);
        } else if (IntentScope.EVENT_LIST_REFRESH.equals(key)) {
            onIntentRefreshList(payload);
        } else {
            onIntentEvent(key, payload);
        }
    }

    protected void onIntentResultView(Object payload) {

    }

    protected void onIntentRefreshList(Object payload) {

    }

    protected void onIntentEvent(String key, Object payload) {

    }

    /**
     * 绑定生命周期
     *
     * @param <T>
     * @return
     */
    public final <T> LifecycleTransformer<T> bindToLifecycle() {
        return getRxLifecycleDelegate().bindToLifecycle();
    }

    /**
     * 获取RxJava生命周期代理
     *
     * @return
     */
    public final RxLifecycleDelegate getRxLifecycleDelegate() {
        return this.rxLifecycleDelegate;
    }

    @Override
    public final void onViewAdded() {
        LOG.info("ViewModel.onViewAdded");
        this.rxLifecycleDelegate.onResume();
        publish(EVENT_ON_VIEW_ADDED);
    }

    /**
     * 执行了remove，就必定是切换了该视图
     * 没有执行remove但执行了销毁事件就必定是直接关闭了窗口
     */
    @Override
    public final void onViewRemoved() {
        onViewRemoved(true);
    }

    /**
     * 来自系统
     *
     * @param fromFrame
     */
    public final void onViewRemoved(boolean fromFrame) {
        LOG.info("ViewModel.onViewRemoved");
        this.rxLifecycleDelegate.onPause();
        publish(EVENT_ON_VIEW_REMOVED);
        if (isStraightManDestroyType() || !fromFrame) {
            publish(EVENT_ON_VIEW_DESTROY);
        }
    }

    protected void registerVmBox(VmBox vmBox) {
        if (vmBox != null && !vmBoxList.contains(vmBox)) {
            if (vmBox instanceof RxVmBox) {
                ((RxVmBox) vmBox).setRxLifecycleDelegate(this.rxLifecycleDelegate);
            }
            vmBox.registerLiveEventFromVm(this);
            vmBoxList.add(vmBox);
        }
    }

    protected void unRegisterVmBox(VmBox vmBox) {
        vmBoxList.remove(vmBox);
        vmBox.clear();
    }

    /**
     * 此处暂时为私有
     */
    protected void onCleared() {
        this.intentScope = null;
        LOG.info("ViewModel.onCleared");
    }

    protected final boolean isCleared() {
        return this.cleared;
    }

    final void clear() {
        this.cleared = true;
        this.rxLifecycleDelegate.onDestroy();
        for (VmBox vmBox : vmBoxList) {
            if (vmBox != null) {
                vmBox.clear();
            }
        }
        vmBoxList.clear();
        onCleared();
    }

    /**
     * 关闭窗口
     */
    protected void finish() {
        publish(EVENT_FINISH_WINDOW);
    }

    /**
     * 关闭视图
     */
    protected void finishView() {
        publish(EVENT_FINISH_VIEW);
    }

}
