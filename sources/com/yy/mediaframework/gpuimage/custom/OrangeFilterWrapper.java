package com.yy.mediaframework.gpuimage.custom;

import com.yy.mediaframework.VideoLiveSessionYCloud;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.util.GLTexture;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class OrangeFilterWrapper {
    private VideoLiveSessionYCloud mVideoLiveSessionYCloud;

    public OrangeFilterWrapper() {
    }

    public static void checkTextureId(GLTexture r3, GLTexture r4) {
        boolean r0 = true;
        if (r3 == null) goto L5;
        boolean r2 = true;
    L6:
        if (r4 != null) goto L10;
        r0 = false;
    L10:
        if ((r0 & r2) == true) goto L12;
        return;
    L12:
        if (r3.getTextureId() != r4.getTextureId()) goto L16;
        YMFLog.error(null, "[Beauty  ]", "error, orangefilter need diff..");
        return;
    L16:
        return;
    L5:
        r2 = false;
        goto L6
    }

    public static void swap(GLTexture r2, GLTexture r3) {
        int r0 = r2.getTextureId();
        r2.setTextureId(r3.getTextureId());
        r3.setTextureId(r0);
    }

    public void setFilterType(FilterType r2) {
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;
        if (r0 == null) goto L6;
        r0.setFilterType(r2);
        return;
    }

    public void setVideoLiveSessionYCloud(VideoLiveSessionYCloud r3) {
        YMFLog.info(this, "[Beauty  ]", "setVideoLiveSessionYCloud:" + r3);
        this.mVideoLiveSessionYCloud = r3;
    }
}
