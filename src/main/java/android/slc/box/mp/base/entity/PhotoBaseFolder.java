/*
 * Copyright 2016 jiajunhui
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */

package android.slc.box.mp.base.entity;


import android.slc.box.mp.base.entity.i.IPhotoBaseFolder;
import android.slc.box.mp.base.entity.i.IPhotoBaseItem;

import java.net.URL;
import java.util.List;

/**
 * Created by Taurus on 2016/8/29.
 */
public class PhotoBaseFolder<T extends IPhotoBaseItem> extends BaseFolder<T> implements IPhotoBaseFolder<T> {
    private String cover;
    private URL coverUrl;

    public PhotoBaseFolder() {
        super();
    }

    public PhotoBaseFolder(List<T> items) {
        super(items);
    }

    public PhotoBaseFolder(String id, String name) {
        super(id, name);
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    @Override
    public URL getCoverUrl() {
        return coverUrl;
    }

    @Override
    public void setCoverUrl(URL url) {
        this.coverUrl = url;
    }
}
