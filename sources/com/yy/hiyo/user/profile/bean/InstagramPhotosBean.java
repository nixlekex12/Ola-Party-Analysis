package com.yy.hiyo.user.profile.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class InstagramPhotosBean {
    public List<InstagramPhotoItemBean> photos;

    @DontProguardClass
    public static class InstagramPhotoItem {
        public int height;
        public String url;
        public int width;

        public InstagramPhotoItem() {
        }
    }

    @DontProguardClass
    public static class InstagramPhotoItemBean {
        public InstagramPhotoItem low;
        public InstagramPhotoItem standard;
        public InstagramPhotoItem thumbnail;

        public InstagramPhotoItemBean() {
        }
    }

    public InstagramPhotosBean() {
    }
}
