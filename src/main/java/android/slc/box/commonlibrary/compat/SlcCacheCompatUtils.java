package android.slc.box.commonlibrary.compat;

import android.slc.box.commonlibrary.CacheDiskUtils;
import android.slc.box.commonlibrary.CacheDoubleUtils;
import android.slc.box.commonlibrary.CacheMemoryUtils;
import android.slc.box.commonlibrary.GsonUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author slc
 * @date 2022/09/19 下午 6:41
 */
public class SlcCacheCompatUtils {
    /**
     * 获取缓存文件
     *
     * @param cacheName
     * @return
     */
    public static File getCacheFile(String cacheName) {
        return getCacheFile("", cacheName);
    }

    public static File getCacheFile(String cacheDirParent, String cacheName) {
        File file = new File(getCachePath(cacheDirParent), cacheName);
        return file;
    }

    public static String getCachePath() {
        return getCachePath("");
    }

    public static String getCachePath(String cacheDirParent) {
        if (StringUtils.isEmpty(cacheDirParent)) {
            return SlcPathCompatUtils.getAppCachePath();
        }
        return SlcPathCompatUtils.getRootDir() + File.separator + cacheDirParent + File.separator + "cache";
    }

    public static <T> List<T> getList(CacheDoubleUtils cacheDoubleUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDoubleUtils.getString(key, "[]"), GsonUtils.getListType(classType));
    }

    public static <T> List<T> getList(CacheDiskUtils cacheDiskUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDiskUtils.getString(key, "[]"), GsonUtils.getListType(classType));
    }

    public static <T> List<T> getList(CacheMemoryUtils cacheMemoryUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheMemoryUtils.get(key, "[]"), GsonUtils.getListType(classType));
    }

    public static <T> Map<Serializable, T> getMap(CacheDoubleUtils cacheDoubleUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDoubleUtils.getString(key, "{}"), GsonUtils.getMapType(Serializable.class, classType));
    }

    public static <T> Map<Serializable, T> getMap(CacheDiskUtils cacheDiskUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDiskUtils.getString(key, "{}"), GsonUtils.getMapType(Serializable.class, classType));
    }

    public static <T> Map<Serializable, T> getMap(CacheMemoryUtils cacheMemoryUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheMemoryUtils.get(key, "{}"), GsonUtils.getMapType(Serializable.class, classType));
    }

    public static <T> T getObj(CacheDoubleUtils cacheDoubleUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDoubleUtils.getString(key, "{}"), classType);
    }

    public static <T> T getObj(CacheDiskUtils cacheDiskUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheDiskUtils.getString(key, "{}"), classType);
    }

    public static <T> T getObj(CacheMemoryUtils cacheMemoryUtils, String key, Class<T> classType) {
        return GsonUtils.fromJson(cacheMemoryUtils.get(key, "{}"), classType);
    }

    public static void saveData(CacheDoubleUtils cacheDoubleUtils, String key, Object data) {
        cacheDoubleUtils.put(key, GsonUtils.toJson(data));
    }

    public static void saveData(CacheDiskUtils cacheDiskUtils, String key, Object data) {
        cacheDiskUtils.put(key, GsonUtils.toJson(data));
    }

    public static void saveData(CacheMemoryUtils cacheMemoryUtils, String key, Object data) {
        cacheMemoryUtils.put(key, GsonUtils.toJson(data));
    }
}
