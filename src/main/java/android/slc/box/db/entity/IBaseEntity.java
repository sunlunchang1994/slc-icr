package android.slc.box.db.entity;

import java.io.Serializable;

/**
 * @Description:
 * @Author: sunlunchang
 * @CreateDate: 2021/8/13 13:54
 */
public interface IBaseEntity extends Serializable {
    Long get_createBy();

    void set_createBy(Long createBy);

    Long get_createTime();

    void set_createTime(Long createTime);

    Long get_updateBy();

    void set_updateBy(Long updateBy);

    Long get_updateTime();

    void set_updateTime(Long updateTime);

    int get_status();

    void set_status(int status);

    String get_remark();

    void set_remark(String remark);

    default void fill2Target(IBaseEntity iBaseEntity) {
        iBaseEntity.set_createBy(get_createBy());
        iBaseEntity.set_createTime(get_createTime());
        iBaseEntity.set_updateBy(get_updateBy());
        iBaseEntity.set_updateTime(get_updateTime());
        iBaseEntity.set_remark(get_remark());
    }
}
