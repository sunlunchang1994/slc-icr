package android.slc.box.rx;


import android.slc.box.rxjavafx.schedulers.JavaFxScheduler;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.*;
import io.reactivex.rxjava3.schedulers.Schedulers;
import javafx.application.Platform;
import org.reactivestreams.Publisher;

import java.util.concurrent.Executor;

/**
 * @author slc
 * @date 2019/10/18 11:07
 */
public class SlcRxJavaUtils {
    /**
     * 将线程执行发往主线程更新UI
     *
     * @return
     */
    public static Scheduler javaFxScheduler() {
        return Schedulers.from(new Executor() {
            @Override
            public void execute(Runnable command) {
                Platform.runLater(command);
            }
        });
    }

    /**
     * 使用转换的Android调度器
     *
     * @param <T>
     * @return
     */
    public static <T> ObservableTransformer<T, T> applyOoAndroidSchedulers() {
        return new ObservableTransformer<T, T>() {
            @NonNull
            @Override
            public ObservableSource<T> apply(@NonNull Observable<T> upstream) {
                return upstream.subscribeOn(Schedulers.io())
                        .unsubscribeOn(Schedulers.io())
                        .observeOn(JavaFxScheduler.platform());
            }
        };
    }

    /**
     * 使用转换的Android调度器
     *
     * @param <T>
     * @return
     */
    public static <T> FlowableTransformer<T, T> applyOfAndroidSchedulers() {
        return new FlowableTransformer<T, T>() {
            @NonNull
            @Override
            public Publisher<T> apply(@NonNull Flowable<T> upstream) {
                return upstream.subscribeOn(Schedulers.io())
                        .unsubscribeOn(Schedulers.io())
                        .observeOn(JavaFxScheduler.platform());
            }
        };
    }

    /**
     * 使用转换的Android调度器
     *
     * @param <T>
     * @return
     */
    public static <T> SingleTransformer<T, T> applyOsAndroidSchedulers() {
        return new SingleTransformer<T, T>() {
            @NonNull
            @Override
            public SingleSource<T> apply(@NonNull Single<T> upstream) {
                return upstream.subscribeOn(Schedulers.io())
                        .unsubscribeOn(Schedulers.io())
                        .observeOn(JavaFxScheduler.platform());
            }
        };
    }

    /**
     * 使用转换的Android调度器
     *
     * @param <T>
     * @return
     */
    public static <T> MaybeTransformer<T, T> applyOmAndroidSchedulers() {
        return new MaybeTransformer<T, T>() {
            @NonNull
            @Override
            public MaybeSource<T> apply(@NonNull Maybe<T> upstream) {
                return upstream.subscribeOn(Schedulers.io())
                        .unsubscribeOn(Schedulers.io())
                        .observeOn(JavaFxScheduler.platform());
            }
        };
    }

    /**
     * 使用转换的Android调度器
     *
     * @return
     */
    public static CompletableTransformer applyOcAndroidSchedulers() {
        return new CompletableTransformer() {
            @NonNull
            @Override
            public CompletableSource apply(@NonNull Completable upstream) {
                return upstream.subscribeOn(Schedulers.io())
                        .unsubscribeOn(Schedulers.io())
                        .observeOn(JavaFxScheduler.platform());
            }
        };
    }

}
