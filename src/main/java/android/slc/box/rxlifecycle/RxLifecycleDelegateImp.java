package android.slc.box.rxlifecycle;

import com.trello.rxlifecycle3.LifecycleTransformer;
import com.trello.rxlifecycle3.RxLifecycle;
import io.reactivex.Observable;
import io.reactivex.annotations.NonNull;
import io.reactivex.subjects.BehaviorSubject;

/**
 * @author slc
 * @date 2019/11/28 10:38
 */
public class RxLifecycleDelegateImp implements RxLifecycleDelegate {
    private final BehaviorSubject<SlcLifecycleEvent> lifecycleSubject = BehaviorSubject.create();

    public static RxLifecycleDelegate create() {
        RxLifecycleDelegateImp rxlifecycleDelegateImp = new RxLifecycleDelegateImp();
        return rxlifecycleDelegateImp;
    }

    public BehaviorSubject<SlcLifecycleEvent> getLifecycleSubject() {
        return lifecycleSubject;
    }

    @Override
    public void onCreate() {
        lifecycleSubject.onNext(SlcLifecycleEvent.CREATE);
    }

    @Override
    public void onStart() {
        lifecycleSubject.onNext(SlcLifecycleEvent.START);
    }

    @Override
    public void onResume() {
        lifecycleSubject.onNext(SlcLifecycleEvent.RESUME);
    }

    @Override
    public void onPause() {
        lifecycleSubject.onNext(SlcLifecycleEvent.PAUSE);
    }

    @Override
    public void onStop() {
        lifecycleSubject.onNext(SlcLifecycleEvent.STOP);
    }

    @Override
    public void onDestroy() {
        lifecycleSubject.onNext(SlcLifecycleEvent.DESTROY);
    }

    @Override
    @NonNull
    public Observable<SlcLifecycleEvent> lifecycle() {
        return lifecycleSubject;
    }

    @Override
    @NonNull
    public <T> LifecycleTransformer<T> bindUntilEvent(@NonNull SlcLifecycleEvent event) {
        return RxLifecycle.bindUntilEvent(lifecycleSubject, event);
    }

    @Override
    @NonNull
    public <T> LifecycleTransformer<T> bindToLifecycle() {
        return RxLifecycle.bindUntilEvent(lifecycleSubject, SlcLifecycleEvent.DESTROY);
    }
}
