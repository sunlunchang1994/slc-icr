package android.slc.icr.core.service.impl;

import android.slc.icr.core.entity.IcrUserInfo;
import android.slc.icr.core.service.IcrUserChartRoomService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author slc
 * @date 2022/05/11 下午 2:04
 */
public class SimpleIcrUserChartRoomService implements IcrUserChartRoomService {
    private static class Holder {
        private final static SimpleIcrUserChartRoomService simpleUserChartRoomService = new SimpleIcrUserChartRoomService();
    }

    public static SimpleIcrUserChartRoomService getInstance() {
        return Holder.simpleUserChartRoomService;
    }

    private final Map<String, List<IcrUserInfo>> userAssociateRoomMap = new ConcurrentHashMap<>();

    @Override
    public void attachUserByRoom(IcrUserInfo icrUserInfo) {
        List<IcrUserInfo> userAssociateRoomList = userAssociateRoomMap.computeIfAbsent(icrUserInfo.getUserId(), k -> new ArrayList<>());
        if (!userAssociateRoomList.contains(icrUserInfo)) {
            userAssociateRoomList.add(icrUserInfo);
        }
    }

    @Override
    public void detachUserByRoom(IcrUserInfo icrUserInfo) {
        List<IcrUserInfo> userAssociateRoomList = userAssociateRoomMap.get(icrUserInfo.getUserId());
        if (userAssociateRoomList != null) {
            userAssociateRoomList.remove(icrUserInfo);
        }
    }

    @Override
    public List<IcrUserInfo> findByUserId(String userId) {
        return userAssociateRoomMap.get(userId);
    }
}
