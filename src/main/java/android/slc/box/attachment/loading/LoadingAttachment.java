package android.slc.box.attachment.loading;

import android.slc.box.attachment.BaseAttachment;
import android.slc.box.attachment.bean.FileInfo;
import android.slc.box.attachment.bean.NetBody;
import android.slc.box.attachment.bean.Progress;

/**
 * 加载附件的附件类型
 *
 * @param <L>
 * @param <N>
 * @param <F>
 * @param <P>
 */
public abstract class LoadingAttachment<L, N extends NetBody<?>, F extends FileInfo, P extends Progress> extends BaseAttachment<L, N> implements ILoadingAttachment<L, N, F, P> {
    private P progress;

    @Override
    public P getProgress() {
        return progress;
    }

    @Override
    public void setProgress(P progress) {
        this.progress = progress;
    }
}
