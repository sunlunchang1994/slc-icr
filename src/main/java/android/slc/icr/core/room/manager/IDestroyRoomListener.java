package android.slc.icr.core.room.manager;

/**
 * @author slc
 * @date 2022/07/27 下午 3:26
 */
public interface IDestroyRoomListener {
    /**
     * 响应销毁房间
     *
     * @param sendId
     * @param roomId
     */
    void onDestroyRoom(String sendId, String roomId);
}
