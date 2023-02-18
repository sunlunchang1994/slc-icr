package android.slc.box.mp.picker.entity;

import android.slc.box.mp.picker.entity.i.IPhotoFolder;
import android.slc.box.mp.picker.entity.i.IPhotoItem;
import android.slc.box.mp.picker.entity.i.IPhotoResult;

import android.slc.box.mp.base.entity.BaseResult;

import java.util.List;

/**
 * Created by slc
 */

public class PhotoResult extends BaseResult<IPhotoFolder, IPhotoItem> implements IPhotoResult {
    public PhotoResult() {
        super();
    }

    public PhotoResult(List<IPhotoFolder> folders) {
        super(folders);
    }

}
