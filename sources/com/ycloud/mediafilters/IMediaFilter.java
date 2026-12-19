package com.ycloud.mediafilters;

import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaFilter {
    public static final String TAG = "IMediaFilter";

    static {
    }

    boolean processMediaSample(YYMediaSample r1, Object r2);
}
