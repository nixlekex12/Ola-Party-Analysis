package com.tradplus.ads.pushcenter.http;

import com.tradplus.ads.pushcenter.response.BaseResponse;

/* JADX INFO: loaded from: classes4.dex */
public interface Listener {
    void oError(int r1, String r2);

    void onSuccess(BaseResponse r1);
}
