package com.yy.mediaframework;

import com.yy.mediaframework.model.YYMediaSample;

/* JADX INFO: loaded from: classes8.dex */
public interface IMediaFilter {
    public static final String TAG = "IMediaFilter";

    static {
    }

    boolean processMediaSample(YYMediaSample r1, Object r2);
}
