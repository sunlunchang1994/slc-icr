package android.slc.icr.core.entity;

import java.util.List;

/**
 * @author slc
 * @date 2022/05/16 下午 5:55
 */
public class IcrJoinInfo {
    private IcrChartRoom chartRoom;
    private IcrUserInfo myUserInfo;
    private List<IcrUserInfo> chartRoomMember;

    public IcrJoinInfo(IcrChartRoom chartRoom, IcrUserInfo myUserInfo, List<IcrUserInfo> chartRoomMember) {
        this.chartRoom = chartRoom;
        this.myUserInfo = myUserInfo;
        this.chartRoomMember = chartRoomMember;
    }

    public IcrChartRoom getChartRoom() {
        return chartRoom;
    }

    public void setChartRoom(IcrChartRoom chartRoom) {
        this.chartRoom = chartRoom;
    }

    public IcrUserInfo getMyUserInfo() {
        return myUserInfo;
    }

    public void setMyUserInfo(IcrUserInfo myUserInfo) {
        this.myUserInfo = myUserInfo;
    }

    public List<IcrUserInfo> getChartRoomMember() {
        return chartRoomMember;
    }

    public void setChartRoomMember(List<IcrUserInfo> chartRoomMember) {
        this.chartRoomMember = chartRoomMember;
    }
}
