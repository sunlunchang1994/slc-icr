package android.slc.box.mp.picker.entity;

import android.slc.box.mp.picker.entity.i.IFileFolder;
import android.slc.box.mp.picker.entity.i.IFileItem;
import android.slc.box.mp.picker.entity.i.IFileResult;

import android.slc.box.mp.base.entity.BaseResult;

import java.util.List;

/**
 * Created by slc
 */

public class FileResult extends BaseResult<IFileFolder, IFileItem> implements IFileResult {

    public FileResult() {
        super();
    }

    public FileResult(List<IFileFolder> folders) {
        super(folders);
    }
}
