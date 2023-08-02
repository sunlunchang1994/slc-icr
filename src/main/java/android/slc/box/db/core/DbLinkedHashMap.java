package android.slc.box.db.core;

import java.util.LinkedHashMap;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： slc
 * @date： 2023/07/07
 * @description：
 * @modifiedBy：
 * @version: 1.0
 */
public class DbLinkedHashMap<V> extends LinkedHashMap<String, V> {

    @Override
    public V get(Object key) {
        if (!(key instanceof String)) {
            key = key.toString();
        }
        return super.get(key);
    }

    @Override
    public V getOrDefault(Object key, V defaultValue) {
        if (!(key instanceof String)) {
            key = key.toString();
        }
        return super.getOrDefault(key, defaultValue);
    }

    @Override
    public boolean remove(Object key, Object value) {
        if (!(key instanceof String)) {
            key = key.toString();
        }
        return super.remove(key, value);
    }

    @Override
    public V remove(Object key) {
        if (!(key instanceof String)) {
            key = key.toString();
        }
        return super.remove(key);
    }

    @Override
    public boolean containsKey(Object key) {
        if (!(key instanceof String)) {
            key = key.toString();
        }
        return super.containsKey(key);
    }

}
