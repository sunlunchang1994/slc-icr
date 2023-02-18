package android.slc.box.core.ui;

import de.saxsys.mvvmfx.Scope;

/**
 * 此处需要拿到窗口关闭事件监听，然后通过RxJava生命周期绑定来解除该节目的操作
 *
 * @author slc
 * @date 2022/03/21 下午 1:42
 */
public abstract class BaseEmbeddedWindowViewModel<SS extends Scope> extends BaseViewModel {


    public abstract SS getStageScope();
}
