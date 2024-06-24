package android.slc.icr.core.service;

import android.slc.icr.core.entity.IcrUserInfo;
import io.reactivex.rxjava3.annotations.NonNull;

import java.util.List;

/**
 * @author slc
 * @date 2022/05/11 下午 2:02
 */
public interface IcrUserChartRoomService {

    void attachUserByRoom(@NonNull IcrUserInfo icrUserInfo);

    void detachUserByRoom(@NonNull IcrUserInfo icrUserInfo);

    List<IcrUserInfo> findByUserId(String userId);
}
