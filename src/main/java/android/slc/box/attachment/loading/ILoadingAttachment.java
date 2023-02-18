package android.slc.box.attachment.loading;

import android.slc.box.attachment.IBaseAttachment;
import android.slc.box.attachment.bean.FileInfo;
import android.slc.box.attachment.bean.NetBody;
import android.slc.box.attachment.bean.Progress;

/**
 * 加载附件的附件 用于上传或者下载
 *
 * @param <L> 本地主体
 * @param <N> 网络主体
 * @param <F> 文件信息
 * @param <P> 进度回调
 * @param <P>
 */
public interface ILoadingAttachment<L, N extends NetBody<?>, F extends FileInfo, P extends Progress> extends IBaseAttachment<L, N> {

    P getProgress();

    void setProgress(P progress);
}
