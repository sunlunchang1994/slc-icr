package android.slc.box.rxlifecycle;

/**
 * 此类是成功我Android库中迁移过来，在此处只会调用onCreate和onDestroy方法
 * @author slc
 * @date 2019/11/28 11:05
 */
public interface RxLifecycleDelegate extends SlcLifecycleProvider {
    void onCreate();

    void onStart();

    void onResume();

    void onPause();

    void onStop();

    void onDestroy();
}
