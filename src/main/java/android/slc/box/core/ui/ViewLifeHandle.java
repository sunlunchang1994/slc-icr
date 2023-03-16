package android.slc.box.core.ui;

/**
 * @author slc
 * @date 2022/09/26 下午 6:43
 */
public interface ViewLifeHandle extends ViewLife {

    void initViewLife(BaseViewModel vm, boolean bindViewRunLast);

    void initViewLife(BaseViewModel vm, ViewLife viewLife, boolean bindViewRunLast);

}
