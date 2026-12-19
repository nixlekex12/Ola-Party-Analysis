package com.ycloud.mediafilters;

import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEndPointFilter extends AbstractYYMediaFilter {
    public MediaFilterContext mFilterContext;

    public VideoEndPointFilter(MediaFilterContext r1) {
        this.mFilterContext = r1;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }
}
