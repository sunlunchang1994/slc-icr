package android.slc.icr.core.entity;

import java.io.Serializable;
import java.util.Objects;

public class IcrChartRoom implements Serializable {
    private String roomId;
    private String roomName;
    private String createUserId;
    private String roomType;

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getCreateUserId() {
        return createUserId;
    }

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public boolean selfTest() {
        return roomId != null && roomId.length() > 0 &&
                roomName != null && roomName.length() > 0 &&
                createUserId != null && createUserId.length() > 0 &&
                roomType != null && roomType.length() > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IcrChartRoom that = (IcrChartRoom) o;
        return Objects.equals(roomId, that.roomId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomId);
    }
}
