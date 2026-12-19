package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;

/* JADX INFO: loaded from: classes4.dex */
public interface YYMediaFilterListener {
    void onFilterDeInit(AbstractYYMediaFilter r1);

    void onFilterEndOfStream(AbstractYYMediaFilter r1);

    void onFilterError(AbstractYYMediaFilter r1, int r2, String r3);

    void onFilterInit(AbstractYYMediaFilter r1);

    void onFilterProcessMediaSample(AbstractYYMediaFilter r1, SampleType r2, long r3);
}
