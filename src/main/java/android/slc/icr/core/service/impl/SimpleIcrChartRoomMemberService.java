package android.slc.icr.core.service.impl;

import android.slc.icr.core.entity.IcrUserInfo;
import android.slc.icr.core.service.IcrChartRoomMemberService;
import cn.hutool.core.collection.CollectionUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 简单的房间成员服务 一个房间搭配一个
 * 这里面的信息没有进行持久化
 *
 * @author slc
 * @date 2022/05/10 上午 11:52
 */
public class SimpleIcrChartRoomMemberService implements IcrChartRoomMemberService {
    /**
     * 用户集合，使用map的形式呈现，key为成员的id，value为成员的用户信息和状态，通过map获取方便
     */
    private final Map<String, IcrUserInfo> userInfoMap = new HashMap<>();

    @Override
    public boolean addMember(IcrUserInfo icrUserInfo) {
        if (icrUserInfo == null) {
            return false;
        }
        userInfoMap.put(icrUserInfo.getUserId(), icrUserInfo);
        SimpleIcrUserChartRoomService.getInstance().attachUserByRoom(icrUserInfo);
        return true;
    }

    @Override
    public boolean updateNumber(IcrUserInfo icrUserInfo) {
        if (icrUserInfo == null) {
            return false;
        }
        userInfoMap.put(icrUserInfo.getUserId(), icrUserInfo);
        return true;
    }

    @Override
    public IcrUserInfo removeMember(IcrUserInfo icrUserInfo) {
        if (icrUserInfo == null) {
            return null;
        }
        SimpleIcrUserChartRoomService.getInstance().detachUserByRoom(icrUserInfo);
        return removeMember(icrUserInfo.getUserId());
    }

    @Override
    public IcrUserInfo removeMember(String userId) {
        return userInfoMap.remove(userId);
    }

    @Override
    public boolean containsMember(IcrUserInfo icrUserInfo) {
        if (icrUserInfo == null) {
            return false;
        }
        return containsMember(icrUserInfo.getUserId());
    }

    @Override
    public boolean containsMember(String userId) {
        return userInfoMap.containsKey(userId);
    }

    @Override
    public IcrUserInfo findUserInfo(String userId) {
        return userInfoMap.get(userId);
    }

    @Override
    public List<IcrUserInfo> getAllMember() {
        List<IcrUserInfo> icrUserInfoList = new ArrayList<>(userInfoMap.values());
        CollectionUtil.sort(icrUserInfoList, (o1, o2) -> {
            if (o1.isCreate() == o2.isActor()) {
                return 0;
            }
            return o1.isCreate() ? 1 : -1;
        });
        return icrUserInfoList;
    }

    @Override
    public long getMemberSize() {
        return userInfoMap.size();
    }

    @Override
    public void removeAll() {
        userInfoMap.keySet().forEach(userId -> SimpleIcrUserChartRoomService.getInstance().detachUserByRoom(userInfoMap.get(userId)));
        userInfoMap.clear();
    }
}
