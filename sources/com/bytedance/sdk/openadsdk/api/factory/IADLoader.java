package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.Jd;

/* JADX INFO: loaded from: classes2.dex */
public interface IADLoader<R extends PAGRequest, L extends Jd> {
    void loadAd(String r1, R r2, L r3);
}
