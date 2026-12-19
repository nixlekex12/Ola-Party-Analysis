package com.tradplus.ads.base.network;

import com.tradplus.ads.base.network.response.ConfigResponse;

/* JADX INFO: loaded from: classes4.dex */
public interface OnConfigListener {
    void onFailed(int r1, String r2);

    void onSuccess(ConfigResponse r1);
}
