package com.ycloud.mediafilters;

import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class YYMediaFilter extends AbstractYYMediaFilter {
    public YYMediaFilter() {
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        deliverToDownStream(r1);
        return false;
    }
}
