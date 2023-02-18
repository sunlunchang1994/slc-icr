package android.slc.box.mp.picker.entity;

import android.slc.box.mp.picker.entity.i.IAudioFolder;
import android.slc.box.mp.picker.entity.i.IAudioItem;
import android.slc.box.mp.picker.entity.i.IAudioResult;

import java.util.List;

/**
 * Created by slc
 */

public class AudioResult extends BaseResult<IAudioFolder, IAudioItem> implements IAudioResult {

    public AudioResult() {
        super();
    }

    public AudioResult(List<IAudioFolder> folders) {
        super(folders);
    }

}
