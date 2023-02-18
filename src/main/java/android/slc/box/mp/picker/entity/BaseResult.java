package android.slc.box.mp.picker.entity;


import android.slc.box.mp.picker.entity.i.IBaseFolder;
import android.slc.box.mp.picker.entity.i.IBaseItem;
import android.slc.box.mp.picker.entity.i.IBaseResult;

import java.util.List;

/**
 * Created by slc
 */

public abstract class BaseResult<F extends IBaseFolder<T>, T extends IBaseItem> extends android.slc.box.mp.base.entity.BaseResult<F
        , T> implements IBaseResult<F,T> {
    public BaseResult() {
        super();
    }

    public BaseResult(List<F> folders) {
        super(folders);
    }
}
