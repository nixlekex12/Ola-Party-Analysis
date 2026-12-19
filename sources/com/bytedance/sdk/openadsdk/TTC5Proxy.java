package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.component.icD.pvs;

/* JADX INFO: loaded from: classes2.dex */
public class TTC5Proxy {
    public TTC5Proxy() {
    }

    public static void loadFeed(Context r1, AdSlot r2, PAGNativeAdLoadListener r3) {
        r2.setDurationSlotType(5);
        pvs.pvs().pvs(r1, r2, r3);
    }
}
