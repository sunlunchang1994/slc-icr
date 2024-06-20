package android.slc.icr.core.entity;

/**
 * @Description:
 * @Author: sunlunchang
 * @CreateDate: 2022/05/11 下午 3:51
 */
public class IcrChartRoomLiveActorApply extends IcrUserInfo {
    public static final int APPLY_ACTOR_RESULT_REFUSE = 0;
    public static final int APPLY_ACTOR_RESULT_AGREE = 1;
    private int applyResult;

    public String getRoomId() {
        return getRelateId();
    }

    public void setRoomId(String roomId) {
        setRelateId(roomId);
    }

    public int getApplyResult() {
        return applyResult;
    }

    public void setApplyResult(int applyResult) {
        this.applyResult = applyResult;
    }
}
