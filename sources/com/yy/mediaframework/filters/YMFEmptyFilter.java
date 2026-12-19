package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YYMediaSample;

/* JADX INFO: loaded from: classes8.dex */
public class YMFEmptyFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContext;

    public YMFEmptyFilter(VideoLiveFilterContext r1) {
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        deliverToDownStream(r1);
        return false;
    }
}
