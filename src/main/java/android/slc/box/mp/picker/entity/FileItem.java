package android.slc.box.mp.picker.entity;

import android.slc.box.mp.picker.entity.i.IFileItem;

/**
 * Created by slc
 */

public class FileItem extends BaseItem implements IFileItem {

    private String mime;

    public String getMime() {
        return mime;
    }

    public void setMime(String mime) {
        this.mime = mime;
    }
}
