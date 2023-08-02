package android.slc.box.db.entity;

import java.io.Serializable;

/**
 * @author slc
 * @date 2022/09/21 下午 2:33
 */
public interface IDbEntity<T extends Serializable> extends Serializable {
    void setEId(T eId);

    T getEId();
}
