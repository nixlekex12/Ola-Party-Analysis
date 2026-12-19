package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.Jd;

/* JADX INFO: loaded from: classes2.dex */
public interface PAGLoadListener<Ad> extends Jd {
    @MainThread
    void onAdLoaded(Ad r1);

    @Override // com.bytedance.sdk.openadsdk.common.Jd
    @MainThread
    void onError(int r1, String r2);
}
