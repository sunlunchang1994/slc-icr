package android.slc.box.core.scope;

import android.slc.box.core.property.SimpleWrapObjectProperty;
import android.slc.box.core.property.WrapDataChangeListener;
import android.slc.box.core.ui.ProtectedScope;
import android.slc.box.core.virtual_android.Bundle;
import cn.hutool.core.util.SerializeUtil;
import javafx.beans.value.WeakChangeListener;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/**
 * 意图空间
 */
public class IntentScope implements ProtectedScope {
    public static String EVENT_LIST_REFRESH = "listRefresh";
    public static String EVENT_VIEW_RESULT = "viewResult";
    private List<String> stylesheets;
    private Bundle bundle;
    private final Map<String, SimpleWrapObjectProperty<Object>> notificationHubs = new ConcurrentHashMap<>();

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

    public void notifyRefreshList() {
        notifyRefreshList(null);
    }

    public void notifyRefreshList(Object payload) {
        publish(EVENT_LIST_REFRESH, payload);
    }

    public void subscribeRefreshList(WrapDataChangeListener<Object> dataChangeListener) {
        subscribe(EVENT_LIST_REFRESH, dataChangeListener);
    }

    public void unSubscribeRefreshList(WrapDataChangeListener<Object> dataChangeListener) {
        unsubscribe(EVENT_LIST_REFRESH, dataChangeListener);
    }

    public void notifyResultView(Object payload) {
        publish(EVENT_VIEW_RESULT, payload);
    }

    public void subscribeResultView(WrapDataChangeListener<Object> dataChangeListener) {
        subscribe(EVENT_VIEW_RESULT, dataChangeListener);
    }


    public void unSubscribeResultView(WrapDataChangeListener<Object> dataChangeListener) {
        unsubscribe(EVENT_VIEW_RESULT, dataChangeListener);
    }

    @Override
    public void publish(String messageName, Object payload) {
        if (notificationHubs.containsKey(messageName)) {
            SimpleWrapObjectProperty<Object> wrapObjectProperty = notificationHubs.get(messageName);
            wrapObjectProperty.setValuePlus(payload);
        }
    }

    @Override
    public void subscribe(String messageName, WrapDataChangeListener<Object> dataChangeListener) {
        notificationHubs.computeIfAbsent(messageName, key -> {
            return new SimpleWrapObjectProperty<>(null, key);
        }).addListener(dataChangeListener);
    }

    @Override
    public void subscribeWeak(String messageName, WrapDataChangeListener<Object> dataChangeListener) {
        notificationHubs.computeIfAbsent(messageName, key -> {
            return new SimpleWrapObjectProperty<>(null, key);
        }).addListener(new WeakChangeListener<>(dataChangeListener));
    }

    @Override
    public void unsubscribe(String messageName, WrapDataChangeListener<Object> dataChangeListener) {
        notificationHubs.computeIfAbsent(messageName, key -> {
            return new SimpleWrapObjectProperty<>(null, key);
        }).removeListener(dataChangeListener);
    }

    @Override
    public void unsubscribe(WrapDataChangeListener<Object> dataChangeListener) {
        notificationHubs.values().forEach(new Consumer<SimpleWrapObjectProperty<Object>>() {
            @Override
            public void accept(SimpleWrapObjectProperty<Object> objectSimpleWrapObjectProperty) {
                objectSimpleWrapObjectProperty.removeListener(dataChangeListener);
            }
        });
    }

}
