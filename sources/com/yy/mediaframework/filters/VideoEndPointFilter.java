package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YYMediaSample;

/* JADX INFO: loaded from: classes8.dex */
public class VideoEndPointFilter extends AbstractYYMediaFilter {
    public VideoLiveFilterContext mFilterContext;

    public VideoEndPointFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mFilterContext.getScreenShot() == null) goto L6;
        this.mFilterContext.getScreenShot().deInit();
    L6:
        if (this.mFilterContext.getDynamicTexture() == null) goto L9;
        this.mFilterContext.getDynamicTexture().onRelease();
        this.mFilterContext.setDynamicTexture(null);
    L9:
        if (this.mFilterContext.getWaterMarkTexture() == null) goto L12;
        this.mFilterContext.getWaterMarkTexture().destroy();
        this.mFilterContext.setWaterMarkTexture(null);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }
}
