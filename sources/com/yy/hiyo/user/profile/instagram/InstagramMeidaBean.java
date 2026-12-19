package com.yy.hiyo.user.profile.instagram;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class InstagramMeidaBean {
    public List<InstagramMediaDataItem> data;

    @DontProguardClass
    public class InstagramMediaDataItem {
        public InstagramMediaImage images;
        final /* synthetic */ InstagramMeidaBean this$0;

        public InstagramMediaDataItem(InstagramMeidaBean r1) {
            this.this$0 = r1;
        }
    }

    @DontProguardClass
    public class InstagramMediaImage {

        @SerializedName("low_resolution")
        public InstagramMediaImageItem lowResolution;

        @SerializedName("standard_resolution")
        public InstagramMediaImageItem standardResolution;
        final /* synthetic */ InstagramMeidaBean this$0;
        public InstagramMediaImageItem thumbnail;

        public InstagramMediaImage(InstagramMeidaBean r1) {
            this.this$0 = r1;
        }
    }

    @DontProguardClass
    public class InstagramMediaImageItem {
        public int height;
        final /* synthetic */ InstagramMeidaBean this$0;
        public String url;
        public int width;

        public InstagramMediaImageItem(InstagramMeidaBean r1) {
            this.this$0 = r1;
        }
    }

    public InstagramMeidaBean() {
    }
}
