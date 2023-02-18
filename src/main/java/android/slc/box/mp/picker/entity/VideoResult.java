package android.slc.box.mp.picker.entity;

import android.slc.box.mp.picker.entity.i.IVideoFolder;
import android.slc.box.mp.picker.entity.i.IVideoItem;
import android.slc.box.mp.picker.entity.i.IVideoResult;

import android.slc.box.mp.base.entity.BaseResult;

import java.util.List;

/**
 * Created by slc
 */

public class VideoResult extends BaseResult<IVideoFolder, IVideoItem> implements IVideoResult {

    public VideoResult() {
    }

    public VideoResult(List<IVideoFolder> folders) {
        super(folders);
    }

}
