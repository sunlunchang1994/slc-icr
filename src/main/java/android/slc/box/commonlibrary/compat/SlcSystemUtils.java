package android.slc.box.commonlibrary.compat;

import android.slc.box.rx.SimpleSingleObserver;
import android.slc.box.rx.SlcRxJavaUtils;
import cn.hutool.core.io.resource.NoResourceException;
import cn.hutool.core.io.resource.Resource;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.URLUtil;
import io.reactivex.Single;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

public class SlcSystemUtils {

    public static void tryGc() {
        tryGc(0);
    }

    public static void tryGc(long delayed) {
        if (delayed <= 0) {
            System.gc();
            return;
        }
        Single.timer(delayed, TimeUnit.MILLISECONDS).compose(SlcRxJavaUtils.applyOsAndroidSchedulers())
                .subscribe(new SimpleSingleObserver<Long>() {
                    @Override
                    public void onSuccess(@NotNull Long aLong) {
                        super.onSuccess(aLong);
                        System.gc();
                    }
                });
    }

    /**
     * 是否运行在jar包中，而非开发工具中
     *
     * @return
     */
    public static boolean runJarMode() {
        return runJarMode("system/run-jar-perception");
    }

    /**
     * 是否运行在jar包中，而非开发工具中
     *
     * @param resPath
     * @return
     */
    public static boolean runJarMode(String resPath) {
        try {
            Resource resourceObj = ResourceUtil.getResourceObj(resPath);
            return URLUtil.isJarURL(resourceObj.getUrl());
        } catch (NoResourceException e) {
            return false;
        }
    }
}
