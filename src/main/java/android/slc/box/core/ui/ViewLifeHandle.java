package android.slc.box.core.ui;

import android.slc.box.core.controller.EventPlusHandler;

/**
 * @author slc
 * @date 2022/09/26 下午 6:43
 */
public interface ViewLifeHandle extends ViewLife, EventPlusHandler.EventPlusHandlerListener {

    void initViewLife(BaseViewModel vm, boolean bindViewRunLast);

    void initViewLife(BaseViewModel vm, ViewLife viewLife, boolean bindViewRunLast);

}
